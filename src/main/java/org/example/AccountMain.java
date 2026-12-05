package org.example;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.*;

public class AccountMain {
    public static void main(String[] args) throws IllegalAccessException {
        BankAccount account = new SavingsAccount("PL01", BigDecimal.valueOf(1000), BigDecimal.valueOf(0.03));
        BankAccount account1 = new SavingsAccount("PL01", BigDecimal.valueOf(1000), BigDecimal.valueOf(0.5));
        BankAccount account2 = new CheckingAccount("PL01", BigDecimal.valueOf(1000), BigDecimal.valueOf(0.5));
//
//        BankAccount account1 = BankAccount.open(1000);
//        BankAccount account = BankAccount.openWithBonus(1000);

        System.out.println(account.getBalance());

        // final znaczy ze zmienna zawsze wskazuje na ten sam obiekt
        final List<String> list = new ArrayList<>();
        list.add("Mateusz");
        list.add("Bartek");

        System.out.println(list);

//        list = new ArrayList<>();  - nie mozemy zmienic referencji

//        account.setBalance(-99999);

        account.deposit(new BigDecimal("100"));

        try {
            account.withdraw(new BigDecimal("-9999"));
        } catch (IllegalStateException | IllegalArgumentException e) {
            System.out.println("Odrzucono: " + e.getMessage());
        }
        System.out.println(account.getBalance());

        System.out.println(account.getHistory());

        account.getHistory().clear();

        System.out.println(account.getHistory());

        BankAccount.getAccountsCreated();

        account.depositAll();
        account.depositAll(BigDecimal.valueOf(10), BigDecimal.valueOf(20), BigDecimal.valueOf(50));
        account.depositAll(BigDecimal.valueOf(10));


        // this moze byc zwrocony w metodzie
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("1").append("1");
        String text = stringBuilder.toString();
        System.out.println(text);


        System.out.println(account);
        System.out.println(account == account1);
        System.out.println(account.equals(account2));

        System.out.println(account.getClass());
        System.out.println(account.getClass().getSimpleName());

        BankAccount savingsAccount = new SavingsAccount("PL01", BigDecimal.valueOf(1000), BigDecimal.valueOf(0.03));
        System.out.println(savingsAccount.getDescription());

        List<BankAccount> accounts = List.of(
                new SavingsAccount("PL01", BigDecimal.valueOf(1000), BigDecimal.valueOf(0.03)),
                new SavingsAccount("PL02", BigDecimal.valueOf(5000), BigDecimal.valueOf(0.03)),
                new CheckingAccount("PL03", BigDecimal.valueOf(1000), BigDecimal.valueOf(5.0)),
                new SavingsAccount("PL04", BigDecimal.valueOf(1000), BigDecimal.valueOf(0.05))
        );

        for (BankAccount acc : accounts) {
            System.out.println(acc.getDescription());
        }

        BigDecimal sum = BigDecimal.ZERO;
        for (BankAccount acc : accounts) {
            sum = sum.add(acc.getBalance());
        }

        System.out.printf("Środki w banku: %.2f zł%n", sum);

        // downcasting - rzutowanie w dol hierarchii czyli z typu ogolnego na typ konkretny

        // wersja niebiezpieczna
        SavingsAccount s = (SavingsAccount) account;



        if (account instanceof SavingsAccount) {
            SavingsAccount acc = (SavingsAccount) account;
            acc.addInterest();
        }

        // wersja bezpieczna z instanceOf - pattern matching
        if (account instanceof SavingsAccount s1) {
            s.addInterest();
            System.out.println(s1.getDescription());
        }


        TransactionHistory history = new TransactionHistory();
        history.record("1");
        history.record("2");

//        history.remove(0);
//        history.set(0, "WPLATA +9999");
//        history.clear();
//


        // overload - przeciazenie - kilka metod o tej samej nazwie, roznych parametrach, kompilator wybiera po typach argumentow
        // override - przeslanianie - podklasa definiuje metode o tej sygnaturze i zastepuje jej dzialanie

        InterestPolicy policy = new PremiumInterest();
        System.out.println(policy.calculate(20_000));


        // lambda
        // (parametry) -> cialo


        InterestPolicy noPolicy = balance -> 0;
        InterestPolicy standard = balance -> balance * 0.03;
        InterestPolicy premium = balance -> balance > 10_000 ? balance * 0.05 : balance * 0.03;

        new TransferService(new SmsNotifier("+48534623222")).transfer(account1, account2, BigDecimal.valueOf(100));
        new TransferService(new EmailNotifier("test@gmail.com")).transfer(account1, account2, BigDecimal.valueOf(100));



        List accounts2 = new ArrayList();
        accounts2.add("123");
        accounts2.add(account);

//        BankAccount account3 = (BankAccount) accounts2.get(1);
//        BankAccount account4 = (BankAccount) accounts2.get(0);


        List<BankAccount> account3 = new ArrayList<>();
//        account3.add("123");

        Box<String> textBox = new Box<>("Hello");
        String text1 = textBox.getContent();

        Box<BankAccount> bankBox = new Box<>(account);
        BankAccount account4 = bankBox.getContent();


        printAll(List.of("1", "2"));
        printAll(List.of(1, 2, 3));
        printAll(List.of(account, account1));

        System.out.println(findMax(List.of(3, 17, 8)));
        System.out.println(findMax(List.of("1", "2")));

//        findMax(List.of(account, account2)); - BankAccount nie implementuje Comparable


        List<SavingsAccount> savingsAccounts = new ArrayList<>();

//        sumBalance(savingsAccounts);
        genericSumBalance(savingsAccounts);
        openAccounts(savingsAccounts);


        Repository<BankAccount, String> repo = new InMemoryAccountRepository();
        repo.save(new SavingsAccount("PL01", BigDecimal.valueOf(1000), BigDecimal.valueOf(0.3)));


        account.setStatus(AccountStatus.ACTIVE);
//        account.setStatus("ACTIVE");

        AccountStatus status = AccountStatus.ACTIVE;

        System.out.println(status);
        System.out.println(status.name());
        System.out.println(status.ordinal()); // nie uzywamy do zapisu
        System.out.println(AccountStatus.valueOf("ACTIVE"));
        System.out.println(Arrays.toString(AccountStatus.values()));


        AccountStatus.ACTIVE.canTransitionTo(AccountStatus.BLOCKED); // true
        AccountStatus.CLOSED.canTransitionTo(AccountStatus.ACTIVE); // false

        EnumSet<AccountStatus> active = EnumSet.of(AccountStatus.ACTIVE, AccountStatus.BLOCKED);
        EnumMap<AccountStatus, Integer> counter = new EnumMap<>(AccountStatus.class);
        counter.put(AccountStatus.ACTIVE, 1234);


        StatementDTO statementDTO = new StatementDTO("pl01", "savings", BigDecimal.valueOf(1000));
        System.out.println(statementDTO.accountNumber());
        System.out.println(statementDTO);


        System.out.println(StatementDTO.from(account));


        // dobrze

        var accounts6 = new ArrayList<BankAccount>();
        var number  = "PL01";
        var sum6 = 0.0;


        for (var acc : accounts) {
            System.out.println(acc.getDescription());
        }


//        źle
//        var x = repo.findById("PL01");
//        var result = description(AccountStatus.ACTIVE);



        SavingsAccount savingsAccount2 = new SavingsAccount("PL01", BigDecimal.valueOf(1000), BigDecimal.valueOf(1.23));


        for (Field field : savingsAccount2.getClass().getSuperclass().getDeclaredFields()) {
            field.setAccessible(true);
            System.out.println(field.getName() + "=" + field.get(savingsAccount2));
        }



//        Collections.sort(accounts);
//        System.out.println(accounts);

        List<BankAccount> sortAccounts = new ArrayList<>();
        sortAccounts.add(new SavingsAccount("PL02", BigDecimal.valueOf(1000), BigDecimal.valueOf(0.03)));
        sortAccounts.add(new SavingsAccount("PL01", BigDecimal.valueOf(1000), BigDecimal.valueOf(0.03)));

        Collections.sort(sortAccounts);
        System.out.println(sortAccounts);
        sortAccounts.sort(null);

        sortAccounts.sort(Comparator.comparing(BankAccount::getBalance));
        sortAccounts.sort(Comparator.comparingInt(BankAccount::getTransactionCount));
        sortAccounts.sort(Comparator.comparing(BankAccount::getBalance).reversed());

        sortAccounts.sort(Comparator.comparing(BankAccount::getAccountNumber)
                .thenComparingInt(BankAccount::getTransactionCount));


        // numer konta malejaco i saldo malejaco
        sortAccounts.sort(Comparator.comparing(BankAccount::getAccountNumber)
                .thenComparing(BankAccount::getBalance)
                .reversed());

        sortAccounts.sort(Comparator.comparing(BankAccount::getAccountNumber)
                .thenComparing(Comparator.comparing(BankAccount::getBalance).reversed()));

        sortAccounts.sort(Comparator.nullsLast(Comparator.comparing(BankAccount::getBalance)));
        sortAccounts.sort(Comparator.nullsFirst(Comparator.comparing(BankAccount::getBalance)));


        sortAccounts.sort(Comparator.naturalOrder());

        Customer c = Customer.builder()
                .pesel("123")
                .name("123")
                .tag("123")
                .firstName("123")
                .build();



        System.out.println(c);

        Customer renamed = c.withName("1234");
        System.out.println(renamed);

    }

