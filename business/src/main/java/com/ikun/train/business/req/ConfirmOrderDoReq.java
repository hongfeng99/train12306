package com.ikun.train.business.req;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
import java.util.List;

public class ConfirmOrderDoReq {


    /**
     * 会员id
     */
    private Long memberId;



    /**
     * 日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @NotNull(message = "【日期】不能为空")
    private Date date;

    /**
     * 车次编号
     */
    @NotBlank(message = "【车次编号】不能为空")
    private String trainCode;

    /**
     * 出发站
     */
    @NotBlank(message = "【出发站】不能为空")
    private String start;

    /**
     * 到达站
     */
    @NotBlank(message = "【到达站】不能为空")
    private String end;

    /**
     * 余票ID
     */
    @NotNull(message = "【余票ID】不能为空")
    private Long dailyTrainTicketId;

    /**
     * 车票
     */
    @NotEmpty(message = "【车票】不能为空")
    private List<ConfirmOrderTicketReq> tickets;


    /**
     * 验证码
     */
    @NotBlank(message = "【图片验证码】不能为空")
    private String imageCode;
    /**
     * 图片验证码token
     */
    @NotBlank(message = "【图片验证码】参数非法")
    private String imageCodeToken;

    public @NotEmpty(message = "【车票】不能为空") List<ConfirmOrderTicketReq> getTickets() {
        return tickets;
    }

    public void setTickets(@NotEmpty(message = "【车票】不能为空") List<ConfirmOrderTicketReq> tickets) {
        this.tickets = tickets;
    }

    public @NotNull(message = "【余票ID】不能为空") Long getDailyTrainTicketId() {
        return dailyTrainTicketId;
    }

    public void setDailyTrainTicketId(@NotNull(message = "【余票ID】不能为空") Long dailyTrainTicketId) {
        this.dailyTrainTicketId = dailyTrainTicketId;
    }

    public @NotBlank(message = "【到达站】不能为空") String getEnd() {
        return end;
    }

    public void setEnd(@NotBlank(message = "【到达站】不能为空") String end) {
        this.end = end;
    }

    public @NotBlank(message = "【出发站】不能为空") String getStart() {
        return start;
    }

    public void setStart(@NotBlank(message = "【出发站】不能为空") String start) {
        this.start = start;
    }

    public @NotBlank(message = "【车次编号】不能为空") String getTrainCode() {
        return trainCode;
    }

    public void setTrainCode(@NotBlank(message = "【车次编号】不能为空") String trainCode) {
        this.trainCode = trainCode;
    }

    public @NotNull(message = "【日期】不能为空") Date getDate() {
        return date;
    }

    public void setDate(@NotNull(message = "【日期】不能为空") Date date) {
        this.date = date;
    }

    public Long getMemberId() {
        return memberId;
    }

    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }

    public @NotBlank(message = "【图片验证码】参数非法") String getImageCodeToken() {
        return imageCodeToken;
    }

    public void setImageCodeToken(@NotBlank(message = "【图片验证码】参数非法") String imageCodeToken) {
        this.imageCodeToken = imageCodeToken;
    }

    public @NotBlank(message = "【图片验证码】不能为空") String getImageCode() {
        return imageCode;
    }

    public void setImageCode(@NotBlank(message = "【图片验证码】不能为空") String imageCode) {
        this.imageCode = imageCode;
    }

    @Override
    public String toString() {
        return "ConfirmOrderDoReq{" +
                "memberId=" + memberId +
                ", date=" + date +
                ", trainCode='" + trainCode + '\'' +
                ", start='" + start + '\'' +
                ", end='" + end + '\'' +
                ", dailyTrainTicketId=" + dailyTrainTicketId +
                ", tickets=" + tickets +
                ", imageCode='" + imageCode + '\'' +
                ", imageCodeToken='" + imageCodeToken + '\'' +
                '}';
    }
}
