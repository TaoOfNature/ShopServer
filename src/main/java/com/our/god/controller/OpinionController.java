package com.our.god.controller;

import com.our.god.service.OpinionService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class OpinionController {

    @Resource
    private OpinionService opinionService;

    @RequestMapping(value = "/addopinion", method = RequestMethod.POST)
    public Map<String, String> addOpinion(String opinion, String phone, String name, String token) {
        return opinionService.insert(opinion, phone, name, token);
    }

    @RequestMapping(value = "/selectopinion", method = RequestMethod.POST)
    public Map<String, Object> selectOpinion(String token) {
        return opinionService.select(token);
    }
}
