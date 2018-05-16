package com.our.god.controller;

import com.our.god.service.GoodsService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class GoodsController {

    @Resource
    private GoodsService goodsService;

    @RequestMapping(value = "/addgoods", method = RequestMethod.POST)
    public Map<String, String> insertGoods(String name, float price, String description, String tid, MultipartFile icon, String token) {
        return goodsService.insertGoods(name, price, description, tid, icon, token);
    }

    @RequestMapping(value = "/delgoods", method = RequestMethod.POST)
    public Map<String, String> deleteGoods(String gid, String token) {
        return goodsService.deleteGoods(gid, token);
    }

    @RequestMapping(value = "/updategoods", method = RequestMethod.POST)
    public Map<String, String> updateGoods(String gid, String name, float price, String description, String tid,
                                           @RequestParam(value = "icon", required = false) MultipartFile icon, String token) {
        return goodsService.updateGoods(gid, name, price, description, tid, icon, token);
    }

//    @RequestMapping(value = "/goodslist")
//    public Map<String, Object> selectByTypeId(String tid, String token) {
//        return goodsService.selectByTypeId(tid, token);
//    }

    @RequestMapping(value = "/goods", method = RequestMethod.GET)
    public Map<String, Object> selectBygId(String gid, String token) {
        return goodsService.selectByTypeId(gid, token);
    }

    @RequestMapping(value = "/goods123")
    public Map<String, Object> selectList() {
        return goodsService.selectList();
    }
}
