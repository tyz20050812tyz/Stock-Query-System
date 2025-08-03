# SOCK_Project 股票查询系统

一个基于Java的股票查询应用程序，可以通过API获取并显示美国股票市场的实时数据。

## 项目概述

本项目是一个简单的股票查询系统，具有以下功能：
- 查询股票排行榜（按涨跌幅排序）
- 查询特定股票的详细信息
- 用户友好的命令行交互界面

## 项目结构

```
SOCK_Project/
├── app/                 # 应用程序入口
│   └── STOCK_App.java   # 主程序类
├── modle/               # 数据模型类
│   ├── STOCK_DTO.java   # 股票详情数据传输对象
│   └── STOCK_Rank_DTO.java  # 股票排行榜数据传输对象
├── service/             # 业务逻辑层
│   ├── STOCK_Service.java       # 服务接口
│   └── STOCK_Service_implement.java  # 服务实现类
└── util/                # 工具类
    ├── STOCK_API_Util.java      # API地址管理工具类
    └── STOCK_Util.java          # HTTP请求工具类
```

## 功能详解

### 1. 股票排行榜查询
按涨跌幅排序显示股票市场排行，展示股票名称、代码、成交量、涨跌幅等信息。

### 2. 股票详情查询
根据股票代码查询特定股票的详细信息，包括：
- 当前价格
- 最高价和最低价
- 成交量
- 昨日收盘价

### 3. 用户交互
通过命令行菜单提供用户交互：
1. 查询股票排行榜
2. 查询股票价格
3. 退出系统

## 技术实现

### 核心技术
- Java 11+ (使用了HttpClient API)
- Gson库 (JSON数据解析)
- 阿里云API市场股票数据接口

### 主要类说明

#### STOCK_App
应用程序入口，提供用户交互菜单和功能调用。

#### STOCK_Service & STOCK_Service_implement
定义和实现股票查询业务逻辑。

#### STOCK_DTO & STOCK_Rank_DTO
数据传输对象，用于封装股票详情和排行榜数据。

#### STOCK_Util
HTTP工具类，负责发送HTTP请求并获取API数据。

#### STOCK_API_Util
API地址管理工具类，维护各个接口的URL地址。

## 使用方法

1. 编译项目：
   ```
   javac SOCK_Project/app/STOCK_App.java
   ```

2. 运行程序：
   ```
   java SOCK_Project.app.STOCK_App
   ```

3. 根据菜单提示进行操作：
   - 输入`1`查看股票排行榜
   - 输入`2`查询特定股票信息（需要输入股票代码）
   - 输入`3`退出程序

## API接口

项目使用阿里云API市场的美股数据接口：
- 股票排行榜接口：`https://jmqqgphqcx.market.alicloudapi.com/finance/us-shares-ranking`
- 股票详情接口：`https://jmqqgphqcx.market.alicloudapi.com/finance/us-shares-price`

601## 重要配置说明

在使用本项目前，您需要进行以下配置：

### 1. API访问授权码（AppCode）
您需要在 [STOCK_Util.java](file://D:/java/%E4%BB%A3%E7%A0%81/xiaodi/src/SOCK_Project/util/STOCK_Util.java) 文件中设置您的阿里云API访问授权码：
```java
private static String preappcode="your_actual_appcode_here"; // 替换为您的实际appcode
```

### 2. API接口地址和参数
根据您的实际需求，可能需要修改以下部分：

#### API地址
在 [STOCK_API_Util.java](file://D:/java/%E4%BB%A3%E7%A0%81/xiaodi/src/SOCK_Project/util/STOCK_API_Util.java) 中修改API地址：
```java
private static String STOCK_Ranking_API = STOCK_API_HOST+"/finance/a-shares-ranking"; // 排行榜接口
private static String STOCK_Price_API = STOCK_API_HOST+"/finance/a-shares-price";     // 股票详情接口
```

#### 请求参数
在 [STOCK_Service_implement.java](file://D:/java/%E4%BB%A3%E7%A0%81/xiaodi/src/SOCK_Project/service/STOCK_Service_implement.java) 中修改请求参数：
```java
String params="sort=changeRate&market=hs"; // 根据实际需求修改market参数
```

对于股票详情查询，参数格式为：
```java
String params="symbol="+STOCK_Id; // symbol参数会根据用户输入动态设置
```

## 依赖项

- Java 11或更高版本
- Gson库（用于JSON解析）

## 注意事项

1. 需要网络连接以获取实时股票数据
2. API接口可能有调用频率限制
3. 项目中使用了固定的APPCode，如需使用请替换为自己的授权码
4. 根据实际API文档调整请求参数和地址