package com.example.food.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

@Component
@Primary
public class VegFoodService implements FoodService {

    @Override
    public Map<String, Object> getFoodDetails() {
        Map<String, Object> food = new LinkedHashMap<>();
        food.put("foodType", "Vegetarian");
        food.put("foodName", "Paneer Butter Masala");
        food.put("price", 220);
        food.put("availability", "Available");
        return food;
    }
}
