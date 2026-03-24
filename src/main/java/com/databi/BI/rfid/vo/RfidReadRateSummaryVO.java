package com.databi.BI.rfid.vo;

import com.fasterxml.jackson.annotation.JsonAnyGetter;

import java.util.Map;

/**
 * RFID 读率汇总视图对象 - API 返回
 * 使用 Map 适配视图任意列结构，序列化时直接输出 Map 内容
 */
public class RfidReadRateSummaryVO {

    private final Map<String, Object> data;

    public RfidReadRateSummaryVO(Map<String, Object> data) {
        this.data = data;
    }

    @JsonAnyGetter
    public Map<String, Object> getData() {
        return data;
    }
}
