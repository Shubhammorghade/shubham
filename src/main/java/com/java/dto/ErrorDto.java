package com.java.dto;
import java.util.Date;
public class ErrorDto {
    private Date date;
    private String msg;
    private String url;

    public ErrorDto(Date date,String msg,String url){
        this.msg = msg;
        this.date = date;
        this.url = url;
    }

    public Date getDate() {
        return date;
    }

    public String getMsg() {
        return msg;
    }

    public String getUrl() {
        return url;
    }
}
