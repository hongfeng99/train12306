package com.ikun.train.business.req;

import com.ikun.train.common.req.PageReq;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

public class DailyTrainCarriageQueryReq extends PageReq {

    private String TrainCode;

    @DateTimeFormat(pattern = "yyyy-mm-dd")
    private Date date;

    public String getTrainCode() {
        return TrainCode;
    }

    public void setTrainCode(String trainCode) {
        TrainCode = trainCode;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "DailyTrainCarriageQueryReq{" +
                "TrainCode='" + TrainCode + '\'' +
                ", date=" + date +
                "} " + super.toString();
    }
}
