package com.our.god.controller;

import com.our.god.service.GoodsTypeService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class GoodsTypeController {
    @Resource
    private GoodsTypeService goodsTypeService;

    @RequestMapping(value = "/addtype", method = RequestMethod.POST)
    public Map<String, String> insert(String name, String token) {
        return goodsTypeService.insert(name, token);
    }

    @RequestMapping(value = "/deletetype", method = RequestMethod.POST)
    public Map<String, String> delete(String gtid, String token) {
        return goodsTypeService.deleteByPrimaryKey(gtid, token);
    }

    @RequestMapping(value = "/updatetype", method = RequestMethod.POST)
    public Map<String, String> update(String gtid, String name, String token) {
        return goodsTypeService.updateByPrimaryKey(gtid, name, token);
    }

    @RequestMapping(value = "/selecttype")
    public Map<String, Object> select(String token) {
        return goodsTypeService.select(token);
    }

    @RequestMapping(value = "/goodslist")
    public Map<String, Object> selectList(String token) {
        return goodsTypeService.selectList(token);
    }
}
