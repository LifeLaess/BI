package com.databi.BI.rfid.service;

import com.databi.BI.rfid.vo.RfidReadRateSummaryVO;

import java.util.List;

/**
 * RFID 读率汇总服务接口
 * DATA_LEVEL: WEEKLY-周数据, MONTHLY-月数据, YEARLY-年数据
 */
public interface RfidReadRateSummaryService {

    List<RfidReadRateSummaryVO> findAll();

    /**
     * 按数据级别查询
     * @param dataLevel WEEKLY/MONTHLY/YEARLY，null 或空则查全部
     */
    List<RfidReadRateSummaryVO> findByDataLevel(String dataLevel);

    /**
     * 每个工厂取最新周/月/年汇总（如 TP8/TP9/TP10 各3条）
     */
    List<RfidReadRateSummaryVO> findLatestByFactory();
}
