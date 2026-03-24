package com.databi.BI.equipment.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 设备在线率 Mapper
 * 三张视图：EQUIPMENT_DAILY_SUMMARY_VIEWX(TP8,在线检测设备), VIEW_ONLINE(TP9/TP10,在线检测设备), EQUIP_AVAIL_SUMMARY_VWX2(TM5/TM6)
 * DATA_LEVEL: WEEKLY-周, MONTHLY-月, YEARLY-年
 */
@Mapper
public interface EquipmentOnlineRateMapper {

    /** TP8 - EQUIPMENT_DAILY_SUMMARY_VIEWX */
    List<Map<String, Object>> selectAllFromTp8();

    List<Map<String, Object>> selectByDataLevelFromTp8(@Param("dataLevel") String dataLevel);

    List<Map<String, Object>> selectLatestByFactoryFromTp8();

    /** TP9/TP10 - VIEW_ONLINE */
    List<Map<String, Object>> selectAllFromTp9Tp10();

    List<Map<String, Object>> selectByDataLevelFromTp9Tp10(@Param("dataLevel") String dataLevel);

    List<Map<String, Object>> selectLatestByFactoryFromTp9Tp10();

    /** TM5/TM6 - EQUIP_AVAIL_SUMMARY_VWX2 */
    List<Map<String, Object>> selectAllFromTm5Tm6();

    List<Map<String, Object>> selectByDataLevelFromTm5Tm6(@Param("dataLevel") String dataLevel);

    List<Map<String, Object>> selectLatestByFactoryFromTm5Tm6();

    /** 上周/上月/上年，用于环比 */
    List<Map<String, Object>> selectPreviousByFactoryFromTp8();

    List<Map<String, Object>> selectPreviousByFactoryFromTp9Tp10();

    List<Map<String, Object>> selectPreviousByFactoryFromTm5Tm6();

    /** 新增接口：EQUIPMENT_DAILY_SUMMARY_VIEW */
    List<Map<String, Object>> selectAllFromDailySummaryView();

    List<Map<String, Object>> selectByDataLevelFromDailySummaryView(@Param("dataLevel") String dataLevel);

    List<Map<String, Object>> selectLatestByFactoryFromDailySummaryView();

    List<Map<String, Object>> selectPreviousByFactoryFromDailySummaryView();

    /** 新增接口：EQUIPMENT_VIEW3 */
    List<Map<String, Object>> selectAllFromEquipmentView3();

    List<Map<String, Object>> selectByDataLevelFromEquipmentView3(@Param("dataLevel") String dataLevel);

    List<Map<String, Object>> selectLatestByFactoryFromEquipmentView3();

    List<Map<String, Object>> selectPreviousByFactoryFromEquipmentView3();
}
