package com.our.god.service;

import java.util.Map;

public interface PartnerService {
    Map<String, String> deleteByPrimaryKey(String partnerId, String token);

    Map<String, String> insert(String pname,
                               String pphone,
                               String sid,
                               String onduty, String token);

    Map<String, Object> selectByShopId(String sid, String token);

    Map<String, String> updateByPrimaryKey(String partnerId,
                                           String pname,
                                           String pphone,
                                           String onduty, String token);
}
