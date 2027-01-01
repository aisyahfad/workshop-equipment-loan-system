/*
 * Project    : T20 - Workshop Equipment Loan System
 * File       : LoanQueue.java
 * Author     : Hasya Qistina (1250300)
 * Structure  : Built-in java.util.ArrayDeque (used as Queue)
 */

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

// Constructor
public class LoanQueue {

    private Map<String, Queue<String>> waitingLists;

    public LoanQueue() {
        waitingLists = new HashMap<>();
    }

    // Add request (ENQUEUE) - Time Complexity: O(1) average
    public void enqueue(String assetTag, String request) {

        if (!waitingLists.containsKey(assetTag)) {
            waitingLists.put(assetTag, new ArrayDeque<>());
        }

        waitingLists.get(assetTag).add(request);

        System.out.println("Request added successfully.");
    }

    // Remove first request (DEQUEUE) - Time Complexity: O(1)
    public String dequeue(String assetTag) {

        if (isEmpty(assetTag)) {
            System.out.println("Queue is empty.");
            return null;
        }

        return waitingLists.get(assetTag).remove();
    }

    // View first request (PEEK) - Time Complexity: O(1)
    public String peek(String assetTag) {

        if (isEmpty(assetTag)) {
            return null;
        }

        return waitingLists.get(assetTag).peek();
    }

    // Check empty queue - Time Complexity: O(1)
    public boolean isEmpty(String assetTag) {

        if (!waitingLists.containsKey(assetTag)) {
            return true;
        }

        return waitingLists.get(assetTag).isEmpty();
    }

    // Count requests - Time Complexity: O(1)
    public int size(String assetTag) {

        if (isEmpty(assetTag)) {
            return 0;
        }

        return waitingLists.get(assetTag).size();
    }

    // Display waiting requests - Time Complexity: O(n)
    public void displayQueue(String assetTag) {

        if (isEmpty(assetTag)) {
            System.out.println("No waiting requests.");
            return;
        }

        System.out.println("Waiting requests for " + assetTag + ":");

        for (String request : waitingLists.get(assetTag)) {
            System.out.println(request);
        }
    }

    // Process next eligible request - Time Complexity: O(1) average
    public String processNextEligibleRequest(
            String assetTag, boolean equipmentAvailable) {

        if (!equipmentAvailable) {
            System.out.println("Equipment is not available.");
            return null;
        }

        if (isEmpty(assetTag)) {
            System.out.println("No waiting requests.");
            return null;
        }

        String request = dequeue(assetTag);

        System.out.println("Request processed: " + request);

        return request;
    }

    // Undo support: remove the newest request - Time Complexity: O(1)
    public void removeLast(String assetTag) {
        if (!isEmpty(assetTag)) {
            ((ArrayDeque<String>) waitingLists.get(assetTag)).pollLast();
        }
    }

    // Undo support: put a processed request back at the front - Time Complexity: O(1) 
    public void addFirst(String assetTag, String request) {
        waitingLists.putIfAbsent(assetTag, new ArrayDeque<>());
        ((ArrayDeque<String>) waitingLists.get(assetTag)).addFirst(request);
    }
}
