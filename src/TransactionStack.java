/* Project: T20 - Workshop Equipment Loan System
 * File   : TransactionStack.java
 * Author : Aisyah Mohd Fadhlan (1250125)
 * Structure  : Built-in java.util.Stack (backed by Vector / resizable array)
 */

import java.util.Stack;

public class TransactionStack {

    // Store transaction history
    private Stack<String> transactions;

    // Constructor
    public TransactionStack() {
        transactions = new Stack<>();
    }

    // Add a new transaction (PUSH) - Time Complexity: O(1) amortized
    public void push(String transaction) {
        transactions.push(transaction);
        System.out.println("Transaction recorded!");
    }

    // Remove the latest transaction (POP) - Time Complexity: O(1)
    public String pop() {
        if (isEmpty()) {
            System.out.println("No transaction to undo.");
            return null;
        }

        return transactions.pop();
    }

    // View the latest transaction (PEEK) - Time Complexity: O(1)
    public String peek() {
        if (isEmpty()) {
            System.out.println("No transaction available.");
            return null;
        }

        return transactions.peek();
    }

    // Check whether stack is empty - Time Complexity: O(1)
    public boolean isEmpty() {
        return transactions.isEmpty();
    }

    // Get number of transactions - Time Complexity: O(1)
    public int size() {
        return transactions.size();
    }

    // Display all transaction history - Time Complexity: O(n)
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
