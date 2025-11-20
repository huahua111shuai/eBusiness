package com.ch.ebusiness.controller.admin;

import com.ch.ebusiness.entity.Type;
import com.ch.ebusiness.service.TypeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.annotation.Resource;
import java.util.List;

@Controller
@RequestMapping("/admin/type")
public class TypeController extends com.ch.ebusiness.controller.admin.AdminBaseController {

    @Resource
    private TypeService typeService;

    @GetMapping("/selectAll")
    public String selectAll(Model model) {
        List<Type> typeList = typeService.selectAll();
        model.addAttribute("typeList", typeList);
        return "admin/selectType";
    }

    @GetMapping("/toAdd")
    public String toAdd(Model model) {
        model.addAttribute("type", new Type());
        return "admin/addType";
    }

    @PostMapping("/insert")
    public String insert(Type type) {
        typeService.insert(type);
        return "redirect:/admin/type/selectAll";
    }

    @GetMapping("/toUpdate/{id}")
    public String toUpdate(@PathVariable Integer id, Model model) {
        Type type = typeService.selectById(id);
        model.addAttribute("type", type);
        return "admin/updateType";
    }

    @PostMapping("/update")
    public String update(Type type) {
        typeService.update(type);
        return "redirect:/admin/type/selectAll";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        typeService.deleteById(id);
        return "redirect:/admin/type/selectAll";
    }
}