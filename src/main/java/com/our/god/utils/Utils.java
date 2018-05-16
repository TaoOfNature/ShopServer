package com.our.god.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.UUID;

public class Utils {

    public static String getUUID() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    public static String getTime() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(System.currentTimeMillis()));
    }

    public static synchronized String getOrderNumber() {
        String str = new SimpleDateFormat("yyMMddHHmmssSSS").format(new Date(System.currentTimeMillis()));
        int random = (int) (getNum() * 100000);
        return "u94b1" + random + str;
    }

    private static double getNum() {
        double n = 0;
        while (n <= 0) {
            n = Math.random();
        }
        return n;
    }

    public static String addTime(String time, String dayss) {
        int days = Integer.parseInt(StringUtil.isEmpty(dayss) ? "0" : dayss);
        Calendar calendar = Calendar.getInstance();
        try {
            calendar.setTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss SSS").parse(time + " 000"));
        } catch (ParseException e) {
            e.printStackTrace();
        }
        long n = calendar.getTimeInMillis() + days * 24 * 60 * 60 * 1000L;
        Date date = new Date(n);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return dateFormat.format(date);
    }

    public static boolean isExpired(String time, long timeCount) {
        long endTime = getTime(time) + timeCount;
        long currentTime = System.currentTimeMillis();
        return endTime <= currentTime;
    }

    public static boolean isExpired(String time) {
        return isExpired(time, 15 * 60 * 1000L);
    }


//    public static boolean isExpired(String endTime) {
//
//        long endTimes = getTime(endTime);
//        return currentTime < times;
//
//    }

    private static long getTime(String time) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(time).getTime();
        } catch (ParseException e) {
            return 0;
        }
    }
}
