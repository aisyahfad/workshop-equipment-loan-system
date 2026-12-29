/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package equipmentsearchtree;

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

    private final TreeMap<String, equipment> index = new TreeMap<>();

    public boolean insert(equipment eq) {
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

    public equipment searchByAssetTag(String assetTag) {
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

