package com.databi.BI.equipment.service;

import com.databi.BI.equipment.vo.EquipmentOnlineRateVO;

import java.util.List;

/**
 * 设备在线率服务接口
 * 视图：EQUIPMENT_DAILY_SUMMARY_VIEWX(TP8,在线检测设备), VIEW_ONLINE(TP9/TP10,在线检测设备), EQUIP_AVAIL_SUMMARY_VWX2(TM5/TM6)
 * DATA_LEVEL: WEEKLY-周, MONTHLY-月, YEARLY-年
 */
public interface EquipmentOnlineRateService {

    List<EquipmentOnlineRateVO> findAll();

    List<EquipmentOnlineRateVO> findByDataLevel(String dataLevel);

    List<EquipmentOnlineRateVO> findLatestByFactory();

    /** 新增接口：EQUIPMENT_DAILY_SUMMARY_VIEW + EQUIPMENT_VIEW3 */
    List<EquipmentOnlineRateVO> findAllFromAltViews();

    List<EquipmentOnlineRateVO> findByDataLevelFromAltViews(String dataLevel);

    List<EquipmentOnlineRateVO> findLatestByFactoryFromAltViews();

    List<EquipmentOnlineRateVO> findPreviousByFactoryFromAltViews();
}
