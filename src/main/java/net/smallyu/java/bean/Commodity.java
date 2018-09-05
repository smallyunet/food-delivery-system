package net.smallyu.java.bean;

import javax.persistence.*;
import java.sql.Timestamp;

@Table(name = "order_detail")
@Entity
public class Commodity {
    @Id
    @GeneratedValue
    private String detail_id;

    @Column(name="order_id")
    private String orderId;

    @Column
    private String product_id;

    @Column
    private String product_name;

    @Column
    private Integer product_price;

    @Column
    private Integer product_quantity;

    @Column
    private String product_icon;

    @Column
    private Timestamp create_time;

    @Column
    private Timestamp update_time;

    public Commodity() {
    }

    public Commodity(String orderId, String product_id, String product_name, Integer product_price, Integer product_quantity, String product_icon, Timestamp create_time, Timestamp update_time) {
        this.orderId = orderId;
        this.product_id = product_id;
        this.product_name = product_name;
        this.product_price = product_price;
        this.product_quantity = product_quantity;
        this.product_icon = product_icon;
        this.create_time = create_time;
        this.update_time = update_time;
    }

    public String getDetail_id() {
        return detail_id;
    }

    public void setDetail_id(String detail_id) {
        this.detail_id = detail_id;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getProduct_id() {
        return product_id;
    }

    public void setProduct_id(String product_id) {
        this.product_id = product_id;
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

    public Integer getProduct_quantity() {
        return product_quantity;
    }

    public void setProduct_quantity(Integer product_quantity) {
        this.product_quantity = product_quantity;
    }

    public String getProduct_icon() {
        return product_icon;
    }

    public void setProduct_icon(String product_icon) {
        this.product_icon = product_icon;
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
