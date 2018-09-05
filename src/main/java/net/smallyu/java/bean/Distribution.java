package net.smallyu.java.bean;

import javax.persistence.*;
import java.sql.Timestamp;

@Table(name = "order_distribution")
@Entity
public class Distribution {

    @Id
    @GeneratedValue
    @Column(name="order_id")
    private String orderId;

    @Column(name="sender_openid")
    private String senderOpenid;

    @Column
    private Timestamp create_time;

    @Column
    private Timestamp update_time;

    public Distribution() {
    }

    public Distribution(String senderOpenid, Timestamp create_time, Timestamp update_time) {
        this.senderOpenid = senderOpenid;
        this.create_time = create_time;
        this.update_time = update_time;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getSenderOpenid() {
        return senderOpenid;
    }

    public void setSenderOpenid(String senderOpenid) {
        this.senderOpenid = senderOpenid;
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
