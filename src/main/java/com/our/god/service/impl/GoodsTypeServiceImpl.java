package com.our.god.service.impl;

import com.our.god.dao.GoodsTypeMapper;
import com.our.god.model.GoodsType;
import com.our.god.model.GoodsTypeGoods;
import com.our.god.service.GoodsTypeService;
import com.our.god.utils.JwtUtil;
import com.our.god.utils.Utils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class GoodsTypeServiceImpl implements GoodsTypeService {

    @Resource
    private GoodsTypeMapper mapper;

    @Override
    public Map<String, String> deleteByPrimaryKey(String typeId, String token) {
        Map<String, String> map = new HashMap<>();
        int n = mapper.deleteByPrimaryKey(typeId);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "删除分类成功");
        } else {
            map.put("flag", "0");
            map.put("msg", "删除分类失败");
        }
        return map;
    }

    @Override
    public Map<String, String> insert(String name, String token) {
        Map<String, String> map = new HashMap<>();
        GoodsType goodsType = new GoodsType();
        goodsType.setTypeId(Utils.getUUID());
        goodsType.setTname(name);
        int n = mapper.insert(goodsType);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "添加分类成功");
        } else {
            map.put("flag", "0");
            map.put("msg", "添加分类失败");
        }
        return map;
    }

    @Override
    public Map<String, String> updateByPrimaryKey(String id, String name, String token) {
        Map<String, String> map = new HashMap<>();
        GoodsType goodsType = new GoodsType();
        goodsType.setTypeId(id);
        goodsType.setTname(name);
        int n = mapper.updateByPrimaryKey(goodsType);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "修改分类成功");
        } else {
            map.put("flag", "0");
            map.put("msg", "修改分类失败");
        }
        return map;
    }

    @Override
    public Map<String, Object> select(String token) {
        Map<String, Object> map = new HashMap<>();
        List<GoodsType> list = mapper.select();
        map.put("flag", "1");
        map.put("msg", "");
        map.put("types", list);
        return map;
    }

    @Override
    public Map<String, Object> selectList(String token) {
        Map<String, Object> map = new HashMap<>();
        List<GoodsTypeGoods> list = mapper.selectList();
        map.put("flag", "1");
        map.put("msg", "");
        map.put("data", list);
        return map;
    }
}
