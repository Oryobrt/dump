package com.sari.controller;

import com.sari.model.Product;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class StoreController {

    private final List<Product> products = new ArrayList<>();

    public StoreController() {
        products.add(new Product(1L, "Coke Omsim", 20.0, "https://www.magicstarsupermarket.com/cdn/shop/products/coke_mismo_1024x1024_c26e2a40-f514-4a87-a672-bebd8e50ba2f_1200x1200.jpg"));
        products.add(new Product(2L, "Cheezy Ghost Pepper", 60.0, "https://cdn.prod.website-files.com/648c0b705ba5eec896efe3d7/64c72d596f9d727a36a72826_Clover%20Cheese%2055g%20no%20violator-2.png"));
        products.add(new Product(3L, "Piattos", 20.0, "https://shopmetro.ph/marketmarket-supermarket/wp-content/uploads/2023/10/SM8927422-2.jpg"));
        products.add(new Product(3L, "Sprite Omsim", 20.0, "https://foodpanda.dhmedia.io/image/darsktores-ph/food/04801981120055.png"));
        products.add(new Product(3L, "Royal OMSIM", 20.0, "https://shopsuki.ph/cdn/shop/products/106546639_1024x.png?"));
        products.add(new Product(3L, "Cheese ring", 20.0, "https://corinthiandistributors.com/wp-content/uploads/2020/03/pixelcut_4-4-1.png"));
    }
    @GetMapping("/store")
    public String storePage(Model model) {
        model.addAttribute("products", products);
        return "store";
    }

    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam Long productId, HttpSession session) {
        @SuppressWarnings("unchecked")
        List<Product> cart = (List<Product>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute("cart", cart);
        }

        products.stream()
                .filter(p -> p.getId().equals(productId))
                .findFirst()
                .ifPresent(cart::add);

        return "redirect:/store";
    }

    @GetMapping("/cart")
    public String viewCart(HttpSession session, Model model) {
        @SuppressWarnings("unchecked")
        List<Product> cart = (List<Product>) session.getAttribute("cart");
        if (cart == null) cart = new ArrayList<>();
        model.addAttribute("cart", cart);
        model.addAttribute("total", cart.stream().mapToDouble(Product::getPrice).sum());
        return "cart";
    }

    @PostMapping("/checkout")
    public String checkout(HttpSession session, Model model) {
        @SuppressWarnings("unchecked")
        List<Product> cart = (List<Product>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            model.addAttribute("error", "Cart is empty!");
            return "cart";
        }
        cart.clear();
        model.addAttribute("message", "Checkout successful!");
        model.addAttribute("cart", cart);
        model.addAttribute("total", 0);
        return "cart";
    }
}