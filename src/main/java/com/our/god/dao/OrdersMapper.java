package com.our.god.dao;

import com.our.god.model.Orders;
import com.our.god.model.OrderDetials;

import java.util.List;
import java.util.Map;

public interface OrdersMapper {

    int insertSelective(Orders record);

    int updateByPrimaryKey(Orders record);

    int deleteOrder(String orderId);

    List<Orders> selectNoPayOrder();

    int cancelOrderList(List<String> oids);

    List<Map<String, String>> selectOrderByState(Map<String, Object> map);

    int updateByOrderId(Map<String, String> map);

    OrderDetials selectOrderDetilasByOrderId(String oid);

    Map<String, String> selectDeliveryIdByOrderId(String oid);

    OrderDetials selectWaitPayOrderDetilasByOrderId(String oid);
}