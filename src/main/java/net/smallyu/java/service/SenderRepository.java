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
    @Query(value = "insert into sender_info(sender_openid, sender_phone) values(?1, ?2)", nativeQuery = true)
    Integer saveOne(String senderOpenid, String senderPhone);

    @Query(value = "select sender_phone from sender_info where sender_openid = ?1", nativeQuery = true)
    String findPhoneBySenderOpenid(String senderOpenid);

}
