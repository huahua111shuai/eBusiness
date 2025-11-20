package com.ch.ebusiness.controller.before;

import com.ch.ebusiness.entity.Goods;
import com.ch.ebusiness.entity.Type;
import com.ch.ebusiness.service.GoodsService;
import com.ch.ebusiness.service.TypeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.annotation.Resource;
import java.util.List;

@Controller
public class IndexController {

    @Resource
    private GoodsService goodsService;
    @Resource
    private TypeService typeService;

    @GetMapping("/")
    public String index(Model model) {
        return getIndexData(model);
    }

    @GetMapping("/index")
    public String indexPage(Model model) {
        return getIndexData(model);
    }

    private String getIndexData(Model model) {
        List<Goods> goodsList = goodsService.selectOnSale();
        List<Type> typeList = typeService.selectAll();
        model.addAttribute("goodsList", goodsList);
        model.addAttribute("typeList", typeList);
        return "index";
    }

    // 新增：处理分类商品查询
    @GetMapping("/type/{typeId}")
    public String getGoodsByType(@PathVariable Integer typeId, Model model) {
        // 查询该分类下的商品
        List<Goods> goodsList = goodsService.selectByTypeId(typeId);
        // 查询所有分类（用于导航菜单）
        List<Type> typeList = typeService.selectAll();
        // 传递数据到页面
        model.addAttribute("goodsList", goodsList);
        model.addAttribute("typeList", typeList);
        model.addAttribute("currentTypeId", typeId); // 用于高亮当前选中的分类
        return "type"; // 对应type.html模板
    }

    @GetMapping("/goods/detail/{id}")
    public String goodsDetail(@PathVariable Integer id, Model model) {
        Goods goods = goodsService.selectById(id);
        List<Type> typeList = typeService.selectAll(); // 添加分类数据供导航使用
        model.addAttribute("goods", goods);
        model.addAttribute("typeList", typeList);
        return "goodsDetail";
    }

    @GetMapping("/search")
    public String search(@RequestParam String keyword, Model model) {
        List<Goods> goodsList = goodsService.search(keyword);
        List<Type> typeList = typeService.selectAll(); // 添加分类数据供导航使用
        model.addAttribute("goodsList", goodsList);
        model.addAttribute("typeList", typeList);
        model.addAttribute("keyword", keyword);
        return "searchResult";
    }

}