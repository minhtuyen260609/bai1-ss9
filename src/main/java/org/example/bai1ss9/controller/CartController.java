package org.example.bai1ss9.controller;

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
    private static final String CART_SESSION_KEY = "myCart";
    private static final List<String> SAMPLE_PRODUCTS = List.of("P001", "P002", "P003");

    @GetMapping("/")
    public String viewProducts(Model model, HttpSession session) {
        model.addAttribute("products", SAMPLE_PRODUCTS);
        model.addAttribute("cartSize", getCart(session).size());
        return "product-list";
    }

    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId, HttpSession session) {
        List<String> cart = getCart(session);
        cart.add(productId);
        session.setAttribute(CART_SESSION_KEY, cart);
        return "redirect:/checkout";
    }

    @GetMapping("/checkout")
    public String viewCheckout(HttpSession session, Model model) {
        List<String> cart = getCart(session);
        if (cart.isEmpty()) {
            model.addAttribute("message", "Gio hang cua ban dang trong.");
        } else {
            model.addAttribute("message", "Ban co " + cart.size() + " san pham trong gio hang.");
        }
        model.addAttribute("cart", cart);
        return "checkout-page";
    }

    @SuppressWarnings("unchecked")
    private List<String> getCart(HttpSession session) {
        List<String> cart = (List<String>) session.getAttribute(CART_SESSION_KEY);
        return cart != null ? cart : new ArrayList<>();
    }
}
