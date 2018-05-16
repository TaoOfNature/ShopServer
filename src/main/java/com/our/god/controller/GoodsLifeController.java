package com.our.god.controller;

import com.our.god.service.GoodsLifeService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class GoodsLifeController {
    @Resource
    private GoodsLifeService goodsLifeService;

    @RequestMapping(value = "/selglife", method = RequestMethod.POST)
    public Map<String, Object> selectByShopId(String sid, String token) {
        return goodsLifeService.selectByShopId(sid, token);
    }

    @RequestMapping(value = "/delglife", method = RequestMethod.POST)
    public Map<String, String> deleteByPrimaryKey(String lifeId, String token) {
        return goodsLifeService.deleteByPrimaryKey(lifeId, token);
    }

    @RequestMapping(value = "/addglife", method = RequestMethod.POST)
    public Map<String, String> insert(String outputTime,
                                      String lifeTime,
                                      String gid,
                                      String sid,
                                      String isclosed, String token) {
        return goodsLifeService.insert(outputTime, lifeTime, gid, sid, isclosed, token);
    }

    @RequestMapping(value = "/updateglife", method = RequestMethod.POST)
    public Map<String, String> updateByPrimaryKey(String lifeId,
                                                  String outputTime,
                                                  String lifeTime,
                                                  String pid,
                                                  String isclosed, String token) {
        return goodsLifeService.updateByPrimaryKey(lifeId, outputTime, lifeTime, pid, isclosed, token);
    }
}
