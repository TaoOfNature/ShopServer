package com.our.god.service.impl;

import com.our.god.dao.GoodsLifeMapper;
import com.our.god.model.GoodsLife;
import com.our.god.service.GoodsLifeService;
import com.our.god.utils.JwtUtil;
import com.our.god.utils.Utils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class GoodsLifeServiceImpl implements GoodsLifeService {

    @Resource
    private GoodsLifeMapper mapper;

    @Override
    public Map<String, Object> selectByShopId(String sid, String token) {
        Map<String, Object> map = new HashMap<>();
        List<GoodsLife> list = mapper.selectByShopId(sid);
        map.put("flag", "1");
        map.put("msg", "");
        map.put("data", list);
        return map;
    }

    @Override
    public Map<String, String> deleteByPrimaryKey(String lifeId, String token) {
        Map<String, String> map = new HashMap<>();
        int n = mapper.deleteByPrimaryKey(lifeId);
        map.put("flag", n > 0 ? "1" : "0");
        map.put("msg", n > 0 ? "删除成功" : "删除失败");
        return map;
    }

    @Override
    public Map<String, String> insert(String outputTime, String lifeTime, String gid, String sid, String isclosed, String token) {
        Map<String, String> map = new HashMap<>();
        GoodsLife goodsLife = new GoodsLife();
        goodsLife.setLifeId(Utils.getUUID());
        goodsLife.setEnterTime(Utils.getTime());
        goodsLife.setOutputTime(outputTime);
        goodsLife.setLifeTime(lifeTime);
        goodsLife.setEndTime(Utils.addTime(outputTime, lifeTime));
        goodsLife.setGid(gid);
        goodsLife.setSid(sid);
        goodsLife.setPid(JwtUtil.getId(token));
        goodsLife.setIsclosed(isclosed);
        int n = mapper.insert(goodsLife);
        map.put("flag", n > 0 ? "1" : "0");
        map.put("msg", n > 0 ? "添加成功" : "添加失败");
        return map;
    }

    @Override
    public Map<String, String> updateByPrimaryKey(String lifeId, String outputTime, String lifeTime, String pid, String isclosed, String token) {
        Map<String, String> map = new HashMap<>();
        GoodsLife goodsLife = new GoodsLife();
        goodsLife.setLifeId(lifeId);
        goodsLife.setEnterTime(Utils.getTime());
        goodsLife.setOutputTime(outputTime);
        goodsLife.setLifeTime(lifeTime);
        goodsLife.setEndTime(Utils.addTime(outputTime, lifeTime));
        goodsLife.setPid(JwtUtil.getId(token));
        goodsLife.setIsclosed(isclosed);
        int n = mapper.updateByPrimaryKey(goodsLife);
        map.put("flag", n > 0 ? "1" : "0");
        map.put("msg", n > 0 ? "修改成功" : "修改失败");
        return map;
    }
}
