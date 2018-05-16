package com.our.god.service.impl;

import com.our.god.dao.GoodsMapper;
import com.our.god.dao.UserMapper;
import com.our.god.model.Goods;
import com.our.god.service.GoodsService;
import com.our.god.utils.FileUtil;
import com.our.god.utils.JwtUtil;
import com.our.god.utils.Utils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class GoodsServiceImpl implements GoodsService {

    @Resource
    private GoodsMapper mapper;

    @Override
    public Map<String, String> insertGoods(String name, float price, String description, String tid, MultipartFile icon, String token) {
        Map<String, String> map = new HashMap<>();
        Goods goods = new Goods();
        String path = FileUtil.reduceImg(icon, FileUtil.GOODSICONPATH);
        goods.setGimage(path);
        goods.setGoodsId(Utils.getUUID());
        goods.setGname(name);
        goods.setDescription(description);
        goods.setPrice(price);
        goods.setTid(tid);
        goods.setSales(0);
        int n = mapper.insertSelective(goods);
        map.put("flag", n > 0 ? "1" : "0");
        map.put("msg", n > 0 ? "添加成功" : "添加失败");
        return map;
    }

    @Override
    public Map<String, String> deleteGoods(String gid, String token) {
        Map<String, String> map = new HashMap<>();
        int n = mapper.deleteByPrimaryKey(gid);
        map.put("flag", n > 0 ? "1" : "0");
        map.put("msg", n > 0 ? "添加成功" : "添加失败");
        return map;
    }

    @Override
    public Map<String, String> updateGoods(String gid, String name, float price, String description, String tid, MultipartFile icon, String token) {
        Map<String, String> map = new HashMap<>();
        Goods goods = new Goods();
        if (icon != null) {
            String path = FileUtil.reduceImg(icon, FileUtil.GOODSICONPATH);
            goods.setGimage(path);
        }
        goods.setGoodsId(gid);
        goods.setGname(name);
        goods.setDescription(description);
        goods.setPrice(price);
        goods.setTid(tid);
        int n = 0;
        map.put("flag", n > 0 ? "1" : "0");
        map.put("msg", n > 0 ? "修改成功" : "修改失败");
        return map;
    }

    @Override
    public Map<String, Object> selectByTypeId(String tid, String token) {
        Map<String, Object> map = new HashMap<>();
        List<Goods> list = mapper.selectByTypeId(tid);
        map.put("flag", "1");
        map.put("msg", "");
        map.put("data", list);
        return map;
    }

    @Override
    public Map<String, Object> selectBygId(String gid, String token) {
        Map<String, Object> map = new HashMap<>();
        List<Goods> list = mapper.selectBygId(gid);
        map.put("flag", "1");
        map.put("msg", "");
        map.put("data", list);
        return map;
    }

    @Override
    public Map<String, Object> selectList() {
        Map<String, Object> map = new HashMap<>();
        List<Goods> list = mapper.selectList();
        map.put("flag", "1");
        map.put("msg", "");
        map.put("data", list);
        return map;
    }
}
