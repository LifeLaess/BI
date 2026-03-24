package com.databi.BI.fault.vo;

import com.fasterxml.jackson.annotation.JsonAnyGetter;

import java.util.Map;

/**
 * 故障设备统计视图对象
 * DEVICE_NAME-设备名称, TOTAL_FAULT_COUNT-故障次数
 */
public class FaultyDeviceStatsVO {

    private final Map<String, Object> data;

    public FaultyDeviceStatsVO(Map<String, Object> data) {
        this.data = data;
    }

    @JsonAnyGetter
    public Map<String, Object> getData() {
        return data;
    }
}
