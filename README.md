## 简介

餐厅送餐系统后端部分，使用Spring Boot技术栈。

前端部分请切换至[frontend](https://github.com/smallyunet/food-delivery-system/tree/frontend)分支

## 详情

目前还是比较简单的几个程序文件，接口命名混乱，查改操作未分离，没有安全校验。

> http://localhost:8023/order/

接口 | 方法 | 说明
-- | -- | --
findAllOrder | 待定 | 查询所有未配送的订单
findInfoByOrderId | 待定 | 通过订单id查询商品栏目和价格
saveDistribution | 待定 | 通过订单id和送餐者id写数据表
saveSender | 待定 | 登记送餐者信息
getPhoneByOpenid | 待定 | 通过sender_openid获取手机号
getOpenidByOrderid | 待定 | 通过订单id获取配送该订单的sender_id
findOrderByOpenid | 待定 | 获取配送者送过哪些订单，返回distribution
findOrderByOrderId | 待定 | 通过订单id获取订单
findByOpenid | 待定 | 通过配送者id查询出送过哪些订单信息，返回order
findOrderByBuyerOpenid | 待定 | 获取订餐者所有订单信息
updateOneOK | 待定 | 将一条订单状态改为已完成
adminFindInfo | 待定 | 查询出所有配送者即其订单的总数信息

数据库文件：[main.sql](/static/main.sql)
