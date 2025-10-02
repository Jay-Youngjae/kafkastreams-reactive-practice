package com.example.service;

import com.example.dto.CsvDataDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    @Value("${kafka.topic.name}")
    private String topicName;

    private final AtomicInteger successCount = new AtomicInteger(0);
    private final AtomicInteger failCount = new AtomicInteger(0);

    /**
     * 단일 메시지 발행
     */
    public void sendMessage(CsvDataDto data) {
        try {
            String jsonMessage = objectMapper.writeValueAsString(data);

            // Key는 SEQ (일련번호) 사용
            String key = data.getSeq() != null ? data.getSeq() : "unknown";

            CompletableFuture<SendResult<String, String>> future =
                    kafkaTemplate.send(topicName, key, jsonMessage);

            future.whenComplete((result, ex) -> {
                if (ex == null) {
                    successCount.incrementAndGet();
                    if (successCount.get() % 10000 == 0) {
                        log.info("메시지 발행 진행 중: {}건 성공", successCount.get());
                    }
                } else {
                    failCount.incrementAndGet();
                    log.error("메시지 전송 실패 - SEQ: {}, BAS_YH: {}, 오류: {}",
                            data.getSeq(), data.getBasYh(), ex.getMessage());
                }
            });

        } catch (JsonProcessingException e) {
            failCount.incrementAndGet();
            log.error("JSON 변환 실패 - SEQ: {}, BAS_YH: {}", data.getSeq(), data.getBasYh(), e);
        }
    }

    /**
     * 배치 메시지 발행
     */
    public void sendBatch(List<CsvDataDto> dataList) {
        for (CsvDataDto data : dataList) {
            sendMessage(data);
        }
    }

    /**
     * 통계 정보 반환
     */
    public String getStatistics() {
        return String.format("성공: %d건, 실패: %d건", successCount.get(), failCount.get());
    }

    /**
     * 통계 초기화
     */
    public void resetStatistics() {
        successCount.set(0);
        failCount.set(0);
    }
}