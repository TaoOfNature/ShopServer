package com.our.god.controller;

import com.our.god.utils.Encryption;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class OtherServiceController {

    @RequestMapping(value = "/alipaynotify", method = RequestMethod.POST)
    public Map<String, String> alipayNotify(HttpServletRequest request) {
        Map<String, String> map = new HashMap<>();
        return map;
    }

    @RequestMapping(value = "/wechatmsg", method = RequestMethod.GET)
    public String wechatMessage(String echostr, String timestamp, String nonce, String signature) {
        String str = Encryption.getSHA1(Encryption.WECHATTOKEN, timestamp, nonce);

        return str.equals(signature) ? echostr : "";
    }
}
