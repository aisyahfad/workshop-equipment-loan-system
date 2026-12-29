// author: aisyah fadhlan

import java.util.Stack;

public class TransactionStack {

    // Store transaction history
    private Stack<String> transactions;

    // Constructor
    public TransactionStack() {
        transactions = new Stack<>();
    }

    // Add a new transaction (PUSH)
    public void push(String transaction) {
        transactions.push(transaction);
        System.out.println("Transaction added successfully!");
    }

    // Remove the latest transaction (POP)
    public String pop() {
        if (isEmpty()) {
            System.out.println("No transaction to undo.");
            return null;
        }

        return transactions.pop();
    }

    // View the latest transaction (PEEK)
    public String peek() {
        if (isEmpty()) {
            System.out.println("No transaction available.");
            return null;
        }

        return transactions.peek();
    }

    // Check whether stack is empty
    public boolean isEmpty() {
        return transactions.isEmpty();
    }

    // Get number of transactions
    public int size() {
        return transactions.size();
    }

    // Display all transaction history
    public void displayHistory() {
        if (isEmpty()) {
            System.out.println("Transaction history is empty.");
            return;
        }

        System.out.println("\n===== TRANSACTION HISTORY =====");

        for (int i = transactions.size() - 1; i >= 0; i--) {
            System.out.println(transactions.get(i));
        }
    }
}
