package net.smallyu.java.bean;

import javax.persistence.*;
import java.sql.Timestamp;

@Table(name = "sender_info")
@Entity
public class Sender {

    @Id
    @GeneratedValue
    @Column(name="sender_openid")
    private String senderOpenid;

    @Column(name="sender_phone")
    private String senderPhone;

    @Column
    private Timestamp create_time;

    @Column
    private Timestamp update_time;

    public Sender() {
    }

    public Sender(String senderPhone, Timestamp create_time, Timestamp update_time) {
        this.senderPhone = senderPhone;
        this.create_time = create_time;
        this.update_time = update_time;
    }

    public String getSenderOpenid() {
        return senderOpenid;
    }

    public void setSenderOpenid(String senderOpenid) {
        this.senderOpenid = senderOpenid;
    }

    public String getSenderPhone() {
        return senderPhone;
    }

    public void setSenderPhone(String senderPhone) {
        this.senderPhone = senderPhone;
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
