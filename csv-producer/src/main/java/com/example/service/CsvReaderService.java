package com.example.service;

import com.example.dto.CsvDataDto;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
public class CsvReaderService {

    /**
     * CSV 파일을 스트리밍 방식으로 읽어서 처리
     * 메모리 효율을 위해 배치 단위로 읽기
     */
    public void readCsv(String filePath, CsvProcessor processor) throws IOException {
        try (CSVReader csvReader = new CSVReader(new FileReader(filePath))) {
            String[] headers = csvReader.readNext(); // 헤더 읽기

            if (headers == null) {
                log.error("CSV 파일이 비어있습니다.");
                return;
            }

            log.info("CSV 헤더: {}", String.join(", ", headers));

            String[] line;
            int totalCount = 0;

            while ((line = csvReader.readNext()) != null) {
                CsvDataDto dto = mapLineToDto(line, headers);
                processor.process(dto);
                totalCount++;
            }

            log.info("총 {}건 처리 완료", totalCount);
        } catch (CsvException e) {
            log.error("CSV 파일 읽기 중 오류 발생", e);
            throw new IOException("CSV 파일 읽기 실패: " + e.getMessage(), e);
        }
    }

    /**
     * CSV 라인을 DTO로 매핑
     */
    private CsvDataDto mapLineToDto(String[] line, String[] headers) {
        CsvDataDto.CsvDataDtoBuilder builder = CsvDataDto.builder();

        // 헤더와 라인을 매핑
        for (int i = 0; i < headers.length && i < line.length; i++) {
            String header = headers[i].trim().toUpperCase();
            String value = line[i] != null ? line[i].trim() : null;

            // 빈 값 처리
            if (value != null && value.isEmpty()) {
                value = null;
            }

            try {
                switch (header) {
                    // 기본 정보
                    case "BAS_YH": builder.basYh(value); break;
                    case "SEQ": builder.seq(value); break;
                    case "AGE": builder.age(value); break;
                    case "SEX_CD": builder.sexCd(value); break;
                    case "MBR_RK": builder.mbrRk(value); break;
                    case "ATT_YM": builder.attYm(value); break;
                    case "HOUS_SIDO_NM": builder.housSidoNm(value); break;
                    case "DIGT_CHNL_REG_YN": builder.digtChnlRegYn(value); break;
                    case "DIGT_CHNL_USE_YN": builder.digtChnlUseYn(value); break;
                    case "LIFE_STAGE": builder.lifeStage(value); break;

                    // 사용 금액 (Double 타입)
                    case "TOT_USE_AM": builder.totUseAm(parseDouble(value)); break;
                    case "CRDSL_USE_AM": builder.crdslUseAm(parseDouble(value)); break;
                    case "CNF_USE_AM": builder.cnfUseAm(parseDouble(value)); break;
                    case "INTERIOR_AM": builder.interiorAm(parseDouble(value)); break;
                    case "INSUHOS_AM": builder.insuhosAm(parseDouble(value)); break;
                    case "OFFEDU_AM": builder.offeduAm(parseDouble(value)); break;
                    case "TRVLEC_AM": builder.trvlecAm(parseDouble(value)); break;
                    case "FSBZ_AM": builder.fsbzAm(parseDouble(value)); break;
                    case "SVCARC_AM": builder.svcarcAm(parseDouble(value)); break;
                    case "DIST_AM": builder.distAm(parseDouble(value)); break;
                    case "PLSANIT_AM": builder.plansanitAm(parseDouble(value)); break;
                    case "CLOTHGDS_AM": builder.clothgdsAm(parseDouble(value)); break;
                    case "AUTO_AM": builder.autoAm(parseDouble(value)); break;
                    case "FUNITR_AM": builder.funitrAm(parseDouble(value)); break;
                    case "APPLNC_AM": builder.applncAm(parseDouble(value)); break;
                    case "HLTHFS_AM": builder.hlthfsAm(parseDouble(value)); break;
                    case "BLDMNG_AM": builder.bldmngAm(parseDouble(value)); break;
                    case "ARCHIT_AM": builder.architAm(parseDouble(value)); break;
                    case "OPTIC_AM": builder.opticAm(parseDouble(value)); break;
                    case "AGRICTR_AM": builder.agrictrAm(parseDouble(value)); break;
                    case "LEISURE_S_AM": builder.leisureSAm(parseDouble(value)); break;
                    case "LEISURE_P_AM": builder.leisurePAm(parseDouble(value)); break;
                    case "CULTURE_AM": builder.cultureAm(parseDouble(value)); break;
                    case "SANIT_AM": builder.sanitAm(parseDouble(value)); break;
                    case "INSU_AM": builder.insuAm(parseDouble(value)); break;
                    case "OFFCOM_AM": builder.offcomAm(parseDouble(value)); break;
                    case "BOOK_AM": builder.bookAm(parseDouble(value)); break;
                    case "RPR_AM": builder.rprAm(parseDouble(value)); break;
                    case "HOTEL_AM": builder.hotelAm(parseDouble(value)); break;
                    case "GOODS_AM": builder.goodsAm(parseDouble(value)); break;
                    case "TRVL_AM": builder.trvlAm(parseDouble(value)); break;
                    case "FUEL_AM": builder.fuelAm(parseDouble(value)); break;
                    case "SVC_AM": builder.svcAm(parseDouble(value)); break;
                    case "DISTBNP_AM": builder.distbnpAm(parseDouble(value)); break;
                    case "DISTBP_AM": builder.distbpAm(parseDouble(value)); break;
                    case "GROCERY_AM": builder.groceryAm(parseDouble(value)); break;
                    case "HOS_AM": builder.hosAm(parseDouble(value)); break;
                    case "CLOTH_AM": builder.clothAm(parseDouble(value)); break;
                    case "RESTRNT_AM": builder.restrntAm(parseDouble(value)); break;
                    case "AUTOMNT_AM": builder.automntAm(parseDouble(value)); break;
                    case "AUTOSL_AM": builder.autoslAm(parseDouble(value)); break;
                    case "KITWR_AM": builder.kitwrAm(parseDouble(value)); break;
                    case "FABRIC_AM": builder.fabricAm(parseDouble(value)); break;
                    case "ACDM_AM": builder.acdmAm(parseDouble(value)); break;
                    case "MBRSHOP_AM": builder.mbrshopAm(parseDouble(value)); break;

                    default:
                        log.debug("알 수 없는 헤더: {}", header);
                        break;
                }
            } catch (Exception e) {
                log.warn("필드 매핑 오류 - 헤더: {}, 값: {}, 오류: {}", header, value, e.getMessage());
            }
        }

        return builder.build();
    }

    /**
     * String을 Double로 안전하게 변환
     */
    private Double parseDouble(String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            log.warn("숫자 변환 실패: {}", value);
            return null;
        }
    }

    @FunctionalInterface
    public interface CsvProcessor {
        void process(CsvDataDto batch);
    }
}