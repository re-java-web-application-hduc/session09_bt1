package com.example.ss09_01.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CartController {
//    // api 1: khách hàng bấm nút thêm giỏ hàng
//    @PostMapping("/add-to-cart")
//    public String addToCart(
//            @RequestParam("productId") String productId,
//            HttpServletRequest request
//    ){
//        // lấy giỏ hàng từ request, nếu chưa có thì tạo mới
//        List<String> cart = (List<String>) request.getAttribute("myCart");
//        if(cart == null){
//            cart = new ArrayList<>();
//        }
//        cart.add(productId);
//        // lưu vào reqquest (sai)
//        request.setAttribute("myCart",cart);
//        // redirect sẽ mất request
//        return "redirect:/checkout";
//    }
//
//
//    // api 2 trang checkout
//    @GetMapping("/checkout")
//    public String viewCheckout(HttpServletRequest request, Model model){
//        List<String> cart = (List<String>) request.getAttribute("myCart");
//        if(cart == null || cart.isEmpty()){
//            model.addAttribute("message","Giỏ hàng đang trống");
//        }else{
//            model.addAttribute("message","Bạn có"+cart.size()+" sản phẩm");
//        }
//        return "checkout-page";
//    }


    // sửa lỗi dùng HttpSeesion
    // Api 1: thêm giỏ hàng
    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId, HttpSession session){
        // lấy cart thừ session
        List<String> cart = (List<String>) session.getAttribute("myCart");
        if(cart == null){
            cart = new ArrayList<>();
        }
        cart.add(productId);
        // lưu vào session
        session.setAttribute("myCart",cart);
        return "redirect:/checkout";
    }
    // Api 2: checkout
    @GetMapping("/checkout")
    public String viewCheckout(HttpSession session, Model model){
        List<String> cart = (List<String>) session.getAttribute("myCart");
        if(cart == null || cart.isEmpty()){
            model.addAttribute("message","Giỏ hàng của bạn đang trống");
        }else{
            model.addAttribute("message","Bạn có "+cart.size()+" sản phẩm");
        }
        return "checkout-page";
    }

}
