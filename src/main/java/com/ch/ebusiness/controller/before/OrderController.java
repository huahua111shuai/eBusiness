package com.ch.ebusiness.controller.before;

import com.ch.ebusiness.controller.BeforeBaseController;
import com.ch.ebusiness.entity.Cart;
import com.ch.ebusiness.entity.Order;
import com.ch.ebusiness.entity.OrderItem;
import com.ch.ebusiness.entity.User;
import com.ch.ebusiness.service.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping("/order")
public class OrderController {

    @Resource
    private CartService cartService;
    @Resource
    private GoodsService goodsService;
    @Resource
    private OrderService orderService;
    @Resource
    private OrderItemService orderItemService;
    @Resource
    private UserService userService;

    // 提交订单（处理购物车结算）
    @PostMapping("/submit")
    public String submit(Model model) {
        try {
            // 1. 获取当前登录用户
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();
            User user = userService.selectByEmail(email);
            if (user == null) {
                model.addAttribute("message", "用户未登录");
                return "user/error";
            }

            // 2. 查询用户购物车商品
            List<Cart> cartList = cartService.selectByUserId(user.getId());
            if (cartList.isEmpty()) {
                model.addAttribute("message", "购物车为空，无法结算");
                return "user/error";
            }

            // 3. 验证库存并计算总金额
            double totalPrice = 0;
            List<OrderItem> orderItemList = new ArrayList<>();
            for (Cart cart : cartList) {
                // 检查并扣减库存（假设goodsService有该方法）
                boolean stockEnough = goodsService.reduceStock(cart.getGoodsId(), cart.getNum());
                if (!stockEnough) {
                    model.addAttribute("message", cart.getGoods().getName() + "库存不足");
                    return "user/error";
                }

                // 构建订单项
                OrderItem orderItem = new OrderItem();
                orderItem.setGoodsId(cart.getGoodsId());
                orderItem.setNum(cart.getNum());
                orderItem.setPrice(cart.getGoods().getDiscountPrice()); // 按折扣价结算
                orderItemList.add(orderItem);

                // 累加总金额
                totalPrice += cart.getNum() * cart.getGoods().getDiscountPrice();
            }

            // 4. 创建订单主表记录
            Order order = new Order();
            order.setUserId(user.getId());
            order.setTotalPrice(totalPrice);
            order.setStatus("未支付"); // 与数据库表comment一致
            order.setCreateTime(new Date());
            orderService.insert(order); // 插入订单，会自动生成id

            // 5. 批量插入订单项（关联订单id）
            for (OrderItem item : orderItemList) {
                item.setOrderId(order.getId()); // 关联刚创建的订单
            }
            orderItemService.batchInsert(orderItemList);

            // 6. 清空购物车（结算后删除已购商品）
            cartService.deleteByUserId(user.getId());

            // 7. 跳转至订单成功页，携带订单信息
            model.addAttribute("orderId", order.getId()); // 用订单id标识订单
            model.addAttribute("totalPrice", totalPrice);
            model.addAttribute("createTime", order.getCreateTime());
            return "user/orderSuccess";

        } catch (Exception e) {
            // 捕获异常，避免页面无反应
            model.addAttribute("message", "结算失败：" + e.getMessage());
            return "user/error";
        }
    }

    // 我的订单列表
    @RequestMapping("/myOrders")
    public String myOrders(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userService.selectByEmail(email);
        List<Order> orderList = orderService.selectByUserId(user.getId());
        model.addAttribute("orderList", orderList);
        return "user/myOrders";
    }
}