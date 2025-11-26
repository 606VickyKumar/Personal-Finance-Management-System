package project;

import java.util.*;

class Transaction {
    String date, type, category, note;
    double amount;

    Transaction(String date, String type, String category, double amount, String note) {
        this.date = date;
        this.type = type;
        this.category = category;
        this.amount = amount;
        this.note = note;
    }
}

class FinanceManager {
    private List<Transaction> list = new ArrayList<>();

    void add(String date, String type, String category, double amount, String note) {
        list.add(new Transaction(date, type, category, amount, note));
        System.out.println("Transaction added!");
    }

    void showAll() {
        if (list.isEmpty()) { System.out.println("No transactions yet!"); return; }
        System.out.printf("%-12s %-10s %-15s %-10s %s\n", "Date", "Type", "Category", "Amount", "Note");
        System.out.println("--------------------------------------------------------------");
        for (Transaction t : list) {
            System.out.printf("%-12s %-10s %-15s %-10.2f %s\n", t.date, t.type, t.category, t.amount, t.note);
        }
    }

    void balance() {
        double bal = 0;
        for (Transaction t : list) {
            if (t.type.equalsIgnoreCase("income")) bal += t.amount;
            else bal -= t.amount;
        }
        System.out.printf("Current Balance: %.2f\n", bal);
    }

    void summary() {
        double income = 0, expense = 0;
        for (Transaction t : list) {
            if (t.type.equalsIgnoreCase("income")) income += t.amount;
            else expense += t.amount;
        }
        System.out.println("Summary:");
        System.out.println("Total Income: " + income);
        System.out.println("Total Expense: " + expense);
        System.out.println("Net Savings: " + (income - expense));
    }
}

public class PersonalFinanceManager {
    static Scanner sc = new Scanner(System.in);

    static String ask(String question) {
        System.out.print(question);
        return sc.nextLine();
    }

    public static void main(String[] args) {
        FinanceManager fm = new FinanceManager();
        System.out.println("=== Personal Finance Manager ===");

        while (true) {
            System.out.println("\n1.Add  2.Show  3.Balance  4.Summary  5.Exit");
            System.out.print("Choose: ");
            int opt;
            try { opt = Integer.parseInt(sc.nextLine()); } 
            catch (Exception e) { System.out.println("Invalid input!"); continue; }

            if (opt == 1) {
                String date = ask("Date (YYYY-MM-DD): ");
                String type = ask("Type (income/expense): ");
                String cat = ask("Category: ");
                double amt = Double.parseDouble(ask("Amount: "));
                String note = ask("Note: ");
                fm.add(date, type, cat, amt, note);
            } 
            else if (opt == 2) fm.showAll();
            else if (opt == 3) fm.balance();
            else if (opt == 4) fm.summary();
            else if (opt == 5) { System.out.println("Bye!"); break; }
            else System.out.println("Invalid option!");
        }
    }
}
  