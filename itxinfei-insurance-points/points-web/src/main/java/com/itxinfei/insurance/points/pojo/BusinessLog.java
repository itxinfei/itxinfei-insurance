package com.itxinfei.insurance.points.pojo;

import lombok.Data;
import org.influxdb.annotation.Column;
import org.influxdb.annotation.Measurement;

/**
 * BusinessLog.java
 * @describe: 数据埋点实体类--入库时间序列数据库
 */
@Data
@Measurement(database = "point_data", name = "log")
public class BusinessLog {

        @Column(name = "request_id")
    public String requestId;

        @Column(name = "host")
    public String host;

        @Column(name = "host_address")
    public String hostAddress;

        @Column(name = "request_uri", tag = true)
    public String requestUri;

        @Column(name = "request_method", tag = true)
    public String requestMethod;

        @Column(name = "request_body")
    public String requestBody;

        @Column(name = "response_body")
    public String responseBody;

        @Column(name = "response_code", tag = true)
    public String responseCode;

        @Column(name = "response_msg")
    public String responseMsg;

        @Column(name = "user_id")
    public String userId;

        @Column(name = "user_name")
    public String userName;

        @Column(name = "business_type")
    public String businessType;

        @Column(name = "device_number")
    public String deviceNumber;

        @Column(name = "company_no")
    public String companyNO;

        @Column(name = "sex")
    public String sex;

        @Column(name = "create_by")
    public Long createBy;

        @Column(name = "update_by")
    public Long updateBy;

        @Column(name = "data_state", tag = true)
    public String dataState ="0";

        @Column(name = "province")
    public String province;

        @Column(name = "city")
    public String city;

}
