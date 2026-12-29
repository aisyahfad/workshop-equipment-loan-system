import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class WorkshopSystem {

    private static final String FILE_NAME = "equipment.txt";
    private static final String AVAILABLE = "Available";
    private static final String BORROWED = "Borrowed";

    private static final Scanner input = new Scanner(System.in);
    private static final Tree tree = new Tree(); // category/type hierarchy
    private static final EquipmentSearchTree index = new EquipmentSearchTree(); // fast lookup by tag
    private static final LoanQueue queue = new LoanQueue();
    private static final TransactionStack history = new TransactionStack();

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
            System.out.println("8. Exit");
            choice = ask("Enter your choice: ");

            switch (choice) {
                case "1": tree.traversePreOrder(); break;
                case "2": addEquipment(); break;
                case "3": searchEquipment(); break;
                case "4": borrowEquipment(); break;
                case "5": returnEquipment(); break;
                case "6": viewQueue(); break;
                case "7": undoTransaction(); break;
                case "8":
                    saveEquipment();
                    System.out.println("Thank you for using the system!");
                    break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while (!choice.equals("8"));
    }

    private static String ask(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    // Commas would break the file, | would break the transaction record
    private static String askField(String prompt) {
        while (true) {
            String value = ask(prompt);
            if (!value.isEmpty() && !value.contains(",") && !value.contains("|")) return value;
            System.out.println("Cannot be empty or contain , or |");
        }
    }

    // Asks for an asset tag and returns the matching item, or null
    private static Equipment askEquipment() {
        Equipment eq = index.searchByAssetTag(ask("Enter Asset Tag: "));
        if (eq == null) System.out.println("Equipment not found.");
        return eq;
    }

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

    // Both trees hold the same object, so a status change shows in both
    private static void addToTrees(Equipment eq) {
        if (index.insert(eq)) tree.insert(eq);
    }

    private static void searchEquipment() {
        Equipment eq = askEquipment();
        if (eq != null) System.out.println(eq);
    }

    private static void borrowEquipment() {
        Equipment eq = askEquipment();
        if (eq == null) return;

        String borrower = askField("Enter Borrower Name: ");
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

        history.push("RETURN|" + tag + "|" + next);
        saveEquipment();
    }

    private static void viewQueue() {
        Equipment eq = askEquipment();
        if (eq != null) queue.displayQueue(eq.getAssetTag());
    }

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

    private static void saveEquipment() {
        try (PrintWriter writer = new PrintWriter(FILE_NAME)) {
            for (String tag : tree.getTraversalOrderTags()) {
                writer.println(index.searchByAssetTag(tag).toFileFormat());
            }
        } catch (IOException e) {
            System.out.println("Error saving equipment data.");
        }
    }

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