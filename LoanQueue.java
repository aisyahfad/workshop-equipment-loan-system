// author : hasya qistina
import java.util.Queue;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;

public class LoanQueue {

    private Map<String, Queue<String>> waitingLists;

    public LoanQueue() {
        waitingLists = new HashMap<>();
    }
    public void enqueue(String assetTag, String request) {
    }
    public String dequeue(String assetTag) {
        return null;
    }
    public String peek(String assetTag) {
        return null;
    }
    public boolean isEmpty(String assetTag) {
        return true;
    }
    public int size(String assetTag) {
        return 0;
    }
    public void displayQueue(String assetTag) {
    }
    public String processNextEligibleRequest(String assetTag) {

        return null;
    }
}
