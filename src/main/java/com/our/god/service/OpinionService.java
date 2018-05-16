package com.our.god.service;

import com.our.god.model.Opinion;

import java.util.List;
import java.util.Map;

public interface OpinionService {
    Map<String, String> insert(String opinion, String ophone, String oname, String token);

    Map<String, Object> select(String token);
}