    // ? extends BankAccount - list czegos co jest kontem - mozna czytac jako BankAccount, nie mozna nic dodac
    // ? super SavingsAccount - lista konta oszczednosciowego lub jego nadtypu - mozna dodawac, a czytac tylko jak Object


    static BigDecimal sumBalance(List<BankAccount> accounts) {
        BigDecimal sum = BigDecimal.ZERO;
        for (BankAccount account : accounts) {
            sum = sum.add(BigDecimal.ZERO);
        }
        return sum;
    }

    static BigDecimal genericSumBalance(List<? extends BankAccount> accounts) {
        BigDecimal sum = BigDecimal.ZERO;
        for (BankAccount account : accounts) {
            sum = sum.add(account.getBalance());
        }
        return sum;
    }

    static void openAccounts(List<? super SavingsAccount> list) {
        list.add(new SavingsAccount("PL01", BigDecimal.valueOf(1000), BigDecimal.valueOf(0.3)));
    }

    public static <T> void printAll(List<T> list) {
        for (T element : list) {
            System.out.println(element);
        }
    }

    public static <T extends Comparable<T> & Serializable> T findMax(List<T> list) {
        T max = list.get(0);
        for (T item : list) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        return max;
    }

    static String description(AccountStatus status) {
        return switch (status) {
            case ACTIVE ->  "Aktywne";
            case CLOSED -> "Zamkniete";
            case BLOCKED -> "Zablokowane";
        };
    }

}
