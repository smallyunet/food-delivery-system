package net.smallyu.java.service;

import net.smallyu.java.bean.Distribution;
import net.smallyu.java.bean.Order;
import net.smallyu.java.bean.Sender;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import javax.transaction.Transactional;
import java.util.List;

public interface DistributionRepository extends JpaRepository<Distribution, String> {
    @Modifying
    @Transactional
    @Query(value = "insert into order_distribution(order_id, sender_openid) values(?1, ?2)", nativeQuery = true)
    Integer saveOne(String orderId, String senderOpenId);
}
