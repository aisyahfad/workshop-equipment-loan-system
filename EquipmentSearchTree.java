/*
 * Course : SKJ2023 - Data Structures
 * Project: T20 - Workshop Equipment Loan System
 * File   : EquipmentSearchTree.java
 * Author : NUR IZZATI (1250813)
 * Structure  : TreeMap (Red-Black Tree) keyed by assetTag.
 *              insert/search/remove/contains: O(log n); size: O(1).
 */

import java.util.TreeMap;

public class EquipmentSearchTree {

    private final TreeMap<String, Equipment> index = new TreeMap<>();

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

    public boolean remove(String assetTag) {
        if (assetTag == null) {
            return false;
        }
        return index.remove(normalizeKey(assetTag)) != null;
    }

    public boolean contains(String assetTag) {
        if (assetTag == null) {
            return false;
        }
        return index.containsKey(normalizeKey(assetTag));
    }

    public int size() {
        return index.size();
    }

    private String normalizeKey(String tag) {
        return tag.trim().toUpperCase();
    }
}
