package com.shop.luxe.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class AdminController {
    @GetMapping("/admin")
    public String getIndex() {
        return "admin/index";//means index.html under admin in folder
    }
    @GetMapping("/categories")
    public String getCategories() {
        return "admin/categories";
    }
    @GetMapping("/customers")
    public String getcustomers() {
        return "admin/customers";
    }
    @GetMapping("/orders")
    public String getorders() {
        return "admin/orders";
    }
    @GetMapping("/products")
    public String getprooducts() {
        return "admin/products";
    }
        @GetMapping("/settings")
    public String getsettings() {
        return "admin/settings";
    }

}
