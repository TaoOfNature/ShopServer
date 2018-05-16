package com.our.god.config;


import com.alibaba.fastjson.JSONObject;
import com.our.god.dao.UserMapper;
import com.our.god.utils.JwtUtil;
import com.our.god.utils.StringUtil;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@Component
public class JWTInterceptor implements HandlerInterceptor {

    @Resource
    private UserMapper userMapper;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getParameter("token");
        if (StringUtil.isEmpty(token)) {
            return false;
        } else {
            boolean isPass = JwtUtil.isPass(token);
            if (isPass) {
                String old = userMapper.selectToken(JwtUtil.getId(token));
                if (StringUtil.isEmpty(old)) {
                    error(response);
                    return false;
                } else {
                    if (old.equals(token)) {
                        return true;
                    } else {
                        error(response);
                        return false;
                    }
                }
            } else {
                error(response);
                return false;
            }
        }
    }

    private void error(HttpServletResponse response) throws IOException {
        response.setHeader("Content-type", "text/html;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        JSONObject object = new JSONObject();
        object.put("flag", "-1");
        object.put("msg", "token无效");
        PrintWriter writer = response.getWriter();
        writer.write(object.toJSONString());
        writer.close();
    }
}
