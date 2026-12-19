package com.itxinfei.insurance.framework.influxdb;

import com.itxinfei.insurance.framework.influxdb.anno.Insert;

import java.util.List;

public interface InfluxDBBaseMapper<T> {

    @Insert
    void insertOne(T entity);

    @Insert
    void insertBatch(List<T> entityList);
}
