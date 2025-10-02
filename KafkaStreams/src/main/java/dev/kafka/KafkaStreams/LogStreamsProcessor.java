package dev.kafka.KafkaStreams;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.KeyValue;
import org.apache.kafka.streams.kstream.*;
import org.apache.kafka.streams.StreamsBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.EnableKafkaStreams;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@EnableKafkaStreams
public class LogStreamsProcessor {
    private final ObjectMapper objectMapper = new ObjectMapper();
    @Bean
    public KStream<String, String> processLogs(StreamsBuilder builder) {
        KStream<String, String> source = builder.stream(
                "transactions",
                Consumed.with(Serdes.String(), Serdes.String())
        );

        // (1) flatMap으로 AGE + 카테고리별 레코드로 분리
        KStream<String, Double> exploded = source.flatMap((key, value) -> {
            List<KeyValue<String, Double>> result = new ArrayList<>();
            try {
                JsonNode node = objectMapper.readTree(value);
                String ageGroup = getAgeGroup(node.get("AGE").asText());

                // 주요 카테고리 컬럼들만 loop 처리
                String[] categories = {
                        "CLOTHGDS_AM", "TRVL_AM", "HOS_AM", "INSUHOS_AM", "FOOD_AM",
                        "BOOK_AM", "AUTO_AM", "GROCERY_AM"
                        // … 필요한 모든 컬럼 추가
                };

                for (String cat : categories) {
                    double amount = node.has(cat) ? node.get(cat).asDouble() : 0.0;
                    if (amount > 0) {
                        // Key: "AGE-카테고리", Value: 금액
                        String newKey = ageGroup + "-" + cat;
                        result.add(KeyValue.pair(newKey, amount));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return result;
        });

//        // (2) groupByKey + sum 집계
//        KTable<String, Double> aggregated = exploded
//                .groupByKey(Grouped.with(Serdes.String(), Serdes.Double()))
//                .reduce(Double::sum); // 합계 집계
//
//        // (3) 결과를 토픽으로 발행
//        aggregated.toStream()
//                .peek((key, value) -> System.out.println("집계 결과: " + key + " -> " + value))
//                .to("age-category-usage", Produced.with(Serdes.String(), Serdes.Double()));

        // (2) groupByKey + sum 집계
        KTable<String, Double> aggregated = exploded
                .groupByKey(Grouped.with(Serdes.String(), Serdes.Double()))
                .reduce(Double::sum);

// (3) 결과를 JSON으로 변환해서 발행
        aggregated.toStream()
                .map((key, sum) -> {
                    // key 형식: "20s-GROCERY_AM" → 분리
                    String[] parts = key.split("-", 2);
                    String ageBand  = parts.length > 0 ? parts[0] : "unknown";
                    String category = parts.length > 1 ? parts[1] : "UNKNOWN";

                    // value를 JSON 문자열로
                    String json = String.format(java.util.Locale.ROOT,
                            "{\"ageBand\":\"%s\",\"category\":\"%s\",\"sum\":%.2f}",
                            ageBand, category, sum);

                    // (선택) key를 ageBand로 바꾸면 파티셔닝/집계에 유리
                    return KeyValue.pair(ageBand, json);
                })
                .peek((k, v) -> System.out.println("집계 JSON: " + k + " -> " + v))
                .to("age-category-usage", Produced.with(Serdes.String(), Serdes.String()));

        return source;
    }

    // 연령대 그룹화 헬퍼
    private String getAgeGroup(String ageStr) {
        try {
            int age = Integer.parseInt(ageStr);
            if (age >= 20 && age < 30) return "20s";
            if (age >= 30 && age < 40) return "30s";
            if (age >= 40 && age < 50) return "40s";
            if (age >= 50 && age < 60) return "50s";
            if (age >= 60 && age < 70) return "60s";
            if (age >= 70 && age < 80) return "70s";
            if (age >= 80 && age < 90) return "80s";

            return "others";
        } catch (Exception e) {
            return "unknown";
        }
    }
}
