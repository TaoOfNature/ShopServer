package com.our.god.service;

import java.util.Map;

public interface SchoolService {

    Map<String, String> insert(String name, String sid, String token);

    Map<String, String> delete(String id, String token);

    Map<String, String> update(String id, String name, String token);

    Map<String, Object> select(String token);

    Map<String, Object> selectBySopId(String id, String token);

    Map<String, Object> selectList(String token);
}
