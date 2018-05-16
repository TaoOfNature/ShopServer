package com.our.god.service;

import com.our.god.model.User;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface UserService {
    User selectByPrimaryKey(String userId);

    Map<String, String> insertSelective(String phone, String pwd, String code);

    Map<String, String> isFirstRegister(String phone);

    Map<String, String> selectByPhone(String phone, String pwd);

    Map<String, String> forgetPassword(String phone);

    Map<String, String> changePassword(String phone, String pwd, String code);

    Map<String, String> selectByUserId(String token);

    Map<String, String> upLoadHead(MultipartFile file, String token);

    Map<String, String> exit(String token);
}
