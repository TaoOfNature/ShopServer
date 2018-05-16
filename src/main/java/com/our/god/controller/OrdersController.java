package com.our.god.controller;

import com.our.god.service.OrdersService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class OrdersController {

    @Resource
    private OrdersService service;

    @RequestMapping(value = "/addorder", method = RequestMethod.POST)
    public Map<String, String> insertSelective(@RequestParam("gid") String[] gid, @RequestParam("amount") Integer[] amount,
                                               @RequestParam("money") String money, @RequestParam("addr") String addr,
                                               @RequestParam("token") String token) {
        return service.insertSelective(gid, amount, money, addr, token);
    }

    @RequestMapping(value = "/payorder", method = RequestMethod.POST)
    public Map<String, String> updateByPrimaryKey(String orderId, String payType, String payNum, String token) {
        return service.updateByPrimaryKey(orderId, payType, payNum, token);
    }

    @RequestMapping(value = "/orderlist", method = RequestMethod.POST)
    public Map<String, Object> selectOrderByState(String state, Integer page, String token) {
        return service.selectOrderByState(state, page, token);
    }

    @RequestMapping(value = "/cancelorder", method = RequestMethod.POST)
    public Map<String, String> cancelOrder(String oid, String token) {
        return service.updateByOrderId(oid, token);
    }

    @RequestMapping(value = "/orderdetials", method = RequestMethod.POST)
    public Map<String, Object> selectWaitPayDetilasByOrderId(String oid, String token) {
        return service.selectOrderDetilasByOrderId(oid, token);
    }

    @RequestMapping(value = "/orderPaydetials", method = RequestMethod.POST)
    public Map<String, Object> selectWaitPayOrderDetilasByOrderId(String oid, String token) {
        return service.selectWaitPayOrderDetilasByOrderId(oid, token);
    }

}
