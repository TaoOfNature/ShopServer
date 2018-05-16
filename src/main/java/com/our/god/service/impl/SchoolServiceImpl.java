package com.our.god.service.impl;

import com.our.god.dao.SchoolMapper;
import com.our.god.model.School;
import com.our.god.model.SchoolAndRoom;
import com.our.god.service.SchoolService;
import com.our.god.utils.JwtUtil;
import com.our.god.utils.Utils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SchoolServiceImpl implements SchoolService {

    @Resource
    private SchoolMapper mapper;

    @Override
    public Map<String, String> insert(String name, String sid, String token) {
        Map<String, String> map = new HashMap<>();
        School school = new School();
        school.setSchoolId(Utils.getUUID());
        school.setSname(name);
        school.setSid(sid);
        int n = mapper.insert(school);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "添加学校成功");
        } else {
            map.put("flag", "1");
            map.put("msg", "添加学校失败");
        }
        return map;
    }

    @Override
    public Map<String, String> delete(String id, String token) {
        Map<String, String> map = new HashMap<>();
        int n = mapper.delete(id);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "删除学校成功");
        } else {
            map.put("flag", "1");
            map.put("msg", "删除学校失败");
        }
        return map;
    }

    @Override
    public Map<String, String> update(String id, String name, String token) {
        Map<String, String> map = new HashMap<>();
        School school = new School();
        school.setSchoolId(id);
        school.setSname(name);
        int n = mapper.update(school);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "修改成功");
        } else {
            map.put("flag", "1");
            map.put("msg", "修改失败");
        }
        return map;
    }

    @Override
    public Map<String, Object> select(String token) {
        Map<String, Object> map = new HashMap<>();
        List<School> list = mapper.select();
        map.put("flag", "1");
        map.put("msg", "");
        map.put("data", list);
        return map;
    }

    @Override
    public Map<String, Object> selectBySopId(String sid, String token) {
        Map<String, Object> map = new HashMap<>();
        List<School> list = mapper.selectByShopId(sid);
        map.put("flag", "1");
        map.put("msg", "");
        map.put("data", list);
        return map;
    }

    @Override
    public Map<String, Object> selectList(String token) {
        Map<String, Object> map = new HashMap<>();
        List<SchoolAndRoom> list = mapper.selectList();
        map.put("flag", "1");
        map.put("msg", "");
        map.put("data", list);
        return map;
    }
}
