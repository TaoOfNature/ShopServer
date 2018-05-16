package com.our.god.controller;

import com.our.god.service.ShopsService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ShopsController {

    @Resource
    private ShopsService shopsService;

    @RequestMapping(value = "/addshop", method = RequestMethod.POST)
    public Map<String, String> addShop(String name, String token) {
        return shopsService.insert(name, token);
    }

    @RequestMapping(value = "/deleteshop", method = RequestMethod.POST)
    public Map<String, String> deleteShop(String id, String token) {
        return shopsService.delete(id, token);
    }

    @RequestMapping(value = "/updateshop", method = RequestMethod.POST)
    public Map<String, String> updateShop(String id, String name, String token) {
        return shopsService.update(id, name, token);
    }

    @RequestMapping(value = "/selectshop", method = RequestMethod.POST)
    public Map<String, Object> selectShop(String token) {
        return shopsService.select(token);
    }
}
