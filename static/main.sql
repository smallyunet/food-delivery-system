CREATE TABLE `order_master` (
	`order_id` varchar(32) not null,
    `buyer_name` varchar(32) not null comment '买家名字',
    `buyer_phone` varchar(32) not null comment '买家电话',

    `buyer_department` varchar(128) not null comment '公寓地址',
    `buyer_room` varchar(128) not null comment '房间号码',

    `buyer_openid` varchar(64) not null comment '买家微信openid',
    `order_amount` decimal(8,2) not null comment '订单总金额',
    `order_status` tinyint(3) not null default '0' comment '订单状态, 默认为新下单',
    `pay_status` tinyint(3) not null default '0' comment '支付状态, 默认未支付',
    `create_time` timestamp not null default current_timestamp comment '创建时间',
    `update_time` timestamp not null default current_timestamp on update current_timestamp comment '修改时间',

    primary key (`order_id`),
    key `idx_buyer_openid` (`buyer_openid`)
) COLLATE='utf8_general_ci';

### order_status
## 0 新下单//待配送
## 1 正在配送
## 2 已配送

INSERT INTO order_master(order_id, buyer_name, buyer_phone, buyer_department, buyer_room, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("1", "张三", "15835483015", 23, 521, "abcdefg", 13, 0, 0, 20180203120306, 20180203120306);
INSERT INTO order_master(order_id, buyer_name, buyer_phone, buyer_department, buyer_room, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("2", "李四", "15835483015", 23, 522, "a", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(order_id, buyer_name, buyer_phone, buyer_department, buyer_room, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("3", "王五", "15835483015", 23, 523, "ab", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(order_id, buyer_name, buyer_phone, buyer_department, buyer_room, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("4", "张三", "15835483015", 24, 521, "abc", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(order_id, buyer_name, buyer_phone, buyer_department, buyer_room, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("5", "张三", "15835483015", 24, 522, "abcdfg", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(order_id, buyer_name, buyer_phone, buyer_department, buyer_room, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("6", "张三", "15835483015", 24, 52., "abcdeg", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(order_id, buyer_name, buyer_phone, buyer_department, buyer_room, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("7", "张三", "15835483015", 25, 523, "abdefg", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(order_id, buyer_name, buyer_phone, buyer_department, buyer_room, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("8", "张三", "15835483015", 25, 521, "abcdfg", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(order_id, buyer_name, buyer_phone, buyer_department, buyer_room, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("9", "张三", "15835483015", 25, 525, "abcdeg", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(order_id, buyer_name, buyer_phone, buyer_department, buyer_room, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("10", "张三", "15835483015", 26, 520, "abdfg", 13, 0, 1, 20180203120306, 20180203120306);
INSERT INTO order_master(order_id, buyer_name, buyer_phone, buyer_department, buyer_room, buyer_openid, order_amount, order_status, pay_status, create_time, update_time) VALUES ("11", "张三", "15835483015", 26, 521, "abcefg", 13, 0, 1, 20180203120306, 20180203120306);



CREATE TABLE `order_distribution` (
	`order_id` varchar(32) not null,
    `sender_openid` varchar(64) not null comment '送家微信openid',
    `create_time` timestamp not null default current_timestamp comment '创建时间',
    `update_time` timestamp not null default current_timestamp on update current_timestamp comment '修改时间',
    primary key (`order_id`)
) COLLATE='utf8_general_ci';

CREATE TABLE `sender_info` (
    `sender_openid` varchar(64) not null comment '送家微信openid',
    `sender_phone` varchar(32) not null comment '送家电话',
    `create_time` timestamp not null default current_timestamp comment '创建时间',
    `update_time` timestamp not null default current_timestamp on update current_timestamp comment '修改时间',
    primary key (`sender_openid`)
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

