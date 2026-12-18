package org.example;

import java.io.*;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.stream.Stream;

public class FilesDemo {
    public static void main(String[] args) throws IOException {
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








    }
}
