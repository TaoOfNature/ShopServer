package com.our.god.dao;

import com.our.god.model.Address;

import java.util.List;
import java.util.Map;

public interface AddressMapper {
    int deleteByPrimaryKey(String addrId);

    int insert(Address record);

    int insertSelective(Address record);

    Address selectByPrimaryKey(String addrId);

    int updateByPrimaryKeySelective(Address record);

    int updateByPrimaryKey(Address record);

    List<Map<String, String>> selectByUid(String uid);

    List<Address> selectByUidList(String uid);

    int setDefaultAddress(List<Address> list);

    Map<String, String> selectDefaultAddress(String uid);
}