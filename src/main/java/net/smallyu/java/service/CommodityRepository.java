package net.smallyu.java.service;

import net.smallyu.java.bean.Commodity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CommodityRepository extends JpaRepository<Commodity, String> {
    Commodity findByOrderId(String orderId);
}
