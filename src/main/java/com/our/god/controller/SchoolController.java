package com.our.god.controller;

import com.our.god.service.SchoolService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SchoolController {

    @Resource
    private SchoolService schoolService;

    @RequestMapping(value = "/addschool", method = RequestMethod.POST)
    public Map<String, String> addSchool(String name, String sid, String token) {
        return schoolService.insert(name, sid, token);
    }

    @RequestMapping(value = "/deleteschool", method = RequestMethod.POST)
    public Map<String, String> deleteSchool(String id, String token) {
        return schoolService.delete(id, token);
    }

    @RequestMapping(value = "/updateschool", method = RequestMethod.POST)
    public Map<String, String> updateSchool(String id, String name, String token) {
        return schoolService.update(id, name, token);
    }

    @RequestMapping(value = "/selectschool", method = RequestMethod.POST)
    public Map<String, Object> selectSchool(String token) {
        return schoolService.select(token);
    }

    @RequestMapping(value = "/schools")
    public Map<String, Object> selectSchoolList(String token) {
        return schoolService.selectList(token);
    }
}
