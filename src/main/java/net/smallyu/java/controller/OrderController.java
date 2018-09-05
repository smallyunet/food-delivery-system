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
    private CommodityRepository commodityRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private DistributionRepository distributionRepository;

    @Autowired
    private SenderRepository senderRepository;

    /**
     * 查询所有未配送的订单
     * @return
     */
    @RequestMapping("/findAllOrder")
    public Map findAll() {
        List<Order> orders = new ArrayList<>();
        orders = orderRepository.findAll();
        Map returnContent = new HashMap();
        int code = -1;
        String msg = "失败";
        if(!orders.isEmpty()) {
            code = 0;
            msg = "成功";
        }
        returnContent.put("code", code);
        returnContent.put("msg", msg);
        returnContent.put("data", orders);
        return returnContent;
    }

    /**
     * 通过订单id查询商品栏目和价格
     * @param orderId
     * @return
     */
    @RequestMapping("/findInfoByOrderId")
    public Map findCommodityByOrder_id(@RequestParam(value="orderId") String orderId) {
        Commodity commodity = commodityRepository.findByOrderId(orderId);
        Product product = productRepository.findByProductId(commodity.getProduct_id());
        Category category = categoryRepository.findByCategoryType(product.getCategory_type());

        Map data = new HashMap();
        data.put("category_name", category.getCategory_name());
        data.put("product_name", commodity.getProduct_name());
        data.put("product_price", commodity.getProduct_price());

        Map returnContent = new HashMap();
        int code = -1;
        String msg = "失败";
        if(!data.isEmpty()) {
            code = 0;
            msg = "成功";
        }
        returnContent.put("code", code);
        returnContent.put("msg", msg);
        returnContent.put("data", data);
        return returnContent;
    }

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
     * 登记送餐者信息
     * @param openid
     * @param phone
     * @return
     */
    @RequestMapping("/saveSender")
    public Map saveSender(@RequestParam(value="openid") String openid, @RequestParam(value="phone") String phone) {

        int result = senderRepository.saveOne(openid, phone);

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
     * 通过sender_openid获取手机号
     * @param openid
     * @return
     */
    @RequestMapping("/getPhoneByOpenid")
    public Map getPhoneByOpenid(@RequestParam(value="openid") String openid) {

        String result = senderRepository.findPhoneBySenderOpenid(openid);

        Map returnContent = new HashMap();
        int code = -1;
        String msg = "失败";
        if(result != null) {
            code = 0;
            msg = "成功";
        }
        returnContent.put("code", code);
        returnContent.put("msg", msg);
        returnContent.put("phone", result);
        return returnContent;
    }

    /**
     * 通过订单id获取配送该订单的sender_id
     * @param orderid
     * @return
     */
    @RequestMapping("/getOpenidByOrderid")
    public Map saveSender(@RequestParam(value="orderid") String orderid) {

        String result = distributionRepository.getOpenidByOrderid(orderid);

        Map returnContent = new HashMap();
        int code = -1;
        String msg = "失败";
        if(result != null) {
            code = 0;
            msg = "成功";
        }
        returnContent.put("code", code);
        returnContent.put("msg", msg);
        returnContent.put("sender_openid", result);
        return returnContent;
    }

    /**
     * 获取配送者送过哪些订单，返回distribution
     * @param openid
     * @return
     */
    @RequestMapping("/findOrderByOpenid")
    public Map findOrderByOpenid(@RequestParam(value="openid") String openid) {
        List<Distribution> distributions = new ArrayList<>();
        distributions = distributionRepository.findByOpenid(openid);
        Map returnContent = new HashMap();
        int code = -1;
        String msg = "失败";
        if(!distributions.isEmpty()) {
            code = 0;
            msg = "成功";
        }
        returnContent.put("code", code);
        returnContent.put("msg", msg);
        returnContent.put("data", distributions);
        return returnContent;
    }

    /**
     * 通过订单id获取订单
     * @param orderid
     * @return
     */
    @RequestMapping("/findOrderByOrderId")
    public Map findOrderByOrderId(@RequestParam(value="orderid") String orderid) {
        List<Order> orders = new ArrayList<>();
        orders = orderRepository.findOrderById(orderid);
        Map returnContent = new HashMap();
        int code = -1;
        String msg = "失败";
        if(!orders.isEmpty()) {
            code = 0;
            msg = "成功";
        }
        returnContent.put("code", code);
        returnContent.put("msg", msg);
        returnContent.put("data", orders);
        return returnContent;
    }

    /**
     * 通过配送者id查询出送过哪些订单信息，返回order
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
     * 获取订餐者所有订单信息
     * @param openid
     * @return
     */
    @RequestMapping("/findOrderByBuyerOpenid")
    public Map findOrderByBuyerOpenid(@RequestParam(value="openid") String openid) {
        List<Order> result = orderRepository.findByBuyer(openid);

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
}
