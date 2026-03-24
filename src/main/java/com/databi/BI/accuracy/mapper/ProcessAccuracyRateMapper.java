package com.databi.BI.accuracy.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 追溯准确率 Mapper
 * 视图：PROCESS_THROUGHPUT_VIEW2，主字段：AVG_ACCURACY_RATE
 * DATA_LEVEL: WEEKLY-周, MONTHLY-月, YEARLY-年
 */
@Mapper
public interface ProcessAccuracyRateMapper {

    List<Map<String, Object>> selectAll();

    List<Map<String, Object>> selectByDataLevel(@Param("dataLevel") String dataLevel);

    List<Map<String, Object>> selectLatestByFactory();

    /** 上周/上月/上年数据，用于环比 */
    List<Map<String, Object>> selectPreviousByFactory();
}
