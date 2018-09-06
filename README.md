## 简介

餐厅送餐系统后端部分，使用Spring Boot技术栈。

前端部分请切换至[frontend](https://github.com/smallyunet/food-delivery-system/tree/frontend)分支

## 详情

目前还是比较简单的几个程序文件，接口命名混乱，查改操作未分离，没有安全校验。

> http://localhost:8023/order/

接口 | 方法 | 使用 | 说明
-- | -- | -- | --
saveSender | 待定 | 登录界面 | 保存送餐者信息
findOrder | 待定 | 送餐者界面 | 查询所有未配送订单
findOrderBySenderOpenid | 待定 | 送餐者界面 | 通过配送者id查询订单
saveDistribution | 待定 | 送餐者界面 | 通过订单id和送餐者id写数据表
findByOpenid | 待定 | 送餐者界面 |通过配送者id查询订单，用于统计数量
findOrderByBuyerOpenid | 待定 | 订餐者界面 | 通过订餐者id查询订单
updateOneOK | 待定 | 订餐者界面 | 将一条订单状态改为已完成
adminFindInfo | 待定 | 管理员界面 | 查询出所有配送者即其订单的总数信息


数据库文件：[main.sql](/static/main.sql)
