package net.smallyu.java.controller;

import net.smallyu.java.bean.*;
import net.smallyu.java.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private DistributionRepository distributionRepository;

    @Autowired
    private SenderRepository senderRepository;


    /**
     * 通过订单id和送餐者id写数据表
     * 从未配送订单中选择订单到自己要配送的订单列表
     * @param orderId
     * @param senderOpenId
     * @return
     */
    @RequestMapping("/saveDistribution")
    public Map saveDistribution(@RequestParam(value="orderId") String orderId, @RequestParam(value="senderOpenId") String senderOpenId) {

        int result = distributionRepository.saveOne(orderId, senderOpenId);
        int result2 = orderRepository.updateOne(orderId);

        Map returnContent = new HashMap();
        int code = -1;
        String msg = "失败";
        if(result == 1 && result2 == 1) {
            code = 0;
            msg = "成功";
        }
        returnContent.put("code", code);
        returnContent.put("msg", msg);
        return returnContent;
    }

    /**
     * 用户页面使用，通过配送者id查询出送过哪些订单信息，用于统计
     * @param openid
     * @return
     */
    @RequestMapping("/findByOpenid")
    public Map findCountByOpenid(@RequestParam(value="openid") String openid) {
        List<Map> result = orderRepository.findByOpenid(openid);

        Map returnContent = new HashMap();
        int code = -1;
        String msg = "失败";
        if(!result.isEmpty()) {
            code = 0;
            msg = "成功";
        }
        returnContent.put("code", code);
        returnContent.put("msg", msg);
        returnContent.put("data", result);
        return returnContent;
    }

    /**
     * 将一条订单状态改为已完成
     * @param orderId
     * @return
     */
    @RequestMapping("/updateOneOK")
    public Map updateOneOK(@RequestParam(value="orderId") String orderId) {

        int result = orderRepository.updateOneOK(orderId);

        Map returnContent = new HashMap();
        int code = -1;
        String msg = "失败";
        if(result == 1) {
            code = 0;
            msg = "成功";
        }
        returnContent.put("code", code);
        returnContent.put("msg", msg);
        return returnContent;
    }

    /**
     * 查询出所有配送者即其订单的总数信息
     * @param year
     * @param month
     * @return
     */
    @RequestMapping("/adminFindInfo")
    public Map adminFindInfo(@RequestParam(value="year") String year, @RequestParam(value="month") String month) {
        List<Map> result = orderRepository.adminFindInfo(year, month);

        Map returnContent = new HashMap();
        int code = -1;
        String msg = "失败";
        if(!result.isEmpty()) {
            code = 0;
            msg = "成功";
        }
        returnContent.put("code", code);
        returnContent.put("msg", msg);
        returnContent.put("data", result);
        return returnContent;
    }


    @RequestMapping("/saveSender")
    public Map saveSender(@RequestParam(value="senderOpenid") String senderOpenid, @RequestParam(value="senderPhone") String senderPhone, @RequestParam(value="studentId") String studentId, @RequestParam(value="studentName") String studentName, @RequestParam(value="address") String address) {

        int result = senderRepository.saveSender(senderOpenid, senderPhone, studentId, studentName, address);

        Map returnContent = new HashMap();
        int code = -1;
        String msg = "失败";
        if(result == 1) {
            code = 0;
            msg = "成功";
        }
        returnContent.put("code", code);
        returnContent.put("msg", msg);
        return returnContent;
    }

    @RequestMapping("/findOrder")
    public Map findOrder() {
        this.checkOrder();

        List<Map> result = orderRepository.findOrder();
        Map returnContent = new HashMap();
        int code = -1;
        String msg = "失败";
        if(!result.isEmpty()) {
            code = 0;
            msg = "成功";
        }
        returnContent.put("code", code);
        returnContent.put("msg", msg);
        returnContent.put("data", result);
        return returnContent;
    }

    @RequestMapping("/findOrderBySenderOpenid")
    public Map findOrderBySenderOpenid(@RequestParam(value="senderOpenid") String senderOpenid) {
        List<Map> result = orderRepository.findOrderBySenderOpenid(senderOpenid);
        Map returnContent = new HashMap();
        int code = -1;
        String msg = "失败";
        if(!result.isEmpty()) {
            code = 0;
            msg = "成功";
        }
        returnContent.put("code", code);
        returnContent.put("msg", msg);
        returnContent.put("data", result);
        return returnContent;
    }

    @RequestMapping("/findOrderByBuyerOpenid")
    public Map findOrderByBuyerOpenid(@RequestParam(value="buyerOpenid") String buyerOpenid) {
        this.checkOrder();

        List<Map> result = orderRepository.findOrderByBuyerOpenid(buyerOpenid);
        Map returnContent = new HashMap();
        int code = -1;
        String msg = "失败";
        if(!result.isEmpty()) {
            code = 0;
            msg = "成功";
        }
        returnContent.put("code", code);
        returnContent.put("msg", msg);
        returnContent.put("data", result);
        return returnContent;
    }

    @RequestMapping("/openid")
    public String openid(@RequestParam(value="code") String code) {
        return code;
    }

    public void checkOrder() {
        Calendar now = Calendar.getInstance();
        int year = now.get(Calendar.YEAR);
        int month = now.get(Calendar.MONTH) + 1;
        int day = now.get(Calendar.DAY_OF_MONTH);
        orderRepository.checkOrder(year, month, day);
    }
}
