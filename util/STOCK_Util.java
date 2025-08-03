/**
 * 项目名称：xiaodi
 * 文件名称：STOCK_Util
 * 作    者：Tong Yuze
 * 日    期：2025-08-03-11:46
 * 描    述：HTTP请求工具类
 */
package SOCK_Project.util;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class STOCK_Util {

    /**
     * HTTPclient实例,appcode,Content-Type
     */
    private  static final HttpClient client = HttpClient.newHttpClient();// 创建HttpClient实例
    /**
     * 替换成自己的APPCODE
     */
    private  static String preappcode="ca83260b49bb49b4ab005f34b68ad798" ;// 创建appcode,替换为自己的appcode
    public   static String appcode = "APPCODE "+preappcode;// 创建appcode
    private  static final String Content_Type = "application/x-www-form-urlencoded; charset=UTF-8";// 创建Content_Type

    public  String getAppcode() {
        return appcode;
    }

    /**
     * 构造函数
     */
    public STOCK_Util() {
    }

    public STOCK_Util(String preappcode) {
        this.preappcode = preappcode;// 设置appcode
    }

    /**
     * get请求
     *
     * @param url
     * @return
     */
    public static String get(String url) {
        // TODO: 2025/8/3
        return "";
    }

    /**
     * post请求
     *
     * @param url
     * @param param
     * @return
     */

    public static String post(String url, String param) {
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url))
                // 添加认证头
                .header("Authorization", appcode)
                // 添加请求参数
                .header("Content-Type", Content_Type)
                // 设置请求体
                .POST(HttpRequest.BodyPublishers.ofString(param))
                .build();
        try{
            HttpResponse<String> response = client.send(request,HttpResponse.BodyHandlers.ofString());
            int statusCode = response.statusCode();
            if (statusCode == 200) {
                return response.body();
            }else{
                System.err.println("请求失败，错误码：" + statusCode);
                return null;
            }
        } catch (IOException e) {
            System.err.println("请求失败：" + e.getMessage());
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            System.err.println("请求失败：" + e.getMessage());
            throw new RuntimeException(e);
        }
    }


}
