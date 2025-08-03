/**
 * 项目名称：xiaodi
 * 文件名称：STOCK_Rank_DTO
 * 作    者：Tong Yuze
 * 日    期：2025-08-03-10:40
 * 描    述：股票排行榜单类
 */
package SOCK_Project.modle;

public class STOCK_Rank_DTO {
    /**
     * 股票排行榜单属性，
     */
    private String name;//股票名称
    private String symbol;//股票代码
    private String volume;//股票成交量
    private String change;//股票涨跌幅
    private String changerate;//股票涨跌额
    /**
     * 获取属性
     */
    public String getChange() {
        return change;
    }

    public void setChange(String change) {
        this.change = change;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getVolume() {
        return volume;
    }

    public void setVolume(String volume) {
        this.volume = volume;
    }

    public String getChangerate() {
        return changerate;
    }

    public void setChangerate(String changerate) {
        this.changerate = changerate;
    }
    /**
     * 构造函数
     */
    public STOCK_Rank_DTO(String name, String symbol, String volume, String change, String changerate) {
        this.name = name;
        this.symbol = symbol;
        this.volume = volume;
        this.change = change;
        this.changerate = changerate;
    }
    public STOCK_Rank_DTO() {
    }
    /**
     * 重写toString方法,重写Equals方法,重写HashCode方法
     */
    @Override
    public String toString() {
        return "STOCK_Rank_DTO{" +
                "name='" + name + '\'' +
                ", symbol='" + symbol + '\'' +
                ", volume='" + volume + '\'' +
                ", change='" + change + '\'' +
                ", changerate='" + changerate + '\'' +
                '}';
    }
    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }
    @Override
    public int hashCode() {
        return super.hashCode();
    }

}
