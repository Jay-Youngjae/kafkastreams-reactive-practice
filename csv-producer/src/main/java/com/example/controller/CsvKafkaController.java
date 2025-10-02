package com.example.controller;

import com.example.service.CsvProcessingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/csv")
@RequiredArgsConstructor
public class CsvKafkaController {

    private final CsvProcessingService csvProcessingService;

    /**
     * CSV 파일을 읽어서 Kafka로 발행
     */
    @PostMapping("/process")
    public ResponseEntity<Map<String, String>> processCsv(@RequestParam String filePath) {
        log.info("CSV 처리 시작 - 파일: {}", filePath);

        try {
            csvProcessingService.processCsvToKafka(filePath);

            Map<String, String> response = new HashMap<>();
            response.put("status", "processing");
            response.put("message", "CSV 파일 처리가 시작되었습니다.");
            response.put("filePath", filePath);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            log.error("CSV 처리 중 오류 발생", e);

            Map<String, String> response = new HashMap<>();
            response.put("status", "error");
            response.put("message", e.getMessage());

            return ResponseEntity.internalServerError().body(response);
        }
    }

    /**
     * 처리 통계 조회
     */
    @GetMapping("/statistics")
    public ResponseEntity<Map<String, String>> getStatistics() {
        String stats = csvProcessingService.getStatistics();

        Map<String, String> response = new HashMap<>();
        response.put("statistics", stats);

        return ResponseEntity.ok(response);
    }
}