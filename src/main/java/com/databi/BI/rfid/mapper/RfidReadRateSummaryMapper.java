package com.databi.BI.rfid.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * RFID 读率汇总视图 Mapper
 * DATA_LEVEL: WEEKLY-周数据, MONTHLY-月数据, YEARLY-年数据
 */
@Mapper
public interface RfidReadRateSummaryMapper {

    List<Map<String, Object>> selectAll();

    /**
     * 按 DATA_LEVEL 动态查询
     * @param dataLevel WEEKLY/MONTHLY/YEARLY，为空则查全部
     */
    List<Map<String, Object>> selectByDataLevel(@Param("dataLevel") String dataLevel);

    /**
     * 每个工厂取最新一周、一月、一年的汇总（TP8/TP9/TP10 各3条：周+月+年）
     */
    List<Map<String, Object>> selectLatestByFactory();

    /** 上周/上月/上年，用于环比 */
    List<Map<String, Object>> selectPreviousByFactory();
}
