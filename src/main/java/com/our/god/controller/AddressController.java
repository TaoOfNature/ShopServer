package com.our.god.controller;

import com.alibaba.fastjson.JSONObject;
import com.our.god.service.AddressService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AddressController {

    @Resource
    private AddressService addressService;

    @RequestMapping(value = "/addaddr", method = RequestMethod.POST)
    public Map<String, String> createAddress(String roomId, String detials, String isType, String name, String phone, String token) {
        return addressService.insertSelective(roomId, detials, isType, name, phone, token);
    }

    @RequestMapping(value = "/setdefaultaddr", method = RequestMethod.POST)
    public Map<String, Object> setDefaultAddress(String addrId, String token) {
        return addressService.setDefaultAddress(addrId, token);
    }

    @RequestMapping(value = "/updateaddr", method = RequestMethod.POST)
    public Map<String, String> updateAddress(String addrid, String roomId, String detials, String name, String phone, String token) {
        return addressService.updateData(addrid, roomId, detials, name, phone, token);
    }

    @RequestMapping(value = "/addresslist", method = RequestMethod.POST)
    public Map<String, Object> addressList(String token) {
        return addressService.selectByUid(token);
    }

    @RequestMapping(value = "/deleteaddr", method = RequestMethod.POST)
    public Map<String, String> deleteAddress(String addrId, String token) {
        return addressService.deleteByAddrId(addrId, token);
    }

    @RequestMapping(value = "/defaultaddress", method = RequestMethod.POST)
    public Map<String, Object> defaultAddress(String token) {
        return addressService.selectDefaultByUid(token);
    }
}
