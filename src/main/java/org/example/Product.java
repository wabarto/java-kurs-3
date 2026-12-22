package org.example;

import com.fasterxml.jackson.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@JsonIgnoreProperties(ignoreUnknown = true) // ignoruj nieznane pola
@JsonInclude(JsonInclude.Include.NON_NULL) // pomin gdy null
public record Product (
        @JsonProperty("id") // inna nazwa w JSON niz w Javie
        String sku,
        @JsonProperty("full_name")
        String name,
        BigDecimal price,

        @JsonIgnore // pomin przy serializacji i deserializacji
        String password,

        @JsonFormat(pattern = "dd-MM-yyyy") // wlasny format
        LocalDate date,
        int stock) {}
