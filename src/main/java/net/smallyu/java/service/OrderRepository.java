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

    @Query(value = "select * from order_master where order_id = ?1", nativeQuery = true)
    List<Order> findOrderById(String orderId);

    @Query(value = "select m.* from order_master m, order_distribution d where m.order_id = d.order_id and m.order_status = 2 and d.sender_openid = ?1", nativeQuery = true)
    List<Map> findByOpenid(String openid);

    @Query(value = "select * from order_master where buyer_openid = ?1", nativeQuery = true)
    List<Order> findByBuyer(String openid);

    @Modifying
    @Transactional
    @Query(value = "update order_master set order_status = 2 where order_id = ?1", nativeQuery = true)
    Integer updateOneOK(String orderId);

    @Query(value = "select s.*, count(*) num from order_distribution d, order_master m, sender_info s where d.order_id = m.order_id and d.sender_openid = s.sender_openid and m.order_status = 2 and extract(year from m.update_time) = ?1 and extract(month from m.update_time) = ?2 group by sender_openid;", nativeQuery = true)
    List<Map> adminFindInfo(String year, String month);
}
