/* Course : SKJ2023 - Data Structures
 * Project: T20 - Workshop Equipment Loan System
 * File   : WorkshopSystem.java
 * Author/Owners of the files used in Main:
 * Alya   (Equipment) - holds the details of each item (Equipment.java)
 * Izyan  (Tree)      - groups items by category and type (Tree.java)
 * Zati   (Search)    - finds an item by asset tag (EquipmentSearchTree.java)
 * Hasya  (Queue)     - lines up waiting borrowers (LoanQueue.java)
 * Aisyah (Stack)     - keeps history for undo (TransactionStack.java)
 */

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class WorkshopSystem {

    // Declare constants - Time Complexity: 0(1)
    private static final String FILE_NAME = "equipment.txt";
    private static final String AVAILABLE = "Available";
    private static final String BORROWED = "On Loan";

    // initialize data structures - Time Complexity: 0(1)
    private static final Scanner input = new Scanner(System.in);
    // Izyan (Tree) - groups equipment by category and type
    private static final Tree tree = new Tree(); // category/type hierarchy
    // Zati (Search) - finds equipment quickly using its asset tag
    private static final EquipmentSearchTree index = new EquipmentSearchTree(); // fast lookup by tag
    // Hasya (Queue) - lines up waiting borrowers, first come first served
    private static final LoanQueue queue = new LoanQueue();
    // Aisyah (Stack) - remembers transactions, latest one on top
    private static final TransactionStack history = new TransactionStack();

    // Main menu - Time Complexity:0(1) per menu iteration, excluding called methods
    public static void main(String[] args) {
        loadEquipment();
        String choice;

        do {
            System.out.println("\nWORKSHOP EQUIPMENT LOAN SYSTEM\n");
            System.out.println("1. Display Equipment");
            System.out.println("2. Add Equipment");
            System.out.println("3. Search Equipment");
            System.out.println("4. Borrow Equipment");
            System.out.println("5. Return Equipment");
            System.out.println("6. View Queue");
            System.out.println("7. Undo Transaction");
            System.out.println("8. View Transaction History");
            System.out.println("9. Exit");
            choice = ask("Enter your choice: ");

            switch (choice) {
                // Izyan (Tree) - displays equipment by category and type
                case "1":
                    tree.traversePreOrder();
                    break;
                case "2":
                    addEquipment();
                    break;
                case "3":
                    searchEquipment();
                    break;
                case "4":
                    borrowEquipment();
                    break;
                case "5":
                    returnEquipment();
                    break;
                case "6":
                    viewQueue();
                    break;
                case "7":
                    undoTransaction();
                    break;
                case "8":
                    history.displayHistory();
                    System.out.println("Total undo steps available: " + history.size());
                    break;
                case "9":
                    saveEquipment();
                    System.out.println("Thank you for using the system!");
                    break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while (!choice.equals("9"));
    }

    // Get user
    private static String ask(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    // Validate input fields
    private static String askField(String prompt) {
        while (true) {
            String value = ask(prompt);
            if (!value.isEmpty() && !value.contains(",") && !value.contains("|")) return value;
            System.out.println("Cannot be empty or contain , or |");
        }
    }

    // Zati (Search) - finds the item with this asset tag
    // Alya (Equipment) - returns the details of that item
    // askEquipment() - Search Equipment by asset Tag
    private static Equipment askEquipment() {
        Equipment eq = index.searchByAssetTag(ask("Enter Asset Tag: "));
        if (eq == null) System.out.println("Equipment not found.");
        return eq;
    }

    // Alya (Equipment) - creates the new equipment
    // Zati (Search) - checks the asset tag is not already used
    // Aisyah (Stack) - records the add so it can be undone
    // addEquipment() - Add new equipment
    private static void addEquipment() {
        String tag = askField("Enter Asset Tag: ");
        if (index.contains(tag)) {
            System.out.println("Asset Tag already exists!");
            return;
        }
        String name = askField("Enter Equipment Name: ");
        String category = askField("Enter Category: ");
        String type = askField("Enter Type: ");

        addToTrees(new Equipment(tag, name, category, type, AVAILABLE));
        history.push("ADD|" + tag + "|");
        saveEquipment();
    }

    // askPhone() - Validate phone number
    private static String askPhone() {
        while (true) {
            String phone = ask("Enter Phone Number: ");
            if (phone.matches("\\d{10,11}")) return phone;
            System.out.println("Invalid phone number. Enter 10 or 11 digits without - or spaces.");
        }
    }

    // Zati (Search) - stores the item for quick searching
    // Izyan (Tree) - places the item under its category and type
    // addToTrees(Equipment eq) - Insert equipment into both trees
    private static void addToTrees(Equipment eq) {
        if (index.insert(eq)) tree.insert(eq);
    }

    // Zati (Search) - finds the item by asset tag
    // Alya (Equipment) - shows the item details
    // searchEquipment() - Search and display equipment
    private static void searchEquipment() {
        Equipment eq = askEquipment();
        if (eq != null) System.out.println(eq);
    }

    // Alya (Equipment) - checks whether the item is available
    // Izyan (Tree) - changes the status to On Loan
    // Hasya (Queue) - adds the borrower to the line if the item is taken
    // Aisyah (Stack) - records the borrow or queue request
    // borrowEquipment() - Borrow equipment or join waiting queue
    private static void borrowEquipment() {
        Equipment eq = askEquipment();
        if (eq == null) return;

        String name = askField("Enter Borrower Name: ");
        String phone = askPhone();
        String borrower = name + " (" + phone + ")";
        String tag = eq.getAssetTag(); // stored spelling, so queue keys always match

        if (eq.getStatus().equalsIgnoreCase(AVAILABLE)) {
            tree.updateStatus(tag, BORROWED);
            history.push("BORROW|" + tag + "|" + borrower);
            saveEquipment();
            System.out.println(borrower + " borrowed " + eq.getName() + ".");
        } else {
            System.out.println("Equipment is not available. Joining the queue.");
            queue.enqueue(tag, borrower);
            history.push("QUEUE|" + tag + "|" + borrower);
        }
    }

    // Alya (Equipment) - checks that the item is on loan
    // Hasya (Queue) - passes the item to the next person waiting
    // Izyan (Tree) - marks it Available if nobody is waiting
    // Aisyah (Stack) - records the return
    // returnEquipment() - Return equipment and process waiting request
    private static void returnEquipment() {
        Equipment eq = askEquipment();
        if (eq == null) return;

        if (!eq.getStatus().equalsIgnoreCase(BORROWED)) {
            System.out.println("This equipment is not on loan.");
            return;
        }

        String tag = eq.getAssetTag();
        String next = "";

        if (queue.isEmpty(tag)) {
            tree.updateStatus(tag, AVAILABLE);
            System.out.println("Equipment returned.");
        } else {

            // Status stays Borrowed because it goes straight to the next person
            next = queue.processNextEligibleRequest(tag, true);
            System.out.println("Equipment returned and lent to " + next + ".");
        }

        history.push("RETURN|" + tag + " is available");
        saveEquipment();
    }

    // Hasya (Queue) - shows who is waiting for the item
    // viewQueue() - Display waiting queue
    private static void viewQueue() {
        Equipment eq = askEquipment();
        if (eq != null) queue.displayQueue(eq.getAssetTag());
    }

    // Aisyah (Stack) - takes out the latest transaction to undo it
    // Izyan (Tree) - restores the status or removes the added item
    // Zati (Search) - removes an added item from search
    // Hasya (Queue) - restores the waiting line
    // undoTransaction() - Undo latest transaction using Stack
    private static void undoTransaction() {
        String record = history.pop();
        if (record == null) return;

        String[] part = record.split("\\|", -1); // action, tag, borrower
        String tag = part[1];

        switch (part[0]) {
            case "ADD":
                tree.deleteByAssetTag(tag);
                index.remove(tag);
                break;
            case "BORROW":
                tree.updateStatus(tag, AVAILABLE);
                break;
            case "QUEUE":
                queue.removeLast(tag);
                break;
            case "RETURN":
                tree.updateStatus(tag, BORROWED);
                if (!part[2].isEmpty()) queue.addFirst(tag, part[2]);
                break;
        }

        saveEquipment();
        System.out.println("Undone: " + part[0] + " " + tag + " " + part[2]);
    }

    // Izyan (Tree) - gives the order of items to save
    // Zati (Search) - finds each item by its tag
    // Alya (Equipment) - turns each item into a line of text
    // saveEquipment() - Save equipment records to file
    private static void saveEquipment() {
        try (PrintWriter writer = new PrintWriter(FILE_NAME)) {
            for (String tag : tree.getTraversalOrderTags()) {
                writer.println(index.searchByAssetTag(tag).toFileFormat());
            }
        } catch (IOException e) {
            System.out.println("Error saving equipment data.");
        }
    }

    // Alya (Equipment) - creates equipment from each line in the file
    // Zati (Search) - stores each item for quick searching
    // Izyan (Tree) - places each item under its category and type
    // loadEquipment() - Load equipment records from file
    private static void loadEquipment() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No existing equipment file found.");
            return;
        }
        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                String[] d = reader.nextLine().split(",", -1);
                if (d.length == 5) {
                    addToTrees(new Equipment(d[0], d[1], d[2], d[3], d[4]));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading equipment data.");
        }
    }
}
