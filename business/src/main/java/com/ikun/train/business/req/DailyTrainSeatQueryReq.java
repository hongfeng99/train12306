package com.ikun.train.business.req;

import com.ikun.train.common.req.PageReq;

public class DailyTrainSeatQueryReq extends PageReq {

    private String TrainCode;

    public String getTrainCode() {
        return TrainCode;
    }

    public void setTrainCode(String trainCode) {
        TrainCode = trainCode;
    }

    @Override
    public String toString() {
        return "DailyTrainSeatQueryReq{" +
                "TrainCode='" + TrainCode + '\'' +
                "} " + super.toString();
    }
}
