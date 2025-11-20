package com.ch.ebusiness.controller.before;

import com.ch.ebusiness.controller.BeforeBaseController;
import com.ch.ebusiness.entity.Cart;
import com.ch.ebusiness.entity.Goods;
import com.ch.ebusiness.entity.User;
import com.ch.ebusiness.service.CartService;
import com.ch.ebusiness.service.GoodsService;
import com.ch.ebusiness.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController extends BeforeBaseController {

    @Resource
    private CartService cartService;
    @Resource
    private GoodsService goodsService;
    @Resource
    private UserService userService;

    @GetMapping("/selectByUserId")
    public String selectByUserId(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userService.selectByEmail(email);

        List<Cart> cartList = cartService.selectByUserId(user.getId());
        model.addAttribute("cartList", cartList);

        // 计算总价（修正quantity为num）
        double totalPrice = 0;
        for (Cart cart : cartList) {
            totalPrice += cart.getNum() * cart.getGoods().getDiscountPrice();
        }
        model.addAttribute("totalPrice", totalPrice);

        return "user/cart";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam Integer goodsId, @RequestParam Integer num, Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User user = userService.selectByEmail(email);

        // 验证商品是否存在
        Goods goods = goodsService.selectById(goodsId);
        if (goods == null) {
            model.addAttribute("message", "商品不存在");
            return "user/error";
        }

        // 验证库存
        if (goods.getStock() < num) {
            model.addAttribute("message", "商品库存不足");
            return "user/error";
        }

        Cart cart = new Cart();
        cart.setUserId(user.getId());
        cart.setGoodsId(goodsId);
        cart.setNum(num); // 修正setQuantity为setNum
        cartService.insert(cart);
        return "redirect:/cart/selectByUserId";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        cartService.deleteById(id);
        return "redirect:/cart/selectByUserId";
    }

    @PostMapping("/updateNum")
    public String updateNum(@RequestParam Integer id, @RequestParam Integer num) {
        cartService.updateNum(id, num);
        return "redirect:/cart/selectByUserId";
    }
}