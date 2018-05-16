package com.our.god.dao;

import com.our.god.model.Partner;

import java.util.List;

public interface PartnerMapper {
    int deleteByPrimaryKey(String partnerId);

    int insert(Partner record);

    List<Partner> selectByShopId(String sid);

    int updateByPrimaryKey(Partner record);

}