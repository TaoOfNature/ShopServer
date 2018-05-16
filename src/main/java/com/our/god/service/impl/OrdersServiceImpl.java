package com.our.god.service.impl;

import com.our.god.dao.OrdersGoodsMapper;
import com.our.god.dao.OrdersMapper;
import com.our.god.model.OrderDetials;
import com.our.god.model.Orders;
import com.our.god.model.OrdersGoods;
import com.our.god.service.OrdersService;
import com.our.god.utils.JwtUtil;
import com.our.god.utils.Utils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrdersServiceImpl implements OrdersService {

    @Resource
    private OrdersMapper mapper;

    @Resource
    private OrdersGoodsMapper ordersGoodsMapper;

    @Override
    public Map<String, String> insertSelective(String[] gid, Integer[] amount, String money, String addr, String token) {
        Map<String, String> map = new HashMap<>();
        Orders orders = new Orders();
        orders.setOrderId(Utils.getUUID());
        orders.setOrderNo(Utils.getOrderNumber());
        orders.setMoney(Float.parseFloat(money));
        orders.setOrderTime(Utils.getTime());
        orders.setAddressId(addr);
        orders.setPayState("待支付");
        int n = mapper.insertSelective(orders);
        if (n > 0) {
            List<OrdersGoods> list = new ArrayList<>();
            for (int i = 0; i < gid.length; i++) {
                OrdersGoods og = new OrdersGoods();
                og.setOgid(Utils.getUUID());
                og.setGid(gid[i]);
                og.setOid(orders.getOrderId());
                og.setOgamount(amount[i]);
                list.add(og);
            }
            ordersGoodsMapper.insertList(list);
            map.put("flag", "1");
            map.put("msg", "已成功下单");
            map.put("oid", orders.getOrderId());
        } else {
            map.put("flag", "0");
            map.put("msg", "下单失败，请稍后重试");
        }
        return map;
    }

    @Override
    public Map<String, String> updateByPrimaryKey(String orderId, String payType, String payNum, String token) {
        Map<String, String> map = new HashMap<>();
        Orders orders = new Orders();
        orders.setOrderId(orderId);
        orders.setPayType(payType);
        orders.setPayNum(payNum);
        orders.setPayTime(Utils.getTime());
        orders.setPayState("已支付");
        orders.setDeliId(mapper.selectDeliveryIdByOrderId(orderId).get("delivery_id"));
        int n = mapper.updateByPrimaryKey(orders);
        map.put("flag", n > 0 ? "1" : "0");
        map.put("msg", n > 0 ? "支付成功" : "支付失败");
        return map;
    }

    @Override
    public Map<String, String> updateByOrderId(String orderId, String token) {
        Map<String, String> map = new HashMap<>();
        Map<String, String> parma = new HashMap<>(2);
        parma.put("state", "已取消");
        parma.put("oid", orderId);
        int n = mapper.updateByOrderId(parma);
        map.put("flag", n > 0 ? "1" : "0");
        map.put("msg", n > 0 ? "取消成功" : "取消失败");
        return map;
    }

    @Override
    public Map<String, Object> selectOrderByState(String state, Integer page, String token) {
        Map<String, Object> map = new HashMap<>();
        Map<String, Object> pama = new HashMap<>(3);
        pama.put("state", state);
        pama.put("uid", JwtUtil.getId(token));
        pama.put("page", (page - 1) * 10);
        List<Map<String, String>> list = mapper.selectOrderByState(pama);
        map.put("flag", "1");
        map.put("msg", "成功");
        map.put("data", list);
        return map;
    }

    @Override
    public Map<String, Object> selectOrderDetilasByOrderId(String oid, String token) {
        Map<String, Object> map = new HashMap<>();
        OrderDetials list = mapper.selectOrderDetilasByOrderId(oid);
        map.put("flag", "1");
        map.put("msg", "成功");
        map.put("data", list);
        return map;
    }

    @Override
    public Map<String, Object> selectWaitPayOrderDetilasByOrderId(String oid, String token) {
        Map<String, Object> map = new HashMap<>();
        OrderDetials list = mapper.selectWaitPayOrderDetilasByOrderId(oid);
        map.put("flag", "1");
        map.put("msg", "成功");
        map.put("data", list);
        return map;
    }

}
