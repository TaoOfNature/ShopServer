package com.our.god;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class PdfToHtml {

    private static InputStream inputStream;

    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        PdfToImage();
        long end = System.currentTimeMillis();
        System.out.println("count=" + (end - start));
    }


    public static void PdfToImage() {
        try {
            URL url = new URL("http://123.56.19.43/asdfg.pdf");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            if (connection.getResponseCode() == 200) {
                inputStream = connection.getInputStream();
            }
        } catch (Exception e) {

        }
        StringBuffer buffer = new StringBuffer();
        FileOutputStream fos;
        PDDocument document;
        int size;
        BufferedImage image;
        FileOutputStream out;
        Long randStr = 0l;
        String path = "F:\\";
//PDF转换成HTML保存的文件夹
        try {
            //遍历处理pdf附件
            randStr = System.currentTimeMillis();
            buffer.append("<!doctype html>\r\n");
            buffer.append("<head>\r\n");
            buffer.append("<meta charset=\"UTF-8\">\r\n");
            buffer.append("</head>\r\n");
            buffer.append("<body style=\"background-color:gray;\">\r\n");
            buffer.append("<style>\r\n");
            buffer.append("img {background-color:#fff; text-align:center; width:100%; max-width:100%;margin-top:6px;}\r\n");
            buffer.append("</style>\r\n");
            document = PDDocument.load(inputStream);
            size = document.getNumberOfPages();
            PDFRenderer reader = new PDFRenderer(document);
            for (int i = 0; i < size; i++) {
                image = reader.renderImage(i, 2.0f);
                //生成图片,保存位置
                out = new FileOutputStream(path + "/" + "image" + "_" + i + ".jpg");
                ImageIO.write(image, "png", out); //使用png的清晰度
                //将图片路径追加到网页文件里
                buffer.append("<img src=\"" + path + "/" + "image" + "_" + i + ".jpg\"/>\r\n");
                image = null;
                out.flush();
                out.close();
            }
            reader = null;
            document.close();
            buffer.append("</body>\r\n");
            buffer.append("</html>");

            //生成网页文件
            fos = new FileOutputStream(path + randStr + ".html");
            System.out.println(path + randStr + ".html");
            fos.write(buffer.toString().getBytes());
            fos.flush();
            fos.close();
            buffer.setLength(0);
        } catch (Exception e) {
            System.out.println("===>Reader parse pdf to jpg error : " + e.getMessage());

        }
    }
}
