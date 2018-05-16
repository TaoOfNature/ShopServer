package com.our.god.otherservice;


import com.our.god.utils.CheckSumBuilder;
import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.EntityUtils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MobileCode {
    //发送验证码的请求路径URL
    private static final String
            SERVER_URL = "https://api.netease.im/sms/sendcode.action";
    //检验验证码的请求路径URL
    private static final String
            SERVER_VERIFY_URL = "https://api.netease.im/sms/verifycode.action";
    //网易云信分配的账号，请替换你在管理后台应用下申请的Appkey
    private static final String
            APP_KEY = "0d6e6922efd0a57cc2849c4a0f763b9b";
    //网易云信分配的密钥，请替换你在管理后台应用下申请的appSecret
    private static final String APP_SECRET = "5c66cd6ad984";
    //短信模板ID
    private static final String TEMPLATEID = "3131248";
    //验证码长度，范围4～10，默认为4
    private static final String CODELEN = "6";

    public static String getCode(String mobile) {
        // 设置请求的的参数，requestBody参数
        List<NameValuePair> nvps = new ArrayList<NameValuePair>();
        nvps.add(new BasicNameValuePair("templateid", TEMPLATEID));
        nvps.add(new BasicNameValuePair("deviceId", mobile));
        nvps.add(new BasicNameValuePair("mobile", mobile));
        nvps.add(new BasicNameValuePair("codeLen", CODELEN));
        return sendData(SERVER_URL, nvps);
    }

    public static String verifyCode(String mobile, String code) {
        // 设置请求的的参数，requestBody参数
        List<NameValuePair> nvps = new ArrayList<NameValuePair>();
        nvps.add(new BasicNameValuePair("mobile", mobile));
        nvps.add(new BasicNameValuePair("code", code));
        return sendData(SERVER_VERIFY_URL, nvps);
    }

    private static String sendData(String url, List<NameValuePair> nvps) {
        CloseableHttpResponse response = null;
        try {
            CloseableHttpClient httpClient = HttpClients.createDefault();
            HttpPost httpPost = new HttpPost(url);
            String curTime = String.valueOf((new Date()).getTime() / 1000L);
            String nonce = String.valueOf((int) (Math.random() * 10000000));
            String checkSum = CheckSumBuilder.getCheckSum(APP_SECRET, nonce, curTime);
            // 设置请求的header
            httpPost.addHeader("AppKey", APP_KEY);
            httpPost.addHeader("Nonce", nonce);
            httpPost.addHeader("CurTime", curTime);
            httpPost.addHeader("CheckSum", checkSum);
            httpPost.addHeader("Content-Type", "application/x-www-form-urlencoded;charset=utf-8");
            httpPost.setEntity(new UrlEncodedFormEntity(nvps, "utf-8"));

            // 执行请求
            response = httpClient.execute(httpPost);

//            System.out.println(response.getStatusLine());
            HttpEntity entity = response.getEntity();
            String json = EntityUtils.toString(entity, "utf-8");
            System.out.println(json);
            //消耗掉response
            EntityUtils.consume(entity);
            return json;
        } catch (Exception e) {
            return null;
        } finally {
            try {
                response.close();
            } catch (IOException e) {
                return null;
            }
        }
    }

}
