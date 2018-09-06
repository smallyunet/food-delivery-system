### order_status
## 0 新下单//待配送
## 1 正在配送
## 2 已配送


CREATE TABLE `order_distribution` (
	`order_id` varchar(32) not null,
    `sender_openid` varchar(64) not null comment '送家微信openid',
    `create_time` timestamp not null default current_timestamp comment '创建时间',
    `update_time` timestamp not null default current_timestamp on update current_timestamp comment '修改时间',
    primary key (`order_id`)
) COLLATE='utf8_general_ci';

CREATE TABLE `sender_info` (
	`user_id` int(11) primary key auto_increment,
    `sender_openid` varchar(64) not null comment '送家微信openid',
    `sender_phone` varchar(30) not null comment '送家电话',
    `student_id` int(11),
    `student_name` varchar(30),
    `address` varchar(50),
    `create_time` timestamp not null default current_timestamp comment '创建时间',
    `update_time` timestamp not null default current_timestamp on update current_timestamp comment '修改时间'
) COLLATE='utf8_general_ci';



#### 原sql ##################################################################################

create table `product_category` (
    `category_id` int not null auto_increment,
    `category_name` varchar(64) not null comment '类目名字',
    `category_type` int not null comment '类目编号',
    `create_time` timestamp not null default current_timestamp comment '创建时间',
    `update_time` timestamp not null default current_timestamp on update current_timestamp comment '修改时间',
    primary key (`category_id`)
);
create table `product_info` (
    `product_id` varchar(32) not null,
    `product_name` varchar(64) not null comment '商品名称',
    `product_price` decimal(8,2) not null comment '单价',
    `product_stock` int not null comment '库存',
    `product_description` varchar(64) comment '描述',
    `product_icon` varchar(512) comment '小图',
    `product_status` tinyint(3) DEFAULT '0' COMMENT '商品状态,0正常1下架',
    `category_type` int not null comment '类目编号',
    `create_time` timestamp not null default current_timestamp comment '创建时间',
    `update_time` timestamp not null default current_timestamp on update current_timestamp comment '修改时间',
    primary key (`product_id`)
);
create table `order_master` (
    `order_id` varchar(32) not null,
    `buyer_name` varchar(32) not null comment '买家名字',
    `buyer_phone` varchar(32) not null comment '买家电话',
    `buyer_address` varchar(128) not null comment '买家地址',
    `buyer_openid` varchar(64) not null comment '买家微信openid',
    `order_amount` decimal(8,2) not null comment '订单总金额',
    `order_status` tinyint(3) not null default '0' comment '订单状态, 默认为新下单',
    `pay_status` tinyint(3) not null default '0' comment '支付状态, 默认未支付',
    `create_time` timestamp not null default current_timestamp comment '创建时间',
    `update_time` timestamp not null default current_timestamp on update current_timestamp comment '修改时间',
    primary key (`order_id`),
    key `idx_buyer_openid` (`buyer_openid`)
);
create table `order_detail` (
    `detail_id` varchar(32) not null,
    `order_id` varchar(32) not null,
    `product_id` varchar(32) not null,
    `product_name` varchar(64) not null comment '商品名称',
    `product_price` decimal(8,2) not null comment '当前价格,单位分',
    `product_quantity` int not null comment '数量',
    `product_icon` varchar(512) comment '小图',
    `create_time` timestamp not null default current_timestamp comment '创建时间',
    `update_time` timestamp not null default current_timestamp on update current_timestamp comment '修改时间',
    primary key (`detail_id`),
    key `idx_order_id` (`order_id`)
);
create table `seller_info` (
    `id` varchar(32) not null,
    `username` varchar(32) not null,
    `password` varchar(32) not null,
    `openid` varchar(64) not null comment '微信openid',
    `create_time` timestamp not null default current_timestamp comment '创建时间',
    `update_time` timestamp not null default current_timestamp on update current_timestamp comment '修改时间',
    primary key (`id`)
) comment '卖家信息表';



###### test data ############################################

INSERT INTO order_master(buyer_address, order_id, buyer_name, buyer_phone, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("{\"docu\": 12, \"room\": 23}", "1", "张三", "15835483015", "abcdefg", 13, 0, 0, 20180203120306, 20180203120306);
INSERT INTO order_master(buyer_address, order_id, buyer_name, buyer_phone, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("{\"docu\": 13, \"room\": 23}", "2", "李四", "15835483015", "a", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(buyer_address, order_id, buyer_name, buyer_phone, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("{\"docu\": 14, \"room\": 23}", "3", "王五", "15835483015", "ab", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(buyer_address, order_id, buyer_name, buyer_phone, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("{\"docu\": 15, \"room\": 24}", "4", "张三", "15835483015", "abc", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(buyer_address, order_id, buyer_name, buyer_phone, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("{\"docu\": 17, \"room\": 23}", "5", "张三", "15835483015", "abcdfg", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(buyer_address, order_id, buyer_name, buyer_phone, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("{\"docu\": 17, \"room\": 22}", "6", "张三", "15835483015", "abcdeg", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(buyer_address, order_id, buyer_name, buyer_phone, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("{\"docu\": 18, \"room\": 234}", "7", "张三", "15835483015", "abdefg", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(buyer_address, order_id, buyer_name, buyer_phone, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("{\"docu\": 18, \"room\": 21}", "8", "张三", "15835483015", "abcdfg", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(buyer_address, order_id, buyer_name, buyer_phone, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("{\"docu\": 20, \"room\": 21}", "9", "张三", "15835483015", "abcdeg", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(buyer_address, order_id, buyer_name, buyer_phone, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("{\"docu\": 12, \"room\": 23}", "10", "张三", "15835483015", "abdfg", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(buyer_address, order_id, buyer_name, buyer_phone, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("{\"docu\": 12, \"room\": 24}", "11", "张三", "15835483015", "abcefg", 13, 0, 1, 20180203120306, 20180203120306);

