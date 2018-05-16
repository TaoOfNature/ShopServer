package com.our.god.utils;

import com.alibaba.fastjson.JSONObject;
import com.our.god.dao.UserMapper;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.apache.commons.codec.binary.Base64;

import javax.annotation.Resource;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Date;

public class JwtUtil {
    /**
     * jwt
     */
    private static final String JWT_SECRET = "Amanibeyond";
    private static final String JWT_ISS = "u770bu4e2au9e21u5427uff0cu50bbu903c";
    private static final String JWT_AUD = "u8fd8u770buff0cu50bbu903c";
    public static final String JWT_ID = "amani";
    public static final long JWT_TTL = 3 * 24 * 60 * 60 * 1000;  //millisecond  3day
    public static final int JWT_REFRESH_INTERVAL = 55 * 60 * 1000;  //millisecond
    public static final int JWT_REFRESH_TTL = 12 * 60 * 60 * 1000;  //millisecond

    /**
     * 由字符串生成加密key
     *
     * @return
     */

    public static SecretKey generalKey(String key) {
        byte[] encodedKey = Base64.decodeBase64(key);
        SecretKey secretKey = new SecretKeySpec(encodedKey, 0, encodedKey.length, "AES");
        return secretKey;
    }

    /**
     * 创建jwt
     * <p>
     * <p>
     * iss: token的发行者
     * sub: token的题目
     * aud: token的客户
     * exp: 经常使用的，以数字时间定义失效期，也就是当前时间以后的某个时间本token失效。
     * nbf: 定义在此时间之前，JWT不会接受处理。
     * iat: JWT发布时间，能用于决定JWT年龄
     * jti: JWT唯一标识. 能用于防止 JWT重复使用，一次只用一个token
     *
     * @param subject
     * @return
     * @throws Exception
     */

    public static String createJWT(String subject) {
        return createJWT(subject, JWT_TTL);
    }

    public static String createJWT(String subject, long ttlMillis) {

        SignatureAlgorithm signatureAlgorithm = SignatureAlgorithm.HS256;
        long nowMillis = System.currentTimeMillis();
        Date now = new Date(nowMillis);
        SecretKey secretKey = generalKey(JWT_SECRET);
        JwtBuilder builder = Jwts.builder()
                .setId(JWT_ID)
                .setAudience(JWT_AUD)
                .setIssuer(JWT_ISS)
//                .setNotBefore(now)
                .setIssuedAt(now)
                .setSubject(subject)
                .signWith(signatureAlgorithm, secretKey);
        if (ttlMillis >= 0) {
            long expMillis = nowMillis + ttlMillis;
            Date exp = new Date(expMillis);
            builder.setExpiration(exp);
        }
        return builder.compact();
    }

    /**
     * 解密jwt
     *
     * @param token
     * @return
     * @throws Exception
     */
    public static Claims parseJWT(String token) {
        SecretKey secretKey = generalKey(JWT_SECRET);
        Claims claims = Jwts.parser()
                .setSigningKey(secretKey)
                .parseClaimsJws(token).getBody();
        return claims;
    }

    public static String[] isExpired(String token) {
        Claims claims = parseJWT(token);
        String jti = claims.getId();
        String iss = claims.getIssuer();
        String aud = claims.getAudience();
        long time = claims.getExpiration().getTime();
        if (jti.equals(JWT_ID) && iss.equals(JWT_ISS) && aud.equals(JWT_AUD)) {
            long t = System.currentTimeMillis();
            if (t - time > JWT_TTL) {
                return new String[]{"-1", "登录失效,请重新登录"};
            } else {
                String uid = claims.getSubject();
                return new String[]{"1", uid};
            }
        } else {
            return new String[]{"-1", "登录失效,请重新登录"};
        }
    }

    public static boolean isPass(String token) {
        Claims claims = parseJWT(token);
        String jti = claims.getId();
        String iss = claims.getIssuer();
        String aud = claims.getAudience();
        long time = claims.getExpiration().getTime();
        if (jti.equals(JWT_ID) && iss.equals(JWT_ISS) && aud.equals(JWT_AUD)) {
            long t = System.currentTimeMillis();
            if (t - time > JWT_TTL) {
                return false;
            } else {
                return true;
            }
        } else {
            return false;
        }
    }

    public static String getId(String jwt) {
        Claims claims = parseJWT(jwt);
        return claims.getSubject();
    }

    /**
     * 生成subject信息
     *
     * @param
     * @return
     */
    public static String generalSubject(String id) {
        JSONObject jo = new JSONObject();
        jo.put("userId", id);
//        jo.put("mobile", user.getPhone());
        return jo.toJSONString();
    }

}
