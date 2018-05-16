package com.our.god.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.our.god.dao.UserMapper;
import com.our.god.model.User;
import com.our.god.otherservice.MobileCode;
import com.our.god.service.UserService;
import com.our.god.utils.*;
import com.sun.javafx.collections.MappingChange;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserMapper mapper;

    public User selectByPrimaryKey(String userId) {
        return mapper.selectByPrimaryKey(userId);
    }

    @Override
    public Map<String, String> insertSelective(String phone, String pwd, String code) {
        Map<String, String> map = new HashMap<>();
        String json = MobileCode.verifyCode(phone, code);
        JSONObject object = JSON.parseObject(json);
        if (object.getString("code").equals("200")) {
            User user = new User();
            user.setUserId(Utils.getUUID());
            user.setPhone(phone);
            user.setPwd(Encryption.SHA1(pwd));
            user.setToken(JwtUtil.createJWT(user.getUserId()));
            int n = mapper.insertSelective(user);
            if (n > 0) {
                map.put("flag", "1");
                map.put("msg", "注册成功");
                map.put("token", user.getToken());
            } else {
                map.put("flag", "0");
                map.put("msg", "注册失败");
            }
        } else {
            map.put("flag", "0");
            map.put("msg", "验证码错误");
        }
        return map;
    }

    @Override
    public Map<String, String> isFirstRegister(String phone) {
        Map<String, String> map = new HashMap<>();
        int n = mapper.isFirstRegister(phone);
        if (n == 0) {
            String json = MobileCode.getCode(phone);
            //{"code":200,"msg":"1","obj":"646585"}
            map = mobile(map, json);
        } else {
            map.put("flag", "0");
            map.put("msg", "此手机号已被注册,请换个手机号试试");
        }
        return map;
    }

    @Override
    public Map<String, String> selectByPhone(String phone, String pwd) {
        Map<String, String> map = new HashMap<>();
        User user = mapper.selectByPhone(phone);
        if (user != null) {
            String passw = Encryption.SHA1(pwd);
            if (passw.equals(user.getPwd())) {
                String token = JwtUtil.createJWT(user.getUserId());
                Map<String, String> map12 = new HashMap<>(2);
                map12.put("token", token);
                map12.put("userId", user.getUserId());
                int n = mapper.updateToken(map12);
                if (n > 0) {
                    map.put("flag", "1");
                    map.put("msg", "登录成功");
                    map.put("token", token);
                } else {
                    map.put("flag", "0");
                    map.put("msg", "登录失败");
                }

            } else {
                map.put("flag", "0");
                map.put("msg", "密码错误");
            }
        } else {
            map.put("flag", "0");
            map.put("msg", "此手机号还没注册，请注册后使用");
        }
        return map;
    }

    @Override
    public Map<String, String> forgetPassword(String phone) {
        Map<String, String> map = new HashMap<>();
        User user = mapper.selectByPhone(phone);
        if (user != null) {
            String json = MobileCode.getCode(phone);
            //{"code":200,"msg":"1","obj":"646585"}
            map = mobile(map, json);
        } else {
            map.put("flag", "0");
            map.put("msg", "此手机号不存在");
        }
        return map;
    }

    @Override
    public Map<String, String> changePassword(String phone, String pwd, String code) {
        Map<String, String> map = new HashMap<>();
        String json = MobileCode.verifyCode(phone, code);
        JSONObject object = JSON.parseObject(json);
        if (object.getString("code").equals("200")) {
            map.put("pwd", Encryption.SHA1(pwd));
            map.put("phone", phone);
            int n = mapper.changePassword(map);
            map.put("flag", n > 0 ? "1" : "0");
            map.put("msg", n > 0 ? "密码修改成功" : "密码修改失败");
        } else {
            map.put("flag", "0");
            map.put("msg", "验证码错误");
        }
        return map;
    }

    @Override
    public Map<String, String> selectByUserId(String token) {
        Map<String, String> map = new HashMap<>();
        map = mapper.selectByUserId(JwtUtil.getId(token));
        map.put("flag", "1");
        map.put("msg", "删除成功");
        return map;
    }

    @Override
    public Map<String, String> upLoadHead(MultipartFile file, String token) {
        Map<String, String> map = new HashMap<>();
        String path = FileUtil.upLoadFile(file, FileUtil.USERICONPATH);
        if (StringUtil.isEmpty(path)) {
            map.put("flag", "0");
            map.put("msg", "上传失败");
        } else {
            User user = new User();
            user.setUserId(JwtUtil.getId(token));
            user.setHead(path);
            int n = mapper.updateByPrimaryKeySelective(user);
            map.put("flag", n > 0 ? "1" : "0");
            map.put("msg", n > 0 ? "上传成功" : "上传失败");
        }
        return map;
    }

    @Override
    public Map<String, String> exit(String token) {
        Map<String, String> map = new HashMap<>();
        map.put("userId", JwtUtil.getId(token));
        map.put("token", "");
        int n = mapper.updateToken(map);
        map.clear();
        if (n > 0) {
            map.put("flag", "1");
            map.put("msg", "退出成功");
        } else {
            map.put("flag", "0");
            map.put("msg", "退出失败");
        }
        return map;
    }

    private Map<String, String> mobile(Map<String, String> map, String json) {
        JSONObject object = JSON.parseObject(json);
        if (object.getString("code").equals("200")) {
            map.put("flag", "1");
            map.put("msg", "验证码发送成功");
        } else {
            map.put("flag", "0");
            map.put("msg", "验证码发送失败，请稍后重试");
        }
        return map;
    }
}
