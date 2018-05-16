package com.our.god.controller;

import com.our.god.service.UserService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;

@RestController
public class UserController {

    @Resource
    private UserService userService;

    @RequestMapping(value = "/readpdf", method = RequestMethod.GET)
    public void readpdf1(HttpServletResponse response) throws IOException {
        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType("application/pdf;charset=UTF-8");
        File file = new File("F:\\demo.pdf");
        FileInputStream inputStream = new FileInputStream(file);
        byte[] data = new byte[inputStream.available()];
        inputStream.read(data);
        response.getOutputStream().write(data);
        inputStream.close();
    }

    @RequestMapping(value = "/code", method = RequestMethod.POST)
    public Map<String, String> getCode(String phone) {
        return userService.isFirstRegister(phone);
    }

    @RequestMapping(value = "/codepwd", method = RequestMethod.POST)
    public Map<String, String> getpwdCode(String phone) {
        return userService.forgetPassword(phone);
    }

    @RequestMapping(value = "/register", method = RequestMethod.POST)
    public Map<String, String> register(String phone, String pwd, String code) {
        return userService.insertSelective(phone, pwd, code);
    }


    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public Map<String, String> login(String phone, String pwd) {
        return userService.selectByPhone(phone, pwd);
    }

    @RequestMapping(value = "/forgetpwd", method = RequestMethod.POST)
    public Map<String, String> changePassword(String phone, String pwd, String code) {
        return userService.changePassword(phone, pwd, code);
    }

    @RequestMapping(value = "/api/userinfo", method = RequestMethod.POST)
    public Map<String, String> userInfo(String token) {
        return userService.selectByUserId(token);
    }

    @RequestMapping(value = "/api/uploadhead", method = RequestMethod.POST)
    public Map<String, String> upLoadHead(@RequestParam("file") MultipartFile file, String token) {
        return userService.upLoadHead(file, token);
    }

    @RequestMapping(value = "/api/exit", method = RequestMethod.POST)
    public Map<String, String> exit(String token) {
        return userService.exit(token);
    }
}
