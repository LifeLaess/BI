package com.databi.BI.basemetrics.service.impl;

import com.databi.BI.accuracy.mapper.ProcessAccuracyRateMapper;
import com.databi.BI.basemetrics.service.BaseMetricsService;
import com.databi.BI.basemetrics.vo.BaseMetricsVO;
import com.databi.BI.common.OracleMapConverter;
import com.databi.BI.equipment.mapper.EquipmentOnlineRateMapper;
import com.databi.BI.rfid.mapper.RfidReadRateSummaryMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 基地指标汇总服务实现
 * 合并准确率(PROCESS_THROUGHPUT_VIEW2)、在线率(VIEWX/VIEW_ONLINE/VWX2)、读取率(RFID_READ_RATE_SUMMARY_VIEW2)
 */
@Service
public class BaseMetricsServiceImpl implements BaseMetricsService {

    private final ProcessAccuracyRateMapper processAccuracyRateMapper;
    private final EquipmentOnlineRateMapper equipmentOnlineRateMapper;
    private final RfidReadRateSummaryMapper rfidReadRateSummaryMapper;

    public BaseMetricsServiceImpl(ProcessAccuracyRateMapper processAccuracyRateMapper,
                                  EquipmentOnlineRateMapper equipmentOnlineRateMapper,
                                  RfidReadRateSummaryMapper rfidReadRateSummaryMapper) {
        this.processAccuracyRateMapper = processAccuracyRateMapper;
        this.equipmentOnlineRateMapper = equipmentOnlineRateMapper;
        this.rfidReadRateSummaryMapper = rfidReadRateSummaryMapper;
    }

    @Override
    public List<BaseMetricsVO> findLatestByFactory() {
        List<Map<String, Object>> accuracyList = processAccuracyRateMapper.selectLatestByFactory();
        List<Map<String, Object>> onlineList = new ArrayList<>();
        onlineList.addAll(equipmentOnlineRateMapper.selectLatestByFactoryFromTp8());
        onlineList.addAll(equipmentOnlineRateMapper.selectLatestByFactoryFromTp9Tp10());
        onlineList.addAll(equipmentOnlineRateMapper.selectLatestByFactoryFromTm5Tm6());
        List<Map<String, Object>> readRateList = rfidReadRateSummaryMapper.selectLatestByFactory();
        return mergeAndConvert(accuracyList, onlineList, readRateList);
    }

    @Override
    public List<BaseMetricsVO> findPreviousByFactory() {
        List<Map<String, Object>> accuracyList = processAccuracyRateMapper.selectPreviousByFactory();
        List<Map<String, Object>> onlineList = new ArrayList<>();
        onlineList.addAll(equipmentOnlineRateMapper.selectPreviousByFactoryFromTp8());
        onlineList.addAll(equipmentOnlineRateMapper.selectPreviousByFactoryFromTp9Tp10());
        onlineList.addAll(equipmentOnlineRateMapper.selectPreviousByFactoryFromTm5Tm6());
        List<Map<String, Object>> readRateList = rfidReadRateSummaryMapper.selectPreviousByFactory();
        return mergeAndConvert(accuracyList, onlineList, readRateList);
    }

    @Override
    public List<BaseMetricsVO> findByDataLevel(String dataLevel) {
        List<Map<String, Object>> accuracyList = processAccuracyRateMapper.selectByDataLevel(dataLevel);
        List<Map<String, Object>> onlineList = new ArrayList<>();
        onlineList.addAll(equipmentOnlineRateMapper.selectByDataLevelFromTp8(dataLevel));
        onlineList.addAll(equipmentOnlineRateMapper.selectByDataLevelFromTp9Tp10(dataLevel));
        onlineList.addAll(equipmentOnlineRateMapper.selectByDataLevelFromTm5Tm6(dataLevel));
        List<Map<String, Object>> readRateList = rfidReadRateSummaryMapper.selectByDataLevel(dataLevel);
        return mergeAndConvert(accuracyList, onlineList, readRateList);
    }

    /**
     * 按 (FACTORY_NAME, DATA_LEVEL) 合并准确率、在线率、读取率
     */
    private List<BaseMetricsVO> mergeAndConvert(List<Map<String, Object>> accuracyList,
                                                List<Map<String, Object>> onlineList,
                                                List<Map<String, Object>> readRateList) {
        Map<String, Map<String, Object>> merged = new HashMap<>();
        for (Map<String, Object> row : accuracyList) {
            String key = makeKey(row);
            merged.put(key, new HashMap<>(row));
        }
        for (Map<String, Object> row : onlineList) {
            putIntoMerged(merged, row);
        }
        for (Map<String, Object> row : readRateList) {
            putIntoMerged(merged, row);
        }
        List<Map<String, Object>> result = new ArrayList<>(merged.values());
        return result.stream()
                .map(m -> new BaseMetricsVO(OracleMapConverter.toSerializable(m)))
                .collect(java.util.stream.Collectors.toList());
    }

    private void putIntoMerged(Map<String, Map<String, Object>> merged, Map<String, Object> row) {
        String key = makeKey(row);
        Map<String, Object> base = merged.get(key);
        if (base != null) {
            base.putAll(row);
        } else {
            merged.put(key, new HashMap<>(row));
        }
    }

    private String makeKey(Map<String, Object> row) {
        Object fn = row.get("FACTORY_NAME");
        Object dl = row.get("DATA_LEVEL");
        return (fn != null ? fn.toString() : "") + "|" + (dl != null ? dl.toString() : "");
    }
}
