package com.our.god.controller;

import com.our.god.service.PartnerService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class PartnerController {
    @Resource
    private PartnerService partnerService;

    @RequestMapping(value = "/delpartner", method = RequestMethod.POST)
    Map<String, String> deleteByPrimaryKey(String partnerId, String token) {
        return partnerService.deleteByPrimaryKey(partnerId, token);
    }

    @RequestMapping(value = "/addpartner", method = RequestMethod.POST)
    Map<String, String> insert(String pname,
                               String pphone,
                               String sid,
                               String onduty, String token) {
        return partnerService.insert(pname, pphone, sid, onduty, token);
    }

    @RequestMapping(value = "/partner", method = RequestMethod.POST)
    Map<String, Object> selectByShopId(String sid, String token) {
        return partnerService.selectByShopId(sid, token);
    }

    @RequestMapping(value = "/updatePartner", method = RequestMethod.POST)
    Map<String, String> updateByPrimaryKey(String partnerId,
                                           String pname,
                                           String pphone,
                                           String onduty, String token) {
        return partnerService.updateByPrimaryKey(partnerId, pname, pphone, onduty, token);
    }
}
