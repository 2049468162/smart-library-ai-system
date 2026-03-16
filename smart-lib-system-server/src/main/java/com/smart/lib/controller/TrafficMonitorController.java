package com.smart.lib.controller;

import com.smart.lib.service.TrafficMonitorService;
import com.smart.lib.util.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 人流监控控制器层
 * 提供人流量数据查询API接口
 */
@RestController
@CrossOrigin
@RequestMapping("/api/traffic")
public class TrafficMonitorController {
    
    private static final Logger log = LoggerFactory.getLogger(TrafficMonitorController.class);
    
    @Autowired
    private TrafficMonitorService trafficMonitorService;
    
    /**
     * 获取今日人流量数据
     * GET /api/traffic/today
     * @return Response对象,包含今日24小时的人流量数据
     */
    @GetMapping("/today")
    public Response getTodayTraffic() {
        try {
            log.info("Received request to get today's traffic data");
            Response response = trafficMonitorService.getTodayTrafficData();
            log.info("Successfully retrieved today's traffic data");
            return response;
        } catch (Exception e) {
            log.error("Failed to get today's traffic data", e);
            return new Response(500, "服务器内部错误", null);
        }
    }
    
    /**
     * 获取本周人流量数据
     * GET /api/traffic/week
     * @return Response对象,包含本周7天的人流量数据
     */
    @GetMapping("/week")
    public Response getWeekTraffic() {
        try {
            log.info("Received request to get week's traffic data");
            Response response = trafficMonitorService.getWeekTrafficData();
            log.info("Successfully retrieved week's traffic data");
            return response;
        } catch (Exception e) {
            log.error("Failed to get week's traffic data", e);
            return new Response(500, "服务器内部错误", null);
        }
    }
}
