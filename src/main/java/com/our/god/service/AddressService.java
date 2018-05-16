package com.our.god.service;

import java.util.Map;

public interface AddressService {

    Map<String, String> insertSelective(String roomId, String detials, String isType, String name, String phone, String token);

    Map<String, String> updateData(String addrid, String roomId, String detials, String name, String phone, String token);

    Map<String, Object> setDefaultAddress(String addrId, String token);

    Map<String, Object> selectByUid(String token);

    Map<String, String> deleteByAddrId(String addrId, String token);

    Map<String, Object> selectDefaultByUid(String token);

}
