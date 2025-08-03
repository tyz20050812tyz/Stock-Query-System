package SOCK_Project.service;

public interface STOCK_Service {
    /**
     * 获取股票排行
     *
     */
    public void query_STOCK_Rank();
    /**
     * 获取股票信息
     * @param STOCK_Id
     *
     */
    public void query_STOCK_Price(String STOCK_Id);
}
