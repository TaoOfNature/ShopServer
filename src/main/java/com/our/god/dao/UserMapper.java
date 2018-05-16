package com.our.god.dao;

import org.mybatis.spring.annotation.MapperScan;
import com.our.god.model.User;

import java.util.Map;

@MapperScan
public interface UserMapper {
    int deleteByPrimaryKey(String userId);

    int insert(User record);

    int insertSelective(User record);

    User selectByPrimaryKey(String userId);

    int updateByPrimaryKeySelective(User record);

    int updateByPrimaryKey(User record);

    int isFirstRegister(String phone);

    User selectByPhone(String phone);

    int changePassword(Map<String, String> map);

    Map<String, String> selectByUserId(String userId);

    String selectToken(String userId);

    int updateToken(Map<String, String> map);
}