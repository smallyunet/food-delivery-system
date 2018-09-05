package net.smallyu.java.bean;


import javax.persistence.*;
import java.sql.Timestamp;

@Table(name = "order_master")
@Entity
public class Order {
    @Id
    @GeneratedValue
    private String order_id;

    @Column
    private String buyer_name;

    @Column
    private String buyer_phone;

    @Column
    private String buyer_department;

    @Column
    private String buyer_room;

    @Column
    private String buyer_openid;

    @Column
    private Integer order_amount;

    @Column
    private Integer order_status;

    @Column
    private Integer pay_status;

    @Column
    private Timestamp create_time;

    @Column
    private Timestamp update_time;

    public Order() {
    }

    public Order(String buyer_name, String buyer_phone, String buyer_department, String buyer_room, String buyer_openid, Integer order_amount, Integer order_status, Integer pay_status, Timestamp create_time, Timestamp update_time) {
        this.buyer_name = buyer_name;
        this.buyer_phone = buyer_phone;
        this.buyer_department = buyer_department;
        this.buyer_room = buyer_room;
        this.buyer_openid = buyer_openid;
        this.order_amount = order_amount;
        this.order_status = order_status;
        this.pay_status = pay_status;
        this.create_time = create_time;
        this.update_time = update_time;
    }

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }

    public String getBuyer_name() {
        return buyer_name;
    }

    public void setBuyer_name(String buyer_name) {
        this.buyer_name = buyer_name;
    }

    public String getBuyer_phone() {
        return buyer_phone;
    }

    public void setBuyer_phone(String buyer_phone) {
        this.buyer_phone = buyer_phone;
    }

    public String getBuyer_department() {
        return buyer_department;
    }

    public void setBuyer_department(String buyer_department) {
        this.buyer_department = buyer_department;
    }

    public String getBuyer_room() {
        return buyer_room;
    }

    public void setBuyer_room(String buyer_room) {
        this.buyer_room = buyer_room;
    }

    public String getBuyer_openid() {
        return buyer_openid;
    }

    public void setBuyer_openid(String buyer_openid) {
        this.buyer_openid = buyer_openid;
    }

    public Integer getOrder_amount() {
        return order_amount;
    }

    public void setOrder_amount(Integer order_amount) {
        this.order_amount = order_amount;
    }

    public Integer getOrder_status() {
        return order_status;
    }

    public void setOrder_status(Integer order_status) {
        this.order_status = order_status;
    }

    public Integer getPay_status() {
        return pay_status;
    }

    public void setPay_status(Integer pay_status) {
        this.pay_status = pay_status;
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
