package com.databi.BI.equipment.controller;

import com.databi.BI.equipment.service.EquipmentOnlineRateService;
import com.databi.BI.equipment.vo.EquipmentOnlineRateVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 设备在线率 REST API 控制器
 * 数据来源：EQUIPMENT_DAILY_SUMMARY_VIEWX(TP8,在线检测设备), VIEW_ONLINE(TP9/TP10,在线检测设备), EQUIP_AVAIL_SUMMARY_VWX2(TM5/TM6)
 * dataLevel: WEEKLY-周, MONTHLY-月, YEARLY-年
 */
@Slf4j
@RestController
@RequestMapping("/api/equipment-online-rate")
public class EquipmentOnlineRateController {

    private final EquipmentOnlineRateService equipmentOnlineRateService;

    public EquipmentOnlineRateController(EquipmentOnlineRateService equipmentOnlineRateService) {
        this.equipmentOnlineRateService = equipmentOnlineRateService;
    }

    /**
     * 查询列表，支持按 dataLevel 过滤
     * @param dataLevel 可选，WEEKLY/MONTHLY/YEARLY，不传则返回全部
     */
    @GetMapping
    public List<EquipmentOnlineRateVO> list(
            @RequestParam(required = false) String dataLevel) {
        log.info("GET /api/equipment-online-rate dataLevel={}", dataLevel);
        List<EquipmentOnlineRateVO> result;
        if (dataLevel == null || dataLevel.trim().isEmpty()) {
            result = equipmentOnlineRateService.findAll();
        } else {
            result = equipmentOnlineRateService.findByDataLevel(dataLevel.trim().toUpperCase());
        }
        log.info("GET /api/equipment-online-rate 返回 {} 条", result.size());
        return result;
    }

    /**
     * 按工厂汇总：每个工厂(TP8/TP9/TP10/TM5/TM6)取最新一周、一月、一年的汇总
     */
    @GetMapping("/by-factory")
    public List<EquipmentOnlineRateVO> listByFactory() {
        log.info("GET /api/equipment-online-rate/by-factory");
        List<EquipmentOnlineRateVO> result = equipmentOnlineRateService.findLatestByFactory();
        log.info("GET /api/equipment-online-rate/by-factory 返回 {} 条", result.size());
        return result;
    }
}
