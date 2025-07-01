package com.example.fhonezy.Context;

public class StoreContextHolder {
    private static final ThreadLocal<String> currentSlug = new ThreadLocal<>();

    public static void setSlug(String slug) {
        currentSlug.set(slug);
    }

    public static String getSlug() {
        return currentSlug.get();
    }

    public static void clear() {
        currentSlug.remove();
    }
}
