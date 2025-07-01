package com.example.fhonezy.Utils;

public class SlugGenerator {
    public static String generateSlug(String storeName) {
        return storeName.trim().toLowerCase().replaceAll("[^a-z0-9]+", "-");
    }
}
