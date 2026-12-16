package org.example;

import java.math.BigDecimal;
import java.util.List;

public record ProductStream (String sku, String name, String category, BigDecimal price, int stock, double rating, List<String> elements) {}
