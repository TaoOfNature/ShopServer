package com.our.god.dao;

import com.our.god.model.School;
import com.our.god.model.SchoolAndRoom;

import java.util.List;

public interface SchoolMapper {
    int delete(String schoolId);

    int insert(School record);

    int update(School record);

    List<School> selectByShopId(String sid);

    List<School> select();

    List<SchoolAndRoom> selectList();
}