package com.ikun.train.business.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.github.pagehelper.autoconfigure.PageHelperProperties;
import com.ikun.train.business.domain.DailyTrain;
import com.ikun.train.business.domain.DailyTrainExample;
import com.ikun.train.business.domain.Train;
import com.ikun.train.business.mapper.DailyTrainMapper;
import com.ikun.train.business.req.DailyTrainQueryReq;
import com.ikun.train.business.req.DailyTrainSaveReq;
import com.ikun.train.business.resp.DailyTrainQueryResp;
import com.ikun.train.common.resp.PageResp;
import com.ikun.train.common.util.SnowUtil;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class DailyTrainService {

    private static final Logger LOG = LoggerFactory.getLogger(DailyTrainService.class);

    @Resource
    private DailyTrainMapper dailyTrainMapper;

    @Autowired
    private PageHelperProperties pageHelperProperties;

    @Resource
    private TrainService trainService;
    @Autowired
    private DailyTrainStationService dailyTrainStationService;
    @Autowired
    private DailyTrainCarriageService dailyTrainCarriageService;
    @Autowired
    private DailyTrainSeatService dailyTrainSeatService;
    @Autowired
    private DailyTrainTicketService dailyTrainTicketService;
    @Autowired
    private SkTokenService skTokenService;


    public void save(DailyTrainSaveReq req){

        DateTime now = DateTime.now();
        DailyTrain dailyTrain = BeanUtil.copyProperties(req, DailyTrain.class);
        if(ObjectUtil.isNull(req.getId())){
            dailyTrain.setId(SnowUtil.getSnowflakeNextId());
            dailyTrain.setCreateTime(now);
            dailyTrain.setUpdateTime(now);
            dailyTrainMapper.insert(dailyTrain);
        }else {
            dailyTrain.setUpdateTime(now);
            dailyTrainMapper.updateByPrimaryKeySelective(dailyTrain);
        }
    }

    public PageResp<DailyTrainQueryResp>  queryList(DailyTrainQueryReq req) {
        DailyTrainExample dailyTrainExample = new DailyTrainExample();
        dailyTrainExample.setOrderByClause("id desc");
        DailyTrainExample.Criteria criteria = dailyTrainExample.createCriteria();
        if(ObjectUtil.isNotNull(req.getDate())){
            criteria.andDateEqualTo(req.getDate());
        }
        if(ObjectUtil.isNotNull(req.getCode())){
            criteria.andCodeEqualTo(req.getCode());
        }

        LOG.info("查询页码：{}", req.getPage());
        LOG.info("每页条数：{}", req.getSize());
        PageHelper.startPage(req.getPage(),req.getSize());
        List<DailyTrain> dailyTrainList = dailyTrainMapper.selectByExample(dailyTrainExample);

        PageInfo<DailyTrain> pageInfo = new PageInfo<>(dailyTrainList);
        LOG.info("总条数：{}", pageInfo.getTotal());
        LOG.info("总页数：{}", pageInfo.getPages());

        List<DailyTrainQueryResp> list = BeanUtil.copyToList(dailyTrainList, DailyTrainQueryResp.class);

        PageResp<DailyTrainQueryResp> pageResp = new PageResp<>();
        pageResp.setTotal(pageInfo.getTotal());
        pageResp.setList(list);

        return pageResp;
    }

    public void delete(Long id){
        dailyTrainMapper.deleteByPrimaryKey(id);
    }

    public void genDaily(Date date) {
        List<Train> list = trainService.selectAll();
        if(CollUtil.isEmpty(list)){
            LOG.info("没有车次可生成");
            return;
        }
        for(Train train : list){
            genDailyTrain(date, train);
        }


    }

    @Transactional
    protected void genDailyTrain(Date date, Train train) {
        // 先删除当日全部每日车次数据
        DailyTrainExample dailyTrainExample = new DailyTrainExample();
        dailyTrainExample.createCriteria().andCodeEqualTo(train.getCode())
                .andDateEqualTo(date);
        dailyTrainMapper.deleteByExample(dailyTrainExample);
        // 再生成当日全部每日车次数据
        DateTime now = DateTime.now();
        DailyTrain dailyTrain = BeanUtil.copyProperties(train, DailyTrain.class);
        dailyTrain.setDate(date);
        dailyTrain.setCreateTime(now);
        dailyTrain.setUpdateTime(now);
        dailyTrain.setId(SnowUtil.getSnowflakeNextId());
        dailyTrainMapper.insert(dailyTrain);

        // 生成该车次当日数据
        dailyTrainStationService.genDaily(date, train.getCode());
        LOG.info("结束生成日期为【{}】，车次为【{}】的车站信息", DateUtil.formatDate(date),train.getCode());

        // 生成该车次当日的车厢数据
        dailyTrainCarriageService.genDaily(date,train.getCode());
        LOG.info("开始生成日期为【{}】，车次为【{}】的车厢数据",DateUtil.formatDate(date),train.getCode());

        // 生成该车次当日的车座数据
        dailyTrainSeatService.genDaily(date,train.getCode());
        LOG.info("开始生成日期为【{}】，车次为【{}】的车座数据",DateUtil.formatDate(date),train.getCode());

        // 生成该车次当日的车票数据
        dailyTrainTicketService.genDaily(dailyTrain, date,train.getCode());
        LOG.info("开始生成日期为【{}】，车次为【{}】的车座数据",DateUtil.formatDate(date),train.getCode());

        // 生成令牌余量数据
        skTokenService.genDaily(date,train.getCode());

    }

}
