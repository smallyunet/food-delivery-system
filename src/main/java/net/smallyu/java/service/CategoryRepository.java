package net.smallyu.java.service;

import net.smallyu.java.bean.Category;
import net.smallyu.java.bean.Commodity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, String> {
    Category findByCategoryType(Integer categoryType);
}
