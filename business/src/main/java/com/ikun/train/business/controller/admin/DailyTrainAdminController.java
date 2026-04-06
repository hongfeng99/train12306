package com.ikun.train.business.controller.admin;

import com.ikun.train.business.req.DailyTrainQueryReq;
import com.ikun.train.business.req.DailyTrainSaveReq;
import com.ikun.train.business.resp.DailyTrainQueryResp;
import com.ikun.train.business.service.DailyTrainService;
import com.ikun.train.common.resp.CommonResp;
import com.ikun.train.common.resp.PageResp;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@RequestMapping("/admin/daily-train")
public class DailyTrainAdminController {

    @Resource
    private DailyTrainService dailyTrainService;

    @PostMapping("/save")
    public CommonResp<Object> register(@Valid @RequestBody DailyTrainSaveReq req) {
        dailyTrainService.save(req);
        return new CommonResp<>();
    }

    @GetMapping("/query-list")
    public CommonResp<PageResp<DailyTrainQueryResp>> queryList(@Valid DailyTrainQueryReq req) {

        PageResp<DailyTrainQueryResp> pageResp = dailyTrainService.queryList(req);
        return new CommonResp<>(pageResp);
    }

    @DeleteMapping("/delete/{id}")
    public CommonResp<Object> delete(@PathVariable Long id) {

        dailyTrainService.delete(id);
        return new CommonResp<>();
    }
/*
    @GetMapping("/queryByDateOrCode")
    public CommonResp<List<DailyTrainQueryResp>> queryByDateOrCode(@Valid DailyTrainQueryReq req) {
        List<DailyTrainQueryResp> resp = dailyTrainService.queryByDateOrCode(req);
        return new CommonResp<>(resp);
    }*/

    @GetMapping("/gen-daily/{date}")
    public CommonResp<Object> genDaily(@PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date date) {

        dailyTrainService.genDaily(date);
        return new CommonResp<>();
    }

}
