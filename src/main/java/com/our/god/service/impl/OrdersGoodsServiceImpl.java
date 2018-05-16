package com.our.god.service.impl;

import com.our.god.dao.OrdersGoodsMapper;
import com.our.god.model.OrdersGoods;
import com.our.god.service.OrdersGoodsService;
import com.our.god.utils.JwtUtil;
import com.our.god.utils.Utils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrdersGoodsServiceImpl implements OrdersGoodsService {

    @Resource
    private OrdersGoodsMapper mapper;

    @Override
    public Map<String, String> insert(String gid, String oid, int amount, String token) {
        Map<String, String> map = new HashMap<>();
        OrdersGoods ordersGoods = new OrdersGoods();
        ordersGoods.setOgid(Utils.getUUID());
        ordersGoods.setGid(gid);
        ordersGoods.setOid(oid);
        ordersGoods.setOgamount(amount);
        int n = mapper.insert(ordersGoods);
        map.put("flag", n > 0 ? "1" : "0");
        map.put("msg", n > 0 ? "添加成功" : "添加失败");
        return map;
    }

    @Override
    public Map<String, Object> selectByoId(String oid, String token) {
        Map<String, Object> map = new HashMap<>();
        List<OrdersGoods> list = mapper.selectByoId(oid);
        map.put("flag", "1");
        map.put("msg", "");
        map.put("data", list);
        return map;
    }
}
