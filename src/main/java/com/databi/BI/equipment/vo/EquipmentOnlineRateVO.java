package com.databi.BI.equipment.vo;

import com.fasterxml.jackson.annotation.JsonAnyGetter;

import java.util.Map;

/**
 * 设备在线率视图对象 - API 返回
 */
public class EquipmentOnlineRateVO {

    private final Map<String, Object> data;

    public EquipmentOnlineRateVO(Map<String, Object> data) {
        this.data = data;
    }

    @JsonAnyGetter
    public Map<String, Object> getData() {
        return data;
    }
}
