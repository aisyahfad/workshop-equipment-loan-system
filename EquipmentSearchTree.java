
/*
 * Course : SKJ2023 - Data Structures
 * Project: T20 - Workshop Equipment Loan System
 * File   : EquipmentSearchTree.java
 * Author : NUR IZZATI (1250813)
 * Notes  : TreeMap (Red-Black Tree) keyed by assetTag.
 *          insert/search/remove/contains: O(log n); size: O(1).
 */
import java.util.TreeMap;

public class EquipmentSearchTree {

    // Main search index mapping a normalized asset tag to its Equipment object
    private final TreeMap<String, Equipment> index = new TreeMap<>();

    /**
     * Inserts a new equipment record into the search tree
     * Time Complexity: O(log n)
     */
    
    public boolean insert(Equipment eq) {
        if (eq == null || eq.getAssetTag() == null) {
            return false;
        }
        String key = normalizeKey(eq.getAssetTag());
        if (key.isEmpty() || index.containsKey(key)) {
            return false;
        }
        index.put(key, eq);
        return true;
    }

    /**
     * Searches for an equipment record by its asset tag.
     * Time Complexity: O(log n)
     */
    
    public Equipment searchByAssetTag(String assetTag) {
        if (assetTag == null) {
            return null;
        }
        String key = normalizeKey(assetTag);
        if (key.isEmpty()) {
            return null;
        }
        return index.get(key);
    }

    /**
     * Removes an equipment record from the search tree by its asset tag.
     * Time Complexity: O(log n)
     */
    
    public boolean remove(String assetTag) {
        if (assetTag == null) {
            return false;
        }
        return index.remove(normalizeKey(assetTag)) != null;
    }

    /**
     * Checks whether an asset tag currently exists in the search tree.
     * Time Complexity: O(log n)
     */
    
    public boolean contains(String assetTag) {
        if (assetTag == null) {
            return false;
        }
        return index.containsKey(normalizeKey(assetTag));
    }

     /**
     * Returns the total number of equipment records stored in the index.
     * Time Complexity: O(1)
     */
    
    public int size() {
        return index.size();
    }

    private String normalizeKey(String tag) {
        return tag.trim().toUpperCase();
    }
}
