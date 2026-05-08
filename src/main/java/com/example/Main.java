package com.example;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    // Correct API endpoint for CMS EHR Incentive Program Measures
    private static final String API_URL = "https://www.healthit.gov/data/open-api?source=Meaningful-Use-Acceleration-Scorecard.csv";

    public static void main(String[] args) throws IOException {
        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder().url(API_URL).build();
        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                System.err.println("Failed to fetch data: " + response);
                return;
            }
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.body().string());
            List<JsonNode> records = new ArrayList<>();
            if (root.isArray()) {
                root.forEach(records::add);
            }
            
            // Filter for 2014 data and extract percentage of eligible and critical access hospitals with Meaningful Use of CEHRT
            Map<String, Double> statePercentages = new TreeMap<>();
            for (JsonNode rec : records) {
                String period = rec.path("period").asText();
                String region = rec.path("region").asText();
                
                // Check if period starts with 2014
                if (period != null && period.startsWith("2014")) {
                    // pct_hospitals_mu is the percentage of Eligible and Critical Access Hospitals that have Demonstrated Meaningful Use of CEHRT
                    double percentage = rec.path("pct_hospitals_mu").asDouble(-1);
                    
                    if (percentage >= 0 && region != null && !region.isEmpty()) {
                        statePercentages.put(region, percentage);
                    }
                }
            }
            
            // Sort by percentage in descending order
            List<Map.Entry<String, Double>> sorted = statePercentages.entrySet().stream()
                    .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                    .collect(Collectors.toList());
            
            System.out.printf("%-35s %-20s\n", "State", "% Demonstrated MU");
            System.out.println("----------------------------------------------");
            for (Map.Entry<String, Double> entry : sorted) {
                System.out.printf("%-35s %-20.2f\n", entry.getKey(), entry.getValue());
            }
        }
    }
}
