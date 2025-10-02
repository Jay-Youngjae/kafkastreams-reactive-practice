package com.example.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Slf4j
@Service
@RequiredArgsConstructor
public class CsvProcessingService {

    private final CsvReaderService csvReaderService;
    private final KafkaProducerService kafkaProducerService;

    @Value("${csv.batch.size:1000}")
    private int batchSize;

    /**
     * CSV를 읽어서 Kafka로 발행하는 메인 프로세스
     * 비동기로 실행되어 API 응답을 즉시 반환
     */
    @Async
    public void processCsvToKafka(String filePath) {
        log.info("CSV 처리 시작 - 배치 크기: {}", batchSize);

        long startTime = System.currentTimeMillis();
        kafkaProducerService.resetStatistics();

        try {
            csvReaderService.readCsv(filePath, kafkaProducerService::sendMessage);

            long endTime = System.currentTimeMillis();
            long duration = (endTime - startTime) / 1000;

            log.info("CSV 처리 완료 - 소요 시간: {}초", duration);
            log.info("최종 통계: {}", kafkaProducerService.getStatistics());

        } catch (IOException e) {
            log.error("CSV 파일 읽기 실패", e);
            throw new RuntimeException("CSV 파일 읽기 실패: " + e.getMessage(), e);
        }
    }

    /**
     * 통계 정보 조회
     */
    public String getStatistics() {
        return kafkaProducerService.getStatistics();
    }
}