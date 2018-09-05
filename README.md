## 简介

餐厅送餐系统前端部分，使用React技术栈。

后端部分请切换至[backend](https://github.com/smallyunet/food-delivery-system/tree/backend)分支

## 详情

1. 送餐者界面，登录及未配送订单展示，登录界面验证手机号码

![1](/docs/img/1.gif)

2. 送餐者界面，选择订单到自己待配送的订单列表

![2](/docs/img/2.gif)

3. 送餐者界面，用户中心，按月显示订单统计信息

![3](/docs/img/3.gif)

4. 订餐者界面，用于显示订单配送状态、确认订单

![4](/docs/img/4.gif)

5. 管理员界面，按月显示所有送餐者及订单统计信息

![5](/docs/img/5.gif)

## 路由

路径 | 组件 | 说明
-- | -- | --
/ | AppTab | 送餐者界面，包含三个选项卡
/login | Login | 登录界面，验证不通过时跳转到该界面
/client | Client | 订餐者界面
/admin | Admin | 管理员界面

## 其它说明

系统使用场合为微信公众号，所以程序中大量出现openid字段。目前还有没有对接openid部分的程序。
