/**
 * 项目名称：xiaodi
 * 文件名称：Main
 * 作    者：Tong Yuze
 * 日    期：2025-08-03-10:25
 */
package SOCK_Project.app;

import SOCK_Project.service.STOCK_Service;
import SOCK_Project.service.STOCK_Service_implement;

import java.util.Scanner;

public class STOCK_App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while( true){
            System.out.println("1.查询股票排行榜");
            System.out.println("2.查询股票价格");
            System.out.println("3.退出");
            //获取用户输入
            int choice = scanner.nextInt();
            switch (choice) {
                case 1->{
                    STOCK_Service stockService = new STOCK_Service_implement();
                    stockService.query_STOCK_Rank();
                }
                case 2->{
                    //查询股票价格
                    System.out.println("请输入股票ID：");
                    String stockId = scanner.next();
                    STOCK_Service_implement stockService1 = new STOCK_Service_implement();
                    stockService1.query_STOCK_Price(stockId);
                    break;
                }
                case 3->{
                    //退出系统
                    System.out.println("退出系统");
                    return;
                }
                default->{
                    System.out.println("输入错误，请重新输入！");
                }

            }
        }
    }
}
