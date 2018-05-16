package com.our.god.dao;

import com.our.god.model.Opinion;

import java.util.List;

public interface OpinionMapper {

    int insertSelective(Opinion record);

    List<Opinion> select();
}