/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package equipmentsearchtree;

/**
 *
 * @author razla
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
            return false; // elak duplicate asset tag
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
        String key = normalizeKey(assetTag);
        return index.remove(key) != null;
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
