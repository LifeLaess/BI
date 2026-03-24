package com.databi.BI.basemetrics.controller;

import com.databi.BI.basemetrics.service.BaseMetricsService;
import com.databi.BI.basemetrics.vo.BaseMetricsVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 基地指标汇总 REST API 控制器
 * TP8/TP9/TP10/TM5/TM6 的准确率+在线率，按周/月/年区分
 */
@Slf4j
@RestController
@RequestMapping("/api/base-metrics")
public class BaseMetricsController {

    private final BaseMetricsService baseMetricsService;

    public BaseMetricsController(BaseMetricsService baseMetricsService) {
        this.baseMetricsService = baseMetricsService;
    }

    /**
     * 每个基地取最新周/月/年汇总（含准确率、在线率）
     */
    @GetMapping("/by-factory")
    public List<BaseMetricsVO> listByFactory() {
        log.info("GET /api/base-metrics/by-factory");
        List<BaseMetricsVO> result = baseMetricsService.findLatestByFactory();
        log.info("GET /api/base-metrics/by-factory 返回 {} 条", result.size());
        return result;
    }

    /**
     * 上周/上月/上年数据，用于环比比较
     * 配合 /by-factory 可计算环比：(本期-上期)/上期
     */
    @GetMapping("/by-factory/previous")
    public List<BaseMetricsVO> listPreviousByFactory() {
        log.info("GET /api/base-metrics/by-factory/previous");
        List<BaseMetricsVO> result = baseMetricsService.findPreviousByFactory();
        log.info("GET /api/base-metrics/by-factory/previous 返回 {} 条", result.size());
        return result;
    }

    /**
     * 按数据级别查询
     * @param dataLevel WEEKLY/MONTHLY/YEARLY
     */
    @GetMapping
    public List<BaseMetricsVO> list(
            @RequestParam(required = false) String dataLevel) {
        log.info("GET /api/base-metrics dataLevel={}", dataLevel);
        List<BaseMetricsVO> result;
        if (dataLevel == null || dataLevel.trim().isEmpty()) {
            result = baseMetricsService.findLatestByFactory();
        } else {
            result = baseMetricsService.findByDataLevel(dataLevel.trim().toUpperCase());
        }
        log.info("GET /api/base-metrics 返回 {} 条", result.size());
        return result;
    }
}
