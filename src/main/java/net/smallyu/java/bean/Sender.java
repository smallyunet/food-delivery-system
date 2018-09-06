package net.smallyu.java.bean;

import javax.persistence.*;
import java.sql.Timestamp;

@Table(name = "sender_info")
@Entity
public class Sender {

    @Id
    @GeneratedValue
    private int user_id;

    @Column
    private String sender_openid;

    @Column
    private String sender_phone;

    @Column
    private int student_id;

    @Column
    private String student_name;

    @Column
    private String address;

    @Column
    private Timestamp create_time;

    @Column
    private Timestamp update_time;

    public Sender() {
    }

    public Sender(String sender_openid, String sender_phone, int student_id, String student_name, String address, Timestamp create_time, Timestamp update_time) {
        this.sender_openid = sender_openid;
        this.sender_phone = sender_phone;
        this.student_id = student_id;
        this.student_name = student_name;
        this.address = address;
        this.create_time = create_time;
        this.update_time = update_time;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public String getSender_openid() {
        return sender_openid;
    }

    public void setSender_openid(String sender_openid) {
        this.sender_openid = sender_openid;
    }

    public String getSender_phone() {
        return sender_phone;
    }

    public void setSender_phone(String sender_phone) {
        this.sender_phone = sender_phone;
    }

    public int getStudent_id() {
        return student_id;
    }

    public void setStudent_id(int student_id) {
        this.student_id = student_id;
    }

    public String getStudent_name() {
        return student_name;
    }

    public void setStudent_name(String student_name) {
        this.student_name = student_name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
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
