package com.example.springmvclab.controller;

import com.example.springmvclab.model.Product;
import com.example.springmvclab.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class StatisticsController {

    private final ProductService productService;

    public StatisticsController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/statistics")
    public String statistics(Model model) {
        List<Product> products = productService.findAll();

        int totalProducts = products.size();
        Map<String, Long> totalPerCategory = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.counting()));

        Product max = products.stream().max(Comparator.comparingDouble(Product::getPrice)).orElse(null);
        Product min = products.stream().min(Comparator.comparingDouble(Product::getPrice)).orElse(null);

        double avgPrice = products.stream().mapToDouble(Product::getPrice).average().orElse(0);
        long lowStockCount = products.stream().filter(p -> p.getStock() < 20).count();

        model.addAttribute("title", "Statistik Produk");
        model.addAttribute("totalProducts", totalProducts);
        model.addAttribute("totalPerCategory", totalPerCategory);
        model.addAttribute("mostExpensive", max);
        model.addAttribute("cheapest", min);
        model.addAttribute("avgPrice", avgPrice);
        model.addAttribute("lowStockCount", lowStockCount);

        return "statistics";
    }
}
