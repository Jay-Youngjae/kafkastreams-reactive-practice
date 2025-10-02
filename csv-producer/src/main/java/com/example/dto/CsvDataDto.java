package com.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CsvDataDto {

    // 기본 정보 (Basic Information)
    @JsonProperty("BAS_YH")
    private String basYh; // 기준 연월

    @JsonProperty("SEQ")
    private String seq; // 일련번호

    @JsonProperty("AGE")
    private String age; // 연령대

    @JsonProperty("SEX_CD")
    private String sexCd; // 성별 코드

    @JsonProperty("MBR_RK")
    private String mbrRk; // 회원 등급

    @JsonProperty("ATT_YM")
    private String attYm; // 집계 연월

    @JsonProperty("HOUS_SIDO_NM")
    private String housSidoNm; // 거주 시도 명

    @JsonProperty("DIGT_CHNL_REG_YN")
    private String digtChnlRegYn; // 디지털 채널 등록 여부

    @JsonProperty("DIGT_CHNL_USE_YN")
    private String digtChnlUseYn; // 디지털 채널 이용 여부

    @JsonProperty("LIFE_STAGE")
    private String lifeStage; // 라이프 스테이지

    // 사용 금액 (Usage Amounts) - 모두 "AM"으로 끝나는 필드는 금액(Amount)으로 추정

    @JsonProperty("TOT_USE_AM")
    private Double totUseAm; // 총 사용 금액

    @JsonProperty("CRDSL_USE_AM")
    private Double crdslUseAm; // 카드 사용 금액

    @JsonProperty("CNF_USE_AM")
    private Double cnfUseAm; // 현금 서비스 사용 금액 (Cash Advance Fee)

    @JsonProperty("INTERIOR_AM")
    private Double interiorAm; // 인테리어 금액

    @JsonProperty("INSUHOS_AM")
    private Double insuhosAm; // 보험/병원 금액

    @JsonProperty("OFFEDU_AM")
    private Double offeduAm; // 오프라인 교육 금액

    @JsonProperty("TRVLEC_AM")
    private Double trvlecAm; // 여행/레저 금액

    @JsonProperty("FSBZ_AM")
    private Double fsbzAm; // 금융/서비스/비즈니스 금액

    @JsonProperty("SVCARC_AM")
    private Double svcarcAm; // 서비스/아카데미 금액

    @JsonProperty("DIST_AM")
    private Double distAm; // 유통 금액

    @JsonProperty("PLSANIT_AM")
    private Double plansanitAm; // 공공/위생 금액

    @JsonProperty("CLOTHGDS_AM")
    private Double clothgdsAm; // 의류/잡화 금액

    @JsonProperty("AUTO_AM")
    private Double autoAm; // 자동차 금액

    @JsonProperty("FUNITR_AM")
    private Double funitrAm; // 가구 금액

    @JsonProperty("APPLNC_AM")
    private Double applncAm; // 가전 금액

    @JsonProperty("HLTHFS_AM")
    private Double hlthfsAm; // 건강/피트니스 금액

    @JsonProperty("BLDMNG_AM")
    private Double bldmngAm; // 건물 관리 금액

    @JsonProperty("ARCHIT_AM")
    private Double architAm; // 건축 금액

    @JsonProperty("OPTIC_AM")
    private Double opticAm; // 광학 금액

    @JsonProperty("AGRICTR_AM")
    private Double agrictrAm; // 농업 금액

    @JsonProperty("LEISURE_S_AM")
    private Double leisureSAm; // 레저(스포츠) 금액

    @JsonProperty("LEISURE_P_AM")
    private Double leisurePAm; // 레저(놀이) 금액

    @JsonProperty("CULTURE_AM")
    private Double cultureAm; // 문화 금액

    @JsonProperty("SANIT_AM")
    private Double sanitAm; // 위생 금액

    @JsonProperty("INSU_AM")
    private Double insuAm; // 보험 금액

    @JsonProperty("OFFCOM_AM")
    private Double offcomAm; // 사무/통신 금액

    @JsonProperty("BOOK_AM")
    private Double bookAm; // 도서 금액

    @JsonProperty("RPR_AM")
    private Double rprAm; // 수리 금액 (Repair)

    @JsonProperty("HOTEL_AM")
    private Double hotelAm; // 숙박 금액

    @JsonProperty("GOODS_AM")
    private Double goodsAm; // 일반 상품 금액

    @JsonProperty("TRVL_AM")
    private Double trvlAm; // 여행 금액

    @JsonProperty("FUEL_AM")
    private Double fuelAm; // 연료 금액

    @JsonProperty("SVC_AM")
    private Double svcAm; // 서비스 금액

    @JsonProperty("DISTBNP_AM")
    private Double distbnpAm; // 유통-미확인

    @JsonProperty("DISTBP_AM")
    private Double distbpAm; // 유통-미확인

    @JsonProperty("GROCERY_AM")
    private Double groceryAm; // 식료품 금액

    @JsonProperty("HOS_AM")
    private Double hosAm; // 병원 금액

    @JsonProperty("CLOTH_AM")
    private Double clothAm; // 의류 금액

    @JsonProperty("RESTRNT_AM")
    private Double restrntAm; // 요식업 금액 (Restaurant)

    @JsonProperty("AUTOMNT_AM")
    private Double automntAm; // 자동차 정비 금액

    @JsonProperty("AUTOSL_AM")
    private Double autoslAm; // 자동차 판매 금액

    @JsonProperty("KITWR_AM")
    private Double kitwrAm; // 주방용품 금액

    @JsonProperty("FABRIC_AM")
    private Double fabricAm; // 직물 금액

    @JsonProperty("ACDM_AM")
    private Double acdmAm; // 학원/교육기관 금액 (Academy)

    @JsonProperty("MBRSHOP_AM")
    private Double mbrshopAm; // 멤버십/회원가맹점 금액

}