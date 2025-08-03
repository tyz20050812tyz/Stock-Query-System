/**
 * 项目名称：xiaodi
 * 文件名称：STOCK_API_Util
 * 作    者：Tong Yuze
 * 日    期：2025-08-03-11:41
 * 描    述：
 */
package SOCK_Project.util;

public class STOCK_API_Util {
    private static  String STOCK_API_HOST = "https://jmqqgphqcx.market.alicloudapi.com";
    private static  String STOCK_Ranking_API = STOCK_API_HOST+"/finance/us-shares-ranking";
    private static  String STOCK_Price_API = STOCK_API_HOST+"/finance/us-shares-price";

    public static String getStockApiHost() {
        return STOCK_API_HOST;
    }

    public static String getSTOCK_Ranking_API() {
        return STOCK_Ranking_API;
    }

    public static void setSTOCK_Ranking_API(String STOCK_Ranking_API) {
        STOCK_API_Util.STOCK_Ranking_API = STOCK_Ranking_API;
    }

    public static String getSTOCK_Price_API() {
        return STOCK_Price_API;
    }

    public static void setSTOCK_Price_API(String STOCK_Price_API) {
        STOCK_API_Util.STOCK_Price_API = STOCK_Price_API;
    }

    public static void setStockApiHost(String stockApiHost) {
        STOCK_API_HOST = stockApiHost;
    }
}
