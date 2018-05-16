package com.our.god.service;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface GoodsService {
    Map<String, String> insertGoods(String name, float price, String description, String tid, MultipartFile icon, String token);

    Map<String, String> deleteGoods(String gid, String token);

    Map<String, String> updateGoods(String gid, String name, float price, String description, String tid, MultipartFile icon, String token);

    Map<String, Object> selectByTypeId(String tid, String token);

    Map<String, Object> selectBygId(String gid, String token);

    Map<String, Object> selectList();
}
