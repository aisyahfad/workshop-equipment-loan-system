/*
 * Project    : T20 - Workshop Equipment Loan System
 * File       : Tree.java
 * Author     : Izyan Batrisya (1253542)
 * Structure  : Built-in java.util.Array (used as tree)
 */

import java.util.*;

public class Tree {

    // Node for equipment
    private static class ItemNode {
        Equipment data;
        ItemNode next;

        ItemNode(Equipment d) {
            data = d;
        }
    }

    // Equipment type
    private static class TypeNode {
        String name;
        ItemNode items;
        TypeNode next;

        TypeNode(String n) {
            name = n;
        }
    }

    // Equipment category
    private static class CategoryNode {
        String name;
        TypeNode types;
        CategoryNode next;

        CategoryNode(String n) {
            name = n;
        }
    }

    // Root node and total count
    private CategoryNode root;
    private int count;

    // Insert equipment - Time Complexity: O(n)
    public boolean insert(Equipment eq) {
        if (eq == null || searchByAssetTag(eq.getAssetTag()) != null)
            return false;

        CategoryNode cat = getOrCreateCat(eq.getCategory());
        TypeNode type = getOrCreateType(cat, eq.getType());
        ItemNode item = new ItemNode(eq);

        // Add item to linked list
        if (type.items == null)
            type.items = item;
        else {
            ItemNode c = type.items;
            while (c.next != null) c = c.next;
            c.next = item;
        }

        count++;
        return true;
    }

    // Search equipment by asset tag - Time Complexity: O(n)
    public Equipment searchByAssetTag(String tag) {
        if (tag == null || root == null) return null;

        // Traverse category, type and item
        for (CategoryNode c = root; c != null; c = c.next)
            for (TypeNode t = c.types; t != null; t = t.next)
                for (ItemNode i = t.items; i != null; i = i.next)
                    if (i.data.getAssetTag().equalsIgnoreCase(tag.trim())) return i.data;

        return null;
    }

    // Delete equipment by asset tag - Time Complexity: O(n) + prune
    public boolean deleteByAssetTag(String tag) {
        if (tag == null || root == null) return false;

        String target = tag.trim();
        CategoryNode cPrev = null;

        // Traverse category
        for (CategoryNode c = root; c != null; cPrev = c, c = c.next) {
            TypeNode tPrev = null;

            // Traverse type
            for (TypeNode t = c.types; t != null; tPrev = t, t = t.next) {
                ItemNode iPrev = null;

                // Traverse equipment item
                for (ItemNode i = t.items; i != null; iPrev = i, i = i.next) {
                    if (i.data.getAssetTag().equalsIgnoreCase(target)) {
                        if (iPrev == null)
                            t.items = i.next;
                        else
                            iPrev.next = i.next;

                        count--;

                        // Remove empty type
                        if (t.items == null) {
                            if (tPrev == null)
                                c.types = t.next;
                            else
                                tPrev.next = t.next;
                        }

                        // Remove empty category
                        if (c.types == null) {
                            if (cPrev == null)
                                root = c.next;
                            else
                                cPrev.next = c.next;
                        }

                        return true;
                    }
                }
            }
        }
        return false;
    }

    // Update equipment status - Time Complexity: O(n)
    public boolean updateStatus(String tag, String status) {
        Equipment eq = searchByAssetTag(tag);

        if (eq == null || status == null || status.trim().isEmpty())
            return false;

        eq.setStatus(status.trim());
        return true;
    }

    // Display equipment hierarchy - Time Complexity: O(n)
    public void traversePreOrder() {
        System.out.println("\n=== Equipment Hierarchy (Pre-Order Traversal) ===");

        if (root == null) {
            System.out.println("(Hierarchy is empty)");
            return;
        }

        printCat(root);
    }

    // Print category
    private void printCat(CategoryNode c) {
        if (c == null) return;

        System.out.println("[Category] " + c.name);
        printType(c.types, "  ");
        printCat(c.next);
    }

    // Print type and equipment
    private void printType(TypeNode t, String ind) {
        if (t == null) return;

        System.out.println(ind + "|-- [Type] " + t.name);

        for (ItemNode i = t.items; i != null; i = i.next)
            System.out.println(ind + "    * " + i.data.getAssetTag() + " | " + i.data.getName() + " | Status: " + i.data.getStatus());

        printType(t.next, ind);
    }

    // Find or create category
    private CategoryNode getOrCreateCat(String name) {
        CategoryNode p = null, c = root;

        while (c != null) {
            if (c.name.equalsIgnoreCase(name))
                return c;

            p = c;
            c = c.next;
        }

        CategoryNode n = new CategoryNode(name);

        if (p == null) root = n;
        else
            p.next = n;

        return n;
    }

    // Find or create type
    private TypeNode getOrCreateType(CategoryNode cat, String name) {
        TypeNode p = null, c = cat.types;

        while (c != null) {
            if (c.name.equalsIgnoreCase(name))
                return c;

            p = c;
            c = c.next;
        }

        TypeNode n = new TypeNode(name);

        if (p == null) cat.types = n;
        else p.next = n;

        return n;
    }

    // Get traversal order tags - Time Complexity: O(n)
    public List<String> getTraversalOrderTags() {
        List<String> tags = new ArrayList<>();

        // Traverse all equipment
        for (CategoryNode c = root; c != null; c = c.next)
            for (TypeNode t = c.types; t != null; t = t.next)
                for (ItemNode i = t.items; i != null; i = i.next)
                    tags.add(i.data.getAssetTag());

        return tags;
    }

    // Get total items - Time Complexity: O(1)
    public int getTotalItems() {
        return count;
    }

    // Check empty tree - Time Complexity: O(1)
    public boolean isEmpty() {
        return root == null;
    }
}
