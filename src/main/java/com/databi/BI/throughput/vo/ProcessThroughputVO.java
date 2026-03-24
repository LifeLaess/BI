package com.databi.BI.throughput.vo;

import com.fasterxml.jackson.annotation.JsonAnyGetter;

import java.util.Map;

/**
 * 追溯直通率视图对象 - API 返回
 */
public class ProcessThroughputVO {

    private final Map<String, Object> data;

    public ProcessThroughputVO(Map<String, Object> data) {
        this.data = data;
    }

    @JsonAnyGetter
    public Map<String, Object> getData() {
        return data;
    }
}
