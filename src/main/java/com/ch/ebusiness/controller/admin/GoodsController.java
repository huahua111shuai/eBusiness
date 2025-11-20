package com.ch.ebusiness.controller.admin;

import com.ch.ebusiness.entity.Goods;
import com.ch.ebusiness.entity.Type;
import com.ch.ebusiness.service.GoodsService;
import com.ch.ebusiness.service.TypeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/admin/goods")
public class GoodsController extends com.ch.ebusiness.controller.admin.AdminBaseController {

    @Resource
    private GoodsService goodsService;
    @Resource
    private TypeService typeService;

    // 商品列表页
    @GetMapping("/selectAll")
    public String selectAll(Model model) {
        List<Goods> goodsList = goodsService.selectAll();
        model.addAttribute("goodsList", goodsList);
        return "admin/selectGoods";
    }

    // 跳转至添加商品页
    @GetMapping("/toAdd")
    public String toAdd(Model model) {
        List<Type> typeList = typeService.selectAll();
        model.addAttribute("typeList", typeList);
        model.addAttribute("goods", new Goods());
        return "admin/addGoods";
    }

    // 添加商品（含图片上传）
    @PostMapping("/insert")
    public String insert(Goods goods, @RequestParam("file") MultipartFile file) throws IOException {
        // 图片上传处理
        if (!file.isEmpty()) {
            String basePath = System.getProperty("user.dir") + "/src/main/resources/static/upload/";
            File baseDir = new File(basePath);
            if (!baseDir.exists()) {
                baseDir.mkdirs();
            }
            // 生成唯一文件名
            String fileName = UUID.randomUUID() + file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
            file.transferTo(new File(basePath + fileName));
            // 设置图片路径（前台访问路径）
            goods.setImg("/eBusiness/upload/" + fileName);
        }
        // 默认上架状态
        goods.setStatus(1);
        goodsService.insert(goods);
        return "redirect:/admin/goods/selectAll";
    }

    // 跳转至修改商品页
    @GetMapping("/toUpdate/{id}")
    public String toUpdate(@PathVariable Integer id, Model model) {
        Goods goods = goodsService.selectById(id);
        List<Type> typeList = typeService.selectAll();
        model.addAttribute("goods", goods);
        model.addAttribute("typeList", typeList);
        return "admin/updateGoods";
    }

    // 修改商品
    @PostMapping("/update")
    public String update(Goods goods, @RequestParam("file") MultipartFile file) throws IOException {
        // 图片更新处理（同添加商品）
        if (!file.isEmpty()) {
            String basePath = System.getProperty("user.dir") + "/src/main/resources/static/upload/";
            File baseDir = new File(basePath);
            if (!baseDir.exists()) {
                baseDir.mkdirs();
            }
            String fileName = UUID.randomUUID() + file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
            file.transferTo(new File(basePath + fileName));
            goods.setImg("/eBusiness/upload/" + fileName);
        }
        goodsService.update(goods);
        return "redirect:/admin/goods/selectAll";
    }

    // 删除商品
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        goodsService.deleteById(id);
        return "redirect:/admin/goods/selectAll";
    }

    // 商品上下架切换
    @GetMapping("/changeStatus/{id}/{status}")
    public String changeStatus(@PathVariable Integer id, @PathVariable Integer status) {
        Goods goods = goodsService.selectById(id);
        goods.setStatus(status);
        goodsService.update(goods);
        return "redirect:/admin/goods/selectAll";
    }
}