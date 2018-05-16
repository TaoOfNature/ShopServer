package com.our.god.utils;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.List;

import javax.imageio.ImageIO;

import org.apache.commons.fileupload.disk.DiskFileItem;
import org.apache.commons.io.FileUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.commons.CommonsMultipartFile;

public class FileUtil {
    public static final int NUM = 50;
        private static final String PATH = "/var/www/html/";
    public static final String GOODSIMAGEPATH = "images/goods" + File.separator;
    public static final String USERICONPATH = "images/head" + File.separator;
    public static final String GOODSICONPATH = "images/gicon" + File.separator;
    private static final float rate = 0.5f;

    public static List<String> upLoadFile(MultipartFile[] files, String realPath) {
        List<String> list = new LinkedList<String>();
        for (MultipartFile myfile : files) {
            String path = upLoadFile(myfile, realPath);
            list.add(path);
        }
        return list;
    }

    public static String upLoadFile(MultipartFile myfile, String realPath) {
        try {
            String path = PATH + realPath;
            FileUtils.copyInputStreamToFile(myfile.getInputStream(), new File(path, myfile.getOriginalFilename()));
        } catch (IOException e) {
            return "";
        }
        return realPath + myfile.getOriginalFilename();
    }

    public static void delete(String url) {
        String path = PATH + url;
        File f = new File(path);
        if (f.exists()) {
            f.delete();
        }

    }

    public static List<String> reduceImg(MultipartFile[] files, String imgdist) {
        List<String> list = new LinkedList<String>();
        for (MultipartFile myfile : files) {
            String path = reduceImg(myfile, imgdist, 0, 0);
            list.add(path);
        }
        return list;
    }

    public static String reduceImg(MultipartFile myfile, String imgdist) {
        String path = reduceImg(myfile, imgdist, 0, 0);
        return path;
    }

    public static String reduceImg(MultipartFile myfile, String imgdist, int widthdist, int heightdist) {
        try {

            File srcfile = multipartToFile(myfile, imgdist);

            if (widthdist == 0 && heightdist == 0) {// 按比例压缩
                // 获取文件高度和宽度
                int[] results = getImgWidth(srcfile);
                widthdist = (int) (results[0] * rate);
                heightdist = (int) (results[1] * rate);
            }

            // 开始读取文件并进行压缩
            BufferedImage src = ImageIO.read(srcfile);
//            BufferedImage tag = new BufferedImage((int) widthdist, (int) heightdist, BufferedImage.TYPE_INT_RGB);
//
//            tag.getGraphics().drawImage(src.getScaledInstance(widthdist, heightdist, Image.SCALE_SMOOTH), 0, 0, null);
            File file = new File(imgdist);
            if (!file.exists()) {
                file.mkdirs();
            }
            imgdist = imgdist + File.separator + Utils.getUUID() + ".jpg";
            FileOutputStream out = new FileOutputStream(imgdist);
//            JPEGImageEncoder encoder = JPEGCodec.createJPEGEncoder(out);
            ImageIO.write(src, "jpg", out);
//            encoder.encode(tag);
            out.close();
            return imgdist;
        } catch (IOException ex) {
            ex.printStackTrace();
        }

        return "";
    }

    private static File multipartToFile(MultipartFile multfile, String imgdist) throws IOException {
        CommonsMultipartFile cf = (CommonsMultipartFile) multfile;
        // 这个myfile是MultipartFile的
        DiskFileItem fi = (DiskFileItem) cf.getFileItem();
        File file = fi.getStoreLocation();
        // 手动创建临时文件
        int index = imgdist.indexOf("image");
        String path = imgdist.substring(0, index) + File.separator + "temp" + File.separator;
        File file1 = new File(path);
        if (!file1.exists()) {
            file1.mkdirs();
        }
        if (file.length() < 100000000) {
            File tmpFile = new File(path + "image.TMP");
            multfile.transferTo(tmpFile);
            return tmpFile;
        }
        return file;
    }

    private static int[] getImgWidth(File file) {
        InputStream is = null;
        BufferedImage src = null;
        int result[] = {0, 0};
        try {
            is = new FileInputStream(file);
            src = ImageIO.read(is);
            result[0] = src.getWidth(null); // 得到源图宽
            result[1] = src.getHeight(null); // 得到源图高
            is.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

}
