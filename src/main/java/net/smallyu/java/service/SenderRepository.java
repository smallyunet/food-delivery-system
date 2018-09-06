package net.smallyu.java.service;

import net.smallyu.java.bean.Distribution;
import net.smallyu.java.bean.Sender;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import javax.transaction.Transactional;
import java.util.List;

public interface SenderRepository extends JpaRepository<Sender, String> {

    @Modifying
    @Transactional
    @Query(value = "insert into sender_info(sender_openid, sender_phone, student_id, student_name, address) values(?1, ?2, ?3, ?4, ?5)", nativeQuery = true)
    Integer saveSender(String senderOpenid, String senderPhone, String studentId, String studentName, String address);

}
