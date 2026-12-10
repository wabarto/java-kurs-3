package org.example;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class ThreadMain {
    public static void main(String[] args) {

        try {
            String content = Files.readString(Path.of("dane.txt"));
        } catch (FileNotFoundException | NoSuchFileException ex) {
            System.out.println("File not found: " + ex.getMessage());
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }




        // throw - rzuca wyjatek
        // throw new RuntimeException();

        // throws - deklarauje w sygnaturze, ze metoda moze rzucic


        BankAccount savings = new SavingsAccount("PL01", new BigDecimal("2000"), new BigDecimal("0.03"));

        try {
            savings.withdraw(new BigDecimal("500"));
        } catch (IllegalStateException ex) {
            System.out.println(ex.getMessage());
        } finally {
            System.out.println("zawsze");
        }


        System.out.println(tricky());

        BufferedReader reader = null;

        try {
            reader = new BufferedReader(new FileReader("dane.txt"));
            System.out.println(reader.readLine());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
        }

        // try with resources - zasoby sa zamykane w odwrotnej kolejnosci niz otwierane
        try (BufferedReader read = new BufferedReader(new FileReader("dane.txt"));
             BufferedReader read2 = new BufferedReader(new FileReader("dane.txt"))) {
            System.out.println(read.readLine());
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }


        try {
            Files.readString(Path.of("dane.txt"));
        } catch (IOException ex) {
            throw new BankException("File error", "FILE_ERROR", ex);
        }

    }

    public BankAccount findAccount() throws IllegalStateException {
        return new SavingsAccount("PL01", new BigDecimal("1000"), new BigDecimal("0.03"));
    }

    static int tricky()
    {
        try {
            throw new RuntimeException();
        } finally {
            return 42; // tak nie robimy
        }
    }}
