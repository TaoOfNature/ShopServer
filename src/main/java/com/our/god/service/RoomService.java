package com.our.god.service;

import java.util.Map;

public interface RoomService {
    Map<String, String> insert(String name, String school, String token);

    Map<String, String> delete(String id, String token);

    Map<String, String> update(String id, String name, String token);

    Map<String, Object> selectBySchool(String school, String token);
}
