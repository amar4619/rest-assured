package com.learning.utils;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class Base {
    public static Map<String, Object> map = new HashMap<>();
    
    static {
        try {
            ObjectMapper mapper = new ObjectMapper();
            String filePath = System.getProperty("user.dir") + "/src/main/resources/data/staticData.json";
            map = mapper.readValue(new File(filePath), new TypeReference<Map<String, Object>>() {});
        } catch (Exception e) {
            System.err.println("❌ Error reading staticData.json: " + e.getMessage());
            e.printStackTrace();  // Optional: useful for debugging
        }
    }
}
