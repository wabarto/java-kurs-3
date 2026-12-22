package org.example;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.opencsv.CSVReader;

import java.io.*;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FilesDemo {

    static ObjectMapper mapper = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false) // nieznane pola nie wywalaja deserializacji
            .enable(SerializationFeature.INDENT_OUTPUT) // wciecia na stale
            .setSerializationInclusion(JsonInclude.Include.NON_NULL) // pomijaj pola przy zapisie
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS); // wlasciwy zapis dat

    public static void main(String[] args) throws Exception {
        Path file = Path.of("date", "raporty", "sprzedaz.csv");
        System.out.println(file);
        System.out.println(file.getFileName());
        System.out.println(file.getParent());
        System.out.println(file.toAbsolutePath());
        System.out.println(file.getNameCount());

        Path dir = Path.of("date");
        Path result = dir.resolve("output.json");
        System.out.println(result);

        Path from = Path.of("/home/user");
        Path to = Path.of("/home/user/date/file.txt");
        System.out.println(from.relativize(to));


        Files.createDirectories(Path.of("date"));
        // nadpisuje albo tworzy
        Files.writeString(Path.of("date/produkty.txt"), "Laptop Dell\nMysz Logitech\nKlawiatura\n");

        String whole = Files.readString(Path.of("date/produkty.txt"));
        System.out.println(whole);

        List<String> lines = Files.readAllLines(Path.of("date/produkty.txt"));
        System.out.println(lines);


        try (Stream<String> stream = Files.lines(Path.of("date/produkty.txt"))) {
            long count = stream
                    .filter(l -> l.contains("Laptop"))
                    .count();
            System.out.println(count);
        }


        Files.writeString(Path.of("date/produkty.txt"), "123", StandardOpenOption.APPEND);

        List<ProductStream> products = List.of(
                new ProductStream("001", "Laptop", "ELEKTRONIKA", new BigDecimal("1000"), 30, 0.03, List.of("1", "2")),
                new ProductStream("002", "Samsung", "TELEFONY", new BigDecimal("1299"), 30, 0.03, List.of("1", "2")),
                new ProductStream("003", "Monitor", "ELEKTRONIKA", new BigDecimal("1000"), 0, 0.03, List.of("1", "2")),
                new ProductStream("004", "Klawiatura", "AKCESORIA", new BigDecimal("50"), 0, 0.03, List.of("1", "2")),
                new ProductStream("005", "Myszka", "AKCESORIA", new BigDecimal("133"), 30, 0.03, List.of("1", "2"))
        );

        List<String> rows = products.stream()
                .map(p -> p.sku() + "," + p.name())
                .toList();

        Files.write(Path.of("date/produkty.csv"), rows);

        // domyslnie UTF-8, windows-1250 jak nie dzialaja polskie znaki
        String text = Files.readString(Path.of("date/produkty.csv"), Charset.forName("windows-1250"));



        Files.exists(Path.of("date/produkty.txt"));
        Files.isDirectory(Path.of("date"));
        Files.isRegularFile(Path.of("date/produkty.txt"));
        Files.size(Path.of("date/produkty.txt"));

//        Files.createDirectory(Path.of("date/archiwum")); jeden poziom
        Files.createDirectories(Path.of("date/archiwum/old/1")); // cala sciezka


        Files.copy(Path.of("date/produkty.txt"), Path.of("date/snapshot.txt"), StandardCopyOption.REPLACE_EXISTING);
        Files.move(Path.of("date/snapshot.txt"), Path.of("date/archiwum/snapshot.txt"), StandardCopyOption.REPLACE_EXISTING);


        Files.delete(Path.of("date/archiwum/snapshot.txt")); // rzuca wyjatek gdy nie ma pliku
        Files.deleteIfExists(Path.of("date/archiwum/snapshot.txt")); // nie rzuca



        // przegladanie katalogow - sprawdzenie tylko jednego katalogu
        try (Stream<Path> entries = Files.list(Path.of("date"))) {
            entries.filter(Files::isRegularFile)
                    .map(Path::getFileName)
                    .forEach(System.out::println);
        }

        try (Stream<Path> entries = Files.walk(Path.of("date"), 3)) {
            entries.filter(Files::isRegularFile)
                    .map(Path::getFileName)
                    .forEach(System.out::println);
        }


        // BufferedReader wybieramy kiedy potrzebujemy kontroli nad petla
        try (BufferedReader reader = Files.newBufferedReader(Path.of("date/produkty.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }


        try (Stream<String> stream = Files.lines(Path.of("date/produkty.txt"))) {
            stream.forEach(System.out::println);
        }

        try (BufferedWriter writer = Files.newBufferedWriter(Path.of("date/result.txt"))) {
            writer.write("123");
            writer.newLine();
        }


        try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(Path.of("date/result.txt")))) {
            writer.printf("%-20s %10s%n", "PRODUKT", "CENA");
        }


        try (InputStream in = Files.newInputStream(Path.of("date/page.png"));
             OutputStream out = Files.newOutputStream(Path.of("date/snapshot.png"))) {

            byte[] buffer = new byte[8192];
            int read;
            while((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
        }

        // csv

        Files.writeString(Path.of("date/produkty.csv"), """
                sku,name,price,stock
                1,"Laptop, 16GB RAM",3499.00,5
                2,Mysz,129.00,3
                3,PopsutyWiersz,3
                4,Klawiatura,czterysta,5
                """);


        List<Product> loaded = loadProducts(Path.of("date/produkty.csv"));
        System.out.println(loaded);

        exportProducts(loaded, Path.of("date/eksport.csv"));


        readAllLines(Path.of("date/produkty.csv"))
                .forEach(l -> System.out.println(Arrays.toString(l)));

        // json
        // serializacja
        Product laptop = loaded.get(0);
        String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(laptop);
        System.out.println(json);

        String list = mapper.writeValueAsString(loaded);
        System.out.println(list);

        mapper.writerWithDefaultPrettyPrinter()
                .writeValue(Path.of("date/produkty.json").toFile(), loaded);


        String input = """
                {"sku":"9","name":"Laptop","price":899.00,"stock":7}
                """;

        Product parsedProduct = mapper.readValue(input, Product.class);
        System.out.println(parsedProduct);

        JsonCustomer c = mapper.readValue("""
                {"name":"Anna","email":"anna@gmail.com"}
                """, JsonCustomer.class);

        System.out.println(c);

        String listJson = mapper.writeValueAsString(loaded);

        List<Product> wrong = mapper.readValue(listJson, List.class);
        System.out.println(wrong);

//        System.out.println(wrong.get(0).getClass());


        List<Product> correct = mapper.readValue(listJson, new TypeReference<>() {});
        System.out.println(correct);

        Map<String, List<Product>> stringListMap = new HashMap<>();
        stringListMap.put("Laptop", List.of(
                new Product("1", "Dell", new BigDecimal("3299.00"), "123", LocalDate.now(), 5),
                new Product("1", "HP", new BigDecimal("4200.00"), "123", LocalDate.now(), 5)
                ));

        String mapJson = mapper.writeValueAsString(stringListMap);

        System.out.println(mapJson);


        Map<String, List<Product>> byCategory = mapper.readValue(mapJson, new TypeReference<>() {});
        System.out.println(byCategory);


        System.out.println(mapper.writeValueAsString(new Order("1", LocalDate.now())));


        String response = """
                {
                    "status": "ok",
                    "date": {
                        "product": { "id": 1, "name": "Laptop", "price": 3499.00 },
                        "tags": ["nowosc", "promocja", "polecane"]
                    },
                    "meta": { "total": 1, "page": 1 }
                }
                """;

        JsonNode root = mapper.readTree(response);
        System.out.println(root.get("status").asText());
        System.out.println(root.get("meta").get("total").asInt());

        String name = root.path("date").path("product").path("name").asText();
        System.out.println(name);

        String missing = root.path("date").path("not-existing").path("name").asText();
        System.out.println(missing);

        // path jest bezpieczniejszy, jak nie istnieje pole to get zwraca nulla, a path pusty wezel


        JsonNode tags = root.path("date").path("tags");

        if (tags.isArray()) {
            tags.forEach(t -> System.out.println(t.asText()));
        }


        System.out.println(root.has("status"));
        System.out.println(root.path("cokolwiek").isMissingNode());
        System.out.println(root.path("date").path("product").isObject());

        Product product = mapper.treeToValue(root.path("date").path("product"), Product.class);
        System.out.println(product);


        ObjectNode node = mapper.createObjectNode();
        node.put("status", "ok");
        node.put("count", products.size());

        ArrayNode names = mapper.createArrayNode();
        products.forEach(p -> names.add(p.name()));
        node.set("products", names);

        System.out.println(mapper.writeValueAsString(node));

        Payment payment = new CardPayment(new BigDecimal("199.00"), "1234");
        System.out.println(mapper.writeValueAsString(payment));


        String input1 = """
                {
                  "type" : "transfer",
                  "amount" : 199.00,
                  "iban" : "1234"
                }
                """;

        Payment parsedPayment = mapper.readValue(input1, Payment.class);
        System.out.println(parsedPayment.getClass().getSimpleName());




    }

    static Optional<Product> parseLine(String line, int lineNumber) {
        String[] fields = line.split(",");

        if (fields.length != 4) {
            System.err.println("Oczekiwano 4 pol, linia: " + lineNumber);
            return Optional.empty();
        }

        try {
            return Optional.of(new Product(
                    fields[0].trim(),
                    fields[1].trim(),
                    new BigDecimal(fields[2].trim()),
                    "123",
                    LocalDate.now(),
                    Integer.parseInt(fields[3].trim())
            ));
        } catch(NumberFormatException e) {
            System.err.printf("Wiersz %d: nieprawidlowa liczba - %s%n", lineNumber, e.getMessage());
            return Optional.empty();
        }
    }

    static List<Product> loadProducts(Path file) throws IOException {
        List<String> lines = Files.readAllLines(file);
        List<Product> result = new ArrayList<>();

        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.isBlank()) {
                continue;
            }
            parseLine(line, i + 1).ifPresent(result::add);
        }
        return List.copyOf(result);
    }

    static List<Product> loadLarge(Path file) throws IOException {
        try (Stream<String> lines = Files.lines(file)) {
            return lines.skip(1)
                    .filter(l -> !l.isBlank())
                    .map(l -> parseLine(l, 0))
                    .flatMap(Optional::stream)
                    .toList();
        }
    }

    static void exportProducts(List<Product> list, Path file) throws IOException {
        String csv = Stream.concat(
                Stream.of("sku,name,price,stock"),
                list.stream()
                        .map(p -> String.join(",", p.sku(), p.name(), p.price().toString(), String.valueOf(p.stock())
                        ))).collect(Collectors.joining("\n"));

        Files.writeString(file, csv);
    }

    public static List<String[]> readAllLines(Path filePath) throws Exception {
        try (Reader reader = Files.newBufferedReader(filePath)) {
            try (CSVReader csvReader = new CSVReader(reader)) {
                return csvReader.readAll();
            }
        }
    }
}
