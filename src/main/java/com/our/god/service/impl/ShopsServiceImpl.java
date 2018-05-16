package com.our.god.service.impl;

import com.our.god.dao.ShopsMapper;
import com.our.god.model.Shops;
import com.our.god.service.ShopsService;
import com.our.god.utils.JwtUtil;
import com.our.god.utils.Utils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ShopsServiceImpl implements ShopsService {

    @Resource
    private ShopsMapper mapper;

    @Override
    public Map<String, String> insert(String name, String token) {
        Map<String, String> map = new HashMap<>();
        Shops shops = new Shops();
        shops.setShopId(Utils.getUUID());
        shops.setShopName(name);
        int n = mapper.insert(shops);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "添加店铺成功");
        } else {
            map.put("flag", "1");
            map.put("msg", "添加店铺失败");
        }
        return map;
    }

    @Override
    public Map<String, String> delete(String id, String token) {
        Map<String, String> map = new HashMap<>();
        int n = mapper.delete(id);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "删除店铺成功");
        } else {
            map.put("flag", "1");
            map.put("msg", "删除店铺失败");
        }
        return map;
    }

    @Override
    public Map<String, String> update(String id, String name, String token) {
        Map<String, String> map = new HashMap<>();
        Shops shops = new Shops();
        shops.setShopId(id);
        shops.setShopName(name);
        int n = mapper.update(shops);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "修改店铺成功");
        } else {
            map.put("flag", "1");
            map.put("msg", "修改店铺失败");
        }
        return map;
    }

    @Override
    public Map<String, Object> select(String token) {
        Map<String, Object> map = new HashMap<>();
        List<Shops> list = mapper.select();
        map.put("flag", "1");
        map.put("msg", "");
        map.put("list", list);
        return map;
    }
}
