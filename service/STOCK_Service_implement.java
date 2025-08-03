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
        String params="sort=changeRate&market=all"; // 设置请求参数：按涨跌幅排序，查询所有市场
        String RankingData = STOCK_Util.post("https://jmqqgphqcx.market.alicloudapi.com/finance/us-shares-ranking", params); // 发送POST请求获取排行榜数据
        if(RankingData!=null){
            Map JsonMap = json.fromJson(RankingData, Map.class); // 将返回的JSON数据转换为Map对象
            Object data = JsonMap.get("data"); // 获取数据中的data部分
            JsonElement jsonTree = json.toJsonTree(data); // 将data转换为JsonElement
            JsonObject ranking = jsonTree.getAsJsonObject(); // 将JsonElement转换为JsonObject,
            JsonArray rankingsArray=ranking.getAsJsonArray("list"); // 获取list属性
            // 遍历排行榜列表，将每条数据转换为STOCK_Rank_DTO对象并输出
            for (int i = 0; i < rankingsArray.size(); i++) {
                JsonObject jsonObject = rankingsArray.get(i).getAsJsonObject();
                STOCK_Rank_DTO stock_rank_dto = json.fromJson(jsonObject, STOCK_Rank_DTO.class);
                System.out.println("第"+(i+1)+"名:");
                System.out.println(stock_rank_dto);
        }

        }else{
            System.out.println("没有数据");
        }


    }

    @Override
    public void query_STOCK_Price(String STOCK_Id) {
        String params="symbol="+STOCK_Id;
        String result = STOCK_Util.post(STOCK_API_Util.getSTOCK_Price_API(),params);
        Map JsonMap = json.fromJson(result, Map.class); // 将返回的JSON数据转换为Map对象
        Object data=JsonMap.get("data");// 获取data字段
        JsonObject jsonObject_price = json.toJsonTree(data).getAsJsonObject();// 将data字段转换为JsonObject对象
        JsonObject data_price = jsonObject_price.getAsJsonObject(STOCK_Id);// 获取data字段中的STOCK_Id字段


        STOCK_DTO stockDto=json.fromJson(data_price, STOCK_DTO.class);// 将data字段中的STOCK_Id字段转换为STOCK_DTO对象
        System.out.println("股票信息：");
        System.out.println(stockDto);
    }
}
