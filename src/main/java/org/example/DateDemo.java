package org.example;

import java.time.*;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.*;

public class DateDemo {

    public static void main(String[] args) {
        LocalDate date = LocalDate.of(2024, 6, 15);
        LocalTime time = LocalTime.of(14, 30);
        LocalDateTime dateTime = LocalDateTime.of(2024, 6, 15, 14, 30);
        ZonedDateTime zoned = ZonedDateTime.of(dateTime, ZoneId.of("Europe/Warsaw"));
        OffsetDateTime withOffset = OffsetDateTime.of(dateTime, ZoneOffset.of("+02:00"));
        Instant instant = Instant.now();

        Duration duration = Duration.ofHours(2);
        Period period = Period.ofMonths(3);

        System.out.println(date);
        System.out.println(dateTime);
        System.out.println(zoned);
        System.out.println(instant);


        LocalDate from = LocalDate.of(2024, 1, 31);
        System.out.println(from.plus(Period.ofMonths(1)));

        LocalDateTime start = LocalDateTime.of(2024, 1, 15, 10, 0);
        System.out.println(start.plus(Duration.ofHours(25)));


        LocalDate today = LocalDate.now();
        LocalDate birthDate = LocalDate.of(1990, 6, 15);
        LocalDate withEnum = LocalDate.of(1990, Month.JUNE, 15);
        LocalDate parsed = LocalDate.parse("2024-01-15");

        today.getYear(); // 2026
        today.getMonth(); // DECEMBER
        today.getMonthValue(); // 12
        today.getDayOfMonth(); // 31
        today.getDayOfWeek(); // THURSDAY
        today.getDayOfYear(); // 365
        today.lengthOfMonth(); // 31
        today.lengthOfYear(); // 365
        today.isLeapYear(); // false

        LocalDate tomorrow = today.plusDays(1);
        LocalDate nextWeek = today.plusWeeks(1);
        LocalDate nextMonth = today.plusMonths(1);
        LocalDate nextYear = today.plusYears(1);
        LocalDate lastMonth = today.minusMonths(1);

        LocalDate firstDay = today.withDayOfMonth(1); // 2026-12-01
        LocalDate inJanuary = today.withMonth(1); // 2026-01-31
        LocalDate lastDay = today.withDayOfYear(today.lengthOfYear());


        // TemporalAdjusters

        today.with(TemporalAdjusters.firstDayOfMonth());
        today.with(TemporalAdjusters.lastDayOfMonth());
        today.with(TemporalAdjusters.firstDayOfNextMonth());
        today.with(TemporalAdjusters.next(DayOfWeek.FRIDAY));
        today.with(TemporalAdjusters.previous(DayOfWeek.MONDAY));
        today.with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY));
        today.with(TemporalAdjusters.lastInMonth(DayOfWeek.FRIDAY));




        LocalDate d1 = LocalDate.of(2024, 1, 15);
        LocalDate d2 = LocalDate.of(2024, 6, 20);

        d1.isBefore(d2);
        d1.isAfter(d2);
        d1.isEqual(d2);
        d1.compareTo(d2);

        List<LocalDate> dates = new ArrayList<>(List.of(d2, d1));
        Collections.sort(dates);
        System.out.println(dates);

        // rozbite na skladowe
        Period age = Period.between(birthDate, today);
        System.out.println(age.getYears());
        System.out.println(age.getMonths());
        System.out.println(age.getDays());


        // jedna jednostka
        long days = ChronoUnit.DAYS.between(birthDate, today);
        System.out.println(days);
        long weeks = ChronoUnit.WEEKS.between(birthDate, today);
        long months = ChronoUnit.MONTHS.between(birthDate, today);
        long years = ChronoUnit.YEARS.between(birthDate, today);


        LocalTime now = LocalTime.now();
        LocalTime meeting = LocalTime.of(14, 30);
        LocalTime precise = LocalTime.of(14, 30, 45);
        LocalTime parsedTime = LocalTime.parse("14:30:45");


        now.getHour();
        now.getMinute();
        now.getSecond();
        now.getNano();

        LocalTime later = meeting.plusHours(2);
        LocalTime earlier = meeting.minusMinutes(10);


        LocalDateTime a = LocalDateTime.now();
        LocalDateTime b = LocalDateTime.of(2024, 6, 15, 14, 30);
        LocalDateTime c = LocalDateTime.of(LocalDate.of(2024, 6, 15), LocalTime.of(14, 30));
        LocalDateTime d = LocalDateTime.parse("2024-06-15T14:30:45");

        b.toLocalDate();
        b.toLocalTime();

        b.plusWeeks(1);
        b.withHour(3).withMinute(3);


        LocalDateTime s = LocalDateTime.of(2024, 1, 15, 10, 0);
        LocalDateTime e = LocalDateTime.of(2024, 1, 15, 13, 30);


        Duration elapsed = Duration.between(s, e);
        System.out.println(elapsed.toHours());
        System.out.println(elapsed.toMinutes());
        System.out.println(elapsed.toSeconds());
        System.out.println(elapsed.toMinutesPart());


        // Duration - tworzenie i skladanie
        Duration twoHours = Duration.ofHours(2);
        Duration halfHour = Duration.ofMinutes(30);
        Duration total = twoHours.plus(halfHour);
        LocalDateTime l = start.plus(total);
        System.out.println(total);


        // Clock - zegar zatrzymany, zawsze ten sam "today"
        Clock fixedClock = Clock.fixed(
                Instant.parse("2024-06-15T10:00:00Z"),
                ZoneId.of("Europe/Warsaw")
        );
        System.out.println(LocalDate.now(fixedClock));
        System.out.println(LocalDateTime.now(fixedClock));



        ZoneId warsaw = ZoneId.of("Europe/Warsaw");
        ZoneId tokyo = ZoneId.of("Asia/Tokyo");
        ZoneId newYork = ZoneId.of("America/New_York");
        ZoneId systemZone = ZoneId.systemDefault();
        System.out.println(systemZone);

        ZoneId.getAvailableZoneIds()
                .stream()
                .limit(5)
                .forEach(System.out::println);



        ZonedDateTime inWarsaw = ZonedDateTime.of(2024, 6, 15, 14, 30, 0, 0, warsaw);
        System.out.println(inWarsaw);


    }
}
