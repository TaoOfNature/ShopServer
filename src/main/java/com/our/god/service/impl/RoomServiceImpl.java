package com.our.god.service.impl;

import com.our.god.dao.RoomMapper;
import com.our.god.model.Room;
import com.our.god.service.RoomService;
import com.our.god.utils.JwtUtil;
import com.our.god.utils.Utils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RoomServiceImpl implements RoomService {

    @Resource
    private RoomMapper mapper;

    @Override
    public Map<String, String> insert(String name, String school, String token) {
        Map<String, String> map = new HashMap<>();
        Room room = new Room(Utils.getUUID(), name, school);
        int n = mapper.insert(room);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "添加成功");
        } else {
            map.put("flag", "0");
            map.put("msg", "添加失败");
        }
        return map;
    }

    @Override
    public Map<String, String> delete(String id, String token) {
        Map<String, String> map = new HashMap<>();
        int n = mapper.delete(id);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "删除成功");
        } else {
            map.put("flag", "0");
            map.put("msg", "删除失败");
        }
        return map;
    }

    @Override
    public Map<String, String> update(String id, String name, String token) {
        Map<String, String> map = new HashMap<>();
        Room room = new Room();
        room.setRoomId(id);
        room.setRname(name);
        int n = mapper.update(room);
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "修改成功");
        } else {
            map.put("flag", "0");
            map.put("msg", "修改失败");
        }
        return map;
    }

    @Override
    public Map<String, Object> selectBySchool(String school, String token) {
        Map<String, Object> map = new HashMap<>();
        List<Room> list = mapper.selectBySchool(school);
        map.put("flag", "1");
        map.put("msg", "添加成功");
        map.put("data", list);
        return map;
    }
}
