package net.smallyu.java.bean;

import javax.persistence.*;
import java.sql.Timestamp;

@Table(name = "product_info")
@Entity
public class Product {
    @Id
    @GeneratedValue
    @Column(name = "product_id")
    private String productId;

    @Column
    private String product_name;

    @Column
    private Integer product_price;

    @Column
    private Integer product_stock;

    @Column
    private String product_description;

    @Column
    private String product_icon;

    @Column
    private Integer product_status;

    @Column
    private Integer category_type;

    @Column
    private Timestamp create_time;

    @Column
    private Timestamp update_time;

    public Product() {
    }

    public Product(String product_name, Integer product_price, Integer product_stock, String product_description, String product_icon, Integer product_status, Integer category_type, Timestamp create_time, Timestamp update_time) {
        this.product_name = product_name;
        this.product_price = product_price;
        this.product_stock = product_stock;
        this.product_description = product_description;
        this.product_icon = product_icon;
        this.product_status = product_status;
        this.category_type = category_type;
        this.create_time = create_time;
        this.update_time = update_time;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public Integer getProduct_price() {
        return product_price;
    }

    public void setProduct_price(Integer product_price) {
        this.product_price = product_price;
    }

    public Integer getProduct_stock() {
        return product_stock;
    }

    public void setProduct_stock(Integer product_stock) {
        this.product_stock = product_stock;
    }

    public String getProduct_description() {
        return product_description;
    }

    public void setProduct_description(String product_description) {
        this.product_description = product_description;
    }

    public String getProduct_icon() {
        return product_icon;
    }

    public void setProduct_icon(String product_icon) {
        this.product_icon = product_icon;
    }

    public Integer getProduct_status() {
        return product_status;
    }

    public void setProduct_status(Integer product_status) {
        this.product_status = product_status;
    }

    public Integer getCategory_type() {
        return category_type;
    }

    public void setCategory_type(Integer category_type) {
        this.category_type = category_type;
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
