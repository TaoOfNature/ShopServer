package com.our.god.controller;

import com.our.god.service.RoomService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class RoomController {

    @Resource
    private RoomService roomService;

    @RequestMapping(value = "/addroom", method = RequestMethod.POST)
    public Map<String, String> addSchool(String name, String school, String token) {
        return roomService.insert(name, school, token);
    }

    @RequestMapping(value = "/deleteroom", method = RequestMethod.POST)
    public Map<String, String> deleteSchool(String id, String token) {
        return roomService.delete(id, token);
    }

    @RequestMapping(value = "/updateroom", method = RequestMethod.POST)
    public Map<String, String> updateSchool(String id, String name, String token) {
        return roomService.update(id, name, token);
    }

    @RequestMapping(value = "/selectroom", method = RequestMethod.POST)
    public Map<String, Object> selectSchool(String school, String token) {
        return roomService.selectBySchool(school, token);
    }
}
