/**
 * 项目名称：xiaodi
 * 文件名称：STOCK_Service_implement
 * 作    者：Tong Yuze
 * 日    期：2025-08-03-12:25
 * 描    述：
 */
package SOCK_Project.service;

import SOCK_Project.modle.STOCK_DTO;
import SOCK_Project.modle.STOCK_Rank_DTO;
import SOCK_Project.util.STOCK_API_Util;
import SOCK_Project.util.STOCK_Util;
import com.google.gson.*;

import java.util.Map;

public class STOCK_Service_implement implements STOCK_Service{
    private static Gson json = new Gson();
    @Override
    /**
     * 查询股票排行榜数据
     * 该方法通过API获取股票排行榜数据，并解析为STOCK_Rank_DTO对象进行输出
     */
    public void query_STOCK_Rank() {
        String params="sort=changeRate&market=hs"; // 设置请求参数：按涨跌幅排序，查询所有市场
        String RankingData = STOCK_Util.post(STOCK_API_Util.getSTOCK_Ranking_API(), params); // 发送POST请求获取排行榜数据
        // 调试信息：打印原始API响应
        System.out.println("API原始响应数据: " + RankingData);
        
        if(RankingData!=null){
            try {
                JsonObject jsonObject = json.fromJson(RankingData, JsonObject.class);
                System.out.println("解析后的JSON对象: " + jsonObject.toString());
                JsonObject data = jsonObject.getAsJsonObject("data");
                System.out.println("data对象: " + (data != null ? data.toString() : "null"));
                if (data != null) {
                    JsonArray rankingsArray = data.getAsJsonArray("list"); // 获取list属性
                    System.out.println("rankingsArray: " + (rankingsArray != null ? "size=" + rankingsArray.size() : "null"));
                    // 检查rankingsArray是否为null
                    if (rankingsArray != null && rankingsArray.size() > 0) {
                        // 遍历排行榜列表，将每条数据转换为STOCK_Rank_DTO对象并输出
                        for (int i = 0; i < rankingsArray.size(); i++) {
                            JsonObject stockObject = rankingsArray.get(i).getAsJsonObject();
                            STOCK_Rank_DTO stock_rank_dto = new STOCK_Rank_DTO();
                            stock_rank_dto.setName(stockObject.has("name") ? stockObject.get("name").getAsString() : "");
                            stock_rank_dto.setSymbol(stockObject.has("symbol") ? stockObject.get("symbol").getAsString() : "");
                            stock_rank_dto.setVolume(stockObject.has("volume") ? stockObject.get("volume").getAsString() : "");
                            stock_rank_dto.setChange(stockObject.has("change") ? stockObject.get("change").getAsString() : "");
                            stock_rank_dto.setChangerate(stockObject.has("changeRate") ? stockObject.get("changeRate").getAsString() : "");
                            System.out.println("第" + (i + 1) + "名:");
                            System.out.println(stock_rank_dto);
                        }
                    } else {
                        System.out.println("排行榜数据为空");
                    }
                } else {
                    System.out.println("未获取到有效数据");
                }
            } catch (JsonSyntaxException e) {
                System.out.println("数据解析失败: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("处理数据时发生错误: " + e.getMessage());
                e.printStackTrace();
            }
        }else{
            System.out.println("没有数据");
        }
    }

    @Override
    public void query_STOCK_Price(String STOCK_Id) {
        String params="symbol="+STOCK_Id;
        String result = STOCK_Util.post(STOCK_API_Util.getSTOCK_Price_API(),params);
        System.out.println("股票价格API原始响应数据: " + result);
        if (result != null) {
            try {
                JsonObject jsonObject = json.fromJson(result, JsonObject.class);
                System.out.println("股票价格解析后的JSON对象: " + jsonObject.toString());
                JsonObject data = jsonObject.getAsJsonObject("data");
                System.out.println("股票price data对象: " + (data != null ? data.toString() : "null"));
                if (data != null) {
                    JsonArray listArray = data.getAsJsonArray("list");
                    System.out.println("股票price listArray: " + (listArray != null ? "size=" + listArray.size() : "null"));
                    if (listArray != null && listArray.size() > 0) {
                        JsonObject stockData = listArray.get(0).getAsJsonObject();
                        System.out.println("股票price stockData: " + (stockData != null ? stockData.toString() : "null"));
                        if (stockData != null) {
                            STOCK_DTO stockDto = new STOCK_DTO();
                            stockDto.setHigh(stockData.has("high") ? stockData.get("high").getAsString() : "");
                            stockDto.setLow(stockData.has("low") ? stockData.get("low").getAsString() : "");
                            stockDto.setPrice(stockData.has("price") ? stockData.get("price").getAsString() : "");
                            stockDto.setVolume(stockData.has("volume") ? stockData.get("volume").getAsString() : "");
                            stockDto.setPreclose(stockData.has("preclose") ? stockData.get("preclose").getAsString() : "");
                            System.out.println("股票信息：");
                            System.out.println(stockDto);
                        } else {
                            System.out.println("未找到股票代码为 " + STOCK_Id + " 的信息");
                        }
                    } else {
                        System.out.println("未找到股票代码为 " + STOCK_Id + " 的信息");
                    }
                } else {
                    System.out.println("未获取到有效数据");
                }
            } catch (JsonSyntaxException e) {
                System.out.println("数据解析失败: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("处理数据时发生错误: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("请求失败，没有获取到数据");
        }
    }
}