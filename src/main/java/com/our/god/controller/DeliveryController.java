package com.our.god.controller;

import com.our.god.service.DeliveryService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class DeliveryController {

    @Resource
    private DeliveryService deliveryService;

    @RequestMapping(value = "/adddeliver", method = RequestMethod.POST)
    public Map<String, String> insertDeliver(String did, String name, String rid, String phone, String token) {
        return deliveryService.insert(did, name, rid, phone, token);
    }

    @RequestMapping(value = "/updatedeliver", method = RequestMethod.POST)
    public Map<String, String> updateByPrimaryKey(String did, String name, String rid, String phone, String token) {
        return deliveryService.updateByPrimaryKey(did, name, rid, phone, token);
    }

    @RequestMapping(value = "/deldeliver", method = RequestMethod.POST)
    public Map<String, String> deleteByPrimaryKey(String did, String token) {
        return deliveryService.deleteByPrimaryKey(did, token);
    }

    @RequestMapping(value = "/selectdeliver", method = RequestMethod.POST)
    public Map<String, Object> selectByRoom(String rid, String token) {
        return deliveryService.selectByRoom(rid, token);
    }
}
