/**
 * 项目名称：xiaodi
 * 文件名称：STOCK_DTO
 * 作    者：Tong Yuze
 * 日    期：2025-08-03-10:31
 * 描    述：股票类
 */
package SOCK_Project.modle;

public class STOCK_DTO {
    /**
     * 股票类属性，对应JSON中属性
     */
    private String high;//今日最高价
    private String low;//今日最低价
    private String price;//当前价格
    private String volume;//成交量
    private String preclose;//昨日收盘价

    /**
     * Getter and Setter
     */
    public String getHigh() {
        return high;
    }

    public void setHigh(String high) {
        this.high = high;
    }

    public String getLow() {
        return low;
    }

    public void setLow(String low) {
        this.low = low;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getVolume() {
        return volume;
    }

    public void setVolume(String volume) {
        this.volume = volume;
    }

    public String getPreclose() {
        return preclose;
    }

    public void setPreclose(String preclose) {
        this.preclose = preclose;
    }

    /**
     * 构造函数
     */
    public STOCK_DTO() {}
    public STOCK_DTO(String high, String low, String price, String volume, String preclose) {
        this.high = high;
        this.low = low;
        this.price = price;
        this.volume = volume;
        this.preclose = preclose;
    }
    /**
     * toString
     */
    @Override
    public String toString() {
        return "STOCK_DTO{" +
                "high='" + high + '\'' +
                ", low='" + low + '\'' +
                ", price='" + price + '\'' +
                ", volume='" + volume + '\'' +
                ", preclose='" + preclose + '\'' +
                '}';
    }

    /**
     * HashCode
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }
    /**
     * Equals
     */

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
