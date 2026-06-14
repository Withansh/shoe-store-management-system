package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/practical")
@CrossOrigin(origins = "*") 
public class PracticalViewController {

    @Autowired
    private OrderRepository orderRepository;

    // 🌟 RE-ENGINEERED COMPREHENSIVE DYNAMIC INVENTORY MATRIX MEMORY THREAD
    private static List<Map<String, Object>> targetSneakers = new ArrayList<>();

    static {
        targetSneakers.add(createShoeMap(1, "Nike Air Force 1 '07 Metallic", "9695", 50, "AF1.jpg"));
        targetSneakers.add(createShoeMap(2, "Adidas Samba OG Classic", "10999", 12, "samba.jpg"));
        targetSneakers.add(createShoeMap(3, "Nike Downshifter 12", "4295", 0, "downshifter.jpg"));
        targetSneakers.add(createShoeMap(4, "Air Jordan 1 Retro High", "16995", 8, "Title_Black.jpg"));
        targetSneakers.add(createSneakerMap(5, "Adidas Ultraboost Light", "18999", 15, "Ultraboost Shoes _ adidas US.jpg"));
    }

    private static Map<String, Object> createShoeMap(int id, String name, String price, int stock, String img) {
        Map<String, Object> shoe = new HashMap<>();
        shoe.put("id", id);
        shoe.put("name", name);
        shoe.put("price", price);
        shoe.put("stock", stock);
        shoe.put("imgSource", img);
        return shoe;
    }

    // A helper method just in case there's any typo variation
    private static Map<String, Object> createSneakerMap(int id, String name, String price, int stock, String img) {
        return createShoeMap(id, name, price, stock, img);
    }

    @GetMapping("/sneaker")
    public List<Map<String, Object>> getSneaker() {
        return targetSneakers;
    }

    @PostMapping("/buy")
    public Map<String, Object> buySneaker(@RequestBody Map<String, String> orderDetails) {
        int targetId = Integer.parseInt(orderDetails.get("shoeName")); // Passing ID from front
        
        for (Map<String, Object> shoe : targetSneakers) {
            if ((int) shoe.get("id") == targetId) {
                int currentStock = (int) shoe.get("stock");
                if (currentStock > 0) {
                    shoe.put("stock", currentStock - 1);
                    
                    OrderRecord newOrder = new OrderRecord(
                        orderDetails.get("customerName"),
                        orderDetails.get("userEmail"),
                        (String) shoe.get("name"),
                        (String) shoe.get("price"),
                        orderDetails.get("phone")
                    );
                    orderRepository.save(newOrder);
                }
                break;
            }
        }
        
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        return response;
    }

    @GetMapping("/orders")
    public List<OrderRecord> getOrderHistory() {
        return orderRepository.findAll();
    }

    @GetMapping("/admin/metrics")
    public Map<String, Object> getAdminMetrics() {
        List<OrderRecord> allOrders = orderRepository.findAll();
        long totalOrders = allOrders.size();
        long totalRevenue = 0;
        Set<String> uniqueCustomers = new HashSet<>();

        for (OrderRecord order : allOrders) {
            uniqueCustomers.add(order.getUserEmail());
            try {
                totalRevenue += Long.parseLong(order.getPrice());
            } catch (Exception e) {
                totalRevenue += 9695;
            }
        }

        Map<String, Object> metrics = new HashMap<>();
        metrics.put("totalOrders", totalOrders);
        metrics.put("totalRevenue", totalRevenue);
        metrics.put("uniqueShoppers", uniqueCustomers.size());
        return metrics;
    }

    @DeleteMapping("/admin/clear/{id}")
    public Map<String, Object> deleteOrderRecord(@PathVariable Long id) {
        orderRepository.deleteById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("status", "deleted");
        return response;
    }

    // 🌟 NEW ADMIN ENDPOINT: DYNAMIC MANAGEMENT PANEL FOR STOCK ADDITION & UPDATE MUTATIONS
    @PostMapping("/admin/update-stock")
    public List<Map<String, Object>> updateProductStock(@RequestBody Map<String, String> payload) {
        int targetId = Integer.parseInt(payload.get("shoeId"));
        int incomingStock = Integer.parseInt(payload.get("stockAmount"));
        String actionType = payload.get("actionType"); // "ADD" or "SET"
        
        for (Map<String, Object> shoe : targetSneakers) {
            if ((int) shoe.get("id") == targetId) {
                if ("ADD".equalsIgnoreCase(actionType)) {
                    int oldStock = (int) shoe.get("stock");
                    shoe.put("stock", oldStock + incomingStock);
                } else {
                    shoe.put("stock", incomingStock); // Absolute Value Overwrite mutation
                }
                break;
            }
        }
        return targetSneakers;
    }
}