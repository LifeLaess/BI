package com.databi.BI.rfid.controller;

import com.databi.BI.rfid.service.RfidReadRateSummaryService;
import com.databi.BI.rfid.vo.RfidReadRateSummaryVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * RFID 读率汇总 REST API 控制器
 * dataLevel: WEEKLY-周数据, MONTHLY-月数据, YEARLY-年数据
 */
@Slf4j
@RestController
@RequestMapping("/api/rfid-read-rate-summary")
public class RfidReadRateSummaryController {

    private final RfidReadRateSummaryService rfidReadRateSummaryService;

    public RfidReadRateSummaryController(RfidReadRateSummaryService rfidReadRateSummaryService) {
        this.rfidReadRateSummaryService = rfidReadRateSummaryService;
    }

    /**
     * 查询列表，支持按 dataLevel 过滤
     * @param dataLevel 可选，WEEKLY/MONTHLY/YEARLY，不传则返回全部
     */
    @GetMapping
    public List<RfidReadRateSummaryVO> list(
            @RequestParam(required = false) String dataLevel) {
        log.info("GET /api/rfid-read-rate-summary dataLevel={}", dataLevel);
        List<RfidReadRateSummaryVO> result;
        if (dataLevel == null || dataLevel.trim().isEmpty()) {
            result = rfidReadRateSummaryService.findAll();
        } else {
            result = rfidReadRateSummaryService.findByDataLevel(dataLevel.trim().toUpperCase());
        }
        log.info("GET /api/rfid-read-rate-summary 返回 {} 条", result.size());
        return result;
    }

    /**
     * 按工厂汇总：每个工厂(TP8/TP9/TP10等)取最新一周、一月、一年的汇总
     * 返回 9 条：3工厂 × 3级别(周/月/年)
     */
    @GetMapping("/by-factory")
    public List<RfidReadRateSummaryVO> listByFactory() {
        log.info("GET /api/rfid-read-rate-summary/by-factory");
        List<RfidReadRateSummaryVO> result = rfidReadRateSummaryService.findLatestByFactory();
        log.info("GET /api/rfid-read-rate-summary/by-factory 返回 {} 条", result.size());
        return result;
    }
}
