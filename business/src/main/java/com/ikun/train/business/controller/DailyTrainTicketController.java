package com.ikun.train.business.controller;

import com.ikun.train.business.req.DailyTrainTicketQueryReq;
import com.ikun.train.business.resp.DailyTrainTicketQueryResp;
import com.ikun.train.business.service.DailyTrainTicketService;
import com.ikun.train.common.resp.CommonResp;
import com.ikun.train.common.resp.PageResp;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/daily-train-ticket")
public class DailyTrainTicketController {

    @Resource
    private DailyTrainTicketService dailyTrainTicketService;


    @GetMapping("/query-list")
    public CommonResp<PageResp<DailyTrainTicketQueryResp>> queryList(@Valid DailyTrainTicketQueryReq req) {

        PageResp<DailyTrainTicketQueryResp> pageResp = dailyTrainTicketService.queryList(req);
        return new CommonResp<>(pageResp);
    }

}
