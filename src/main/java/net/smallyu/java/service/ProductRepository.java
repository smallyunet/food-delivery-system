package net.smallyu.java.service;

import net.smallyu.java.bean.Commodity;
import net.smallyu.java.bean.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {

    Product findByProductId(String productId);
}
