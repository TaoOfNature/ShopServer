package com.our.god.service.impl;

import com.our.god.utils.JwtUtil;
import org.springframework.stereotype.Service;
import com.our.god.dao.DeliveryMapper;
import com.our.god.model.Delivery;
import com.our.god.service.DeliveryService;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DeliveryServiceImpl implements DeliveryService {

    @Resource
    private DeliveryMapper mapper;

    @Override
    public Map<String, String> insert(String did, String name, String rid, String phone, String token) {
        Map<String, String> map = new HashMap<>();
        Delivery delivery = new Delivery(did, name, phone, rid);
        int n = mapper.insert(delivery);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "添加成功");
        } else {
            map.put("flag", "0");
            map.put("msg", "添加失败");
        }
        return map;
    }

    @Override
    public Map<String, String> updateByPrimaryKey(String did, String name, String rid, String phone, String token) {
        Map<String, String> map = new HashMap<>();
        Delivery delivery = new Delivery(did, name, phone, rid);
        int n = mapper.updateByPrimaryKey(delivery);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "修改成功");
        } else {
            map.put("flag", "0");
            map.put("msg", "修改失败");
        }
        return map;
    }

    @Override
    public Map<String, String> deleteByPrimaryKey(String did, String token) {
        Map<String, String> map = new HashMap<>();
        int n = mapper.deleteByPrimaryKey(did);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "删除成功");
        } else {
            map.put("flag", "0");
            map.put("msg", "删除失败");
        }
        return map;
    }

    @Override
    public Map<String, Object> selectByRoom(String rid, String token) {
        Map<String, Object> map = new HashMap<>();
        List<Delivery> list = mapper.selectByRoom(rid);
        map.put("flag", "1");
        map.put("msg", "");
        map.put("data", list);
        return map;
    }
}
