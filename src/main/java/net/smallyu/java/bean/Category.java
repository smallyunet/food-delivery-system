package net.smallyu.java.bean;

import javax.persistence.*;
import java.sql.Timestamp;

@Table(name = "product_category")
@Entity
public class Category {
    @Id
    @GeneratedValue
    private String category_id;

    @Column
    private String category_name;

    @Column(name = "category_type")
    private Integer categoryType;

    @Column
    private Timestamp create_time;

    @Column
    private Timestamp update_time;

    public Category() {
    }

    public Category(String category_name, Integer categoryType, Timestamp create_time, Timestamp update_time) {
        this.category_name = category_name;
        this.categoryType = categoryType;
        this.create_time = create_time;
        this.update_time = update_time;
    }

    public String getCategory_id() {
        return category_id;
    }

    public void setCategory_id(String category_id) {
        this.category_id = category_id;
    }

    public String getCategory_name() {
        return category_name;
    }

    public void setCategory_name(String category_name) {
        this.category_name = category_name;
    }

    public Integer getCategoryType() {
        return categoryType;
    }

    public void setCategoryType(Integer categoryType) {
        this.categoryType = categoryType;
    }

    public Timestamp getCreate_time() {
        return create_time;
    }

    public void setCreate_time(Timestamp create_time) {
        this.create_time = create_time;
    }

    public Timestamp getUpdate_time() {
        return update_time;
    }

    public void setUpdate_time(Timestamp update_time) {
        this.update_time = update_time;
    }
}
