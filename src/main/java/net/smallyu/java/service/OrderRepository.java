package net.smallyu.java.service;

import net.smallyu.java.bean.Commodity;
import net.smallyu.java.bean.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Map;

public interface OrderRepository extends JpaRepository<Order, String> {
    @Modifying
    @Transactional
    @Query(value = "update order_master set order_status = 1 where order_id = ?1", nativeQuery = true)
    Integer updateOne(String orderId);

    @Query(value = "select m.* from order_master m, order_distribution d where m.order_id = d.order_id and m.order_status = 2 and d.sender_openid = ?1", nativeQuery = true)
    List<Map> findByOpenid(String openid);

    @Modifying
    @Transactional
    @Query(value = "update order_master set order_status = 2 where order_id = ?1", nativeQuery = true)
    Integer updateOneOK(String orderId);

    @Query(value = "select s.*, count(*) num from order_distribution d, order_master m, sender_info s where d.order_id = m.order_id and d.sender_openid = s.sender_openid and m.order_status = 2 and extract(year from m.update_time) = ?1 and extract(month from m.update_time) = ?2 group by sender_openid", nativeQuery = true)
    List<Map> adminFindInfo(String year, String month);


    @Query(value = "select m.*, d.product_price, i.product_name, c.category_name from order_master m, order_detail d, product_info i, product_category c where m.order_id = d.order_id and d.product_id = i.product_id and i.category_type = c.category_type and m.order_status = 0 and m.pay_status = 1", nativeQuery = true)
    List<Map> findOrder();

    @Query(value = "select m.*, d.product_price, i.product_name, c.category_name, dd.sender_openid from order_master m, order_detail d, product_info i, product_category c, order_distribution dd where m.order_id = d.order_id and d.product_id = i.product_id and i.category_type = c.category_type and m.order_id = dd.order_id and m.pay_status = 1 and dd.sender_openid = ?1", nativeQuery = true)
    List<Map> findOrderBySenderOpenid(String senderOpenid);

    @Query(value = "select m.*, d.product_price, i.product_name, c.category_name, dd.sender_openid from order_master m, order_detail d, product_info i, product_category c, order_distribution dd where m.order_id = d.order_id and d.product_id = i.product_id and i.category_type = c.category_type and m.order_id = dd.order_id and m.pay_status = 1 and m.buyer_openid = ?1", nativeQuery = true)
    List<Map> findOrderByBuyerOpenid(String buyerOpenid);

    @Modifying
    @Transactional
    @Query(value = "update order_master set order_status = 2 where order_id in (select order_id from order_distribution where extract(year from update_time) < ?1 or extract(month from update_time) < ?2 or extract(day from update_time) < ?3);", nativeQuery = true)
    int checkOrder(Integer year, Integer month, int day);
}
