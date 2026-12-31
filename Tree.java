import java.util.*;

// References: Chap1 (Tree/ADT), Chap2 (O(1)/O(n)), Week 3 (linked nodes)
public class Tree {
    private static class ItemNode { 
        Equipment data; 
        ItemNode next; 
        ItemNode(Equipment d) { 
            data = d; 
        } 
    }
    
    private static class TypeNode { 
        String name; 
        ItemNode items; 
        TypeNode next; 
        TypeNode(String n) { 
            name = n; 
        } 
    }
    
    private static class CategoryNode { 
        String name; 
        TypeNode types; 
        CategoryNode next; 
        CategoryNode(String n) { 
            name = n; 
        } 
    }

    private CategoryNode root;
    private int count;

    public boolean insert(Equipment eq) { // O(n)
        if (eq == null || searchByAssetTag(eq.getAssetTag()) != null) 
            return false;
        
        CategoryNode cat = getOrCreateCat(eq.getCategory());
        TypeNode type = getOrCreateType(cat, eq.getType());
        ItemNode item = new ItemNode(eq);
        
        if (type.items == null) 
            type.items = item;
        else { 
            ItemNode c = type.items; 
            while (c.next != null) c = c.next; c.next = item; 
        }
        count++;
        return true;
    }

    public Equipment searchByAssetTag(String tag) { // O(n)
        if (tag == null || root == null) return null;
        for (CategoryNode c = root; c != null; c = c.next)
            for (TypeNode t = c.types; t != null; t = t.next)
                for (ItemNode i = t.items; i != null; i = i.next)
                    if (i.data.getAssetTag().equalsIgnoreCase(tag.trim())) return i.data;
        return null;
    }

    public boolean deleteByAssetTag(String tag) { // O(n) + prune
        if (tag == null || root == null) return false;
        String target = tag.trim();
        CategoryNode cPrev = null;
        for (CategoryNode c = root; c != null; cPrev = c, c = c.next) {
            TypeNode tPrev = null;
            for (TypeNode t = c.types; t != null; tPrev = t, t = t.next) {
                ItemNode iPrev = null;
                for (ItemNode i = t.items; i != null; iPrev = i, i = i.next) {
                    if (i.data.getAssetTag().equalsIgnoreCase(target)) {
                        if (iPrev == null) 
                            t.items = i.next; 
                        else 
                            iPrev.next = i.next;
                        count--;
                        if (t.items == null) { 
                            if (tPrev == null) 
                                c.types = t.next; 
                            else 
                                tPrev.next = t.next; 
                        }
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

    public boolean updateStatus(String tag, String status) { // O(n)
        Equipment eq = searchByAssetTag(tag);
        if (eq == null || status == null || status.trim().isEmpty()) 
            return false;
        eq.setStatus(status.trim());
        return true;
    }

    public void traversePreOrder() { // O(n)
        System.out.println("\n=== Equipment Hierarchy (Pre-Order Traversal) ===");
        if (root == null) { 
            System.out.println("(Hierarchy is empty)"); 
            return; 
        }
        printCat(root);
    }

    private void printCat(CategoryNode c) {
        if (c == null) return;
        System.out.println("[Category] " + c.name);
        printType(c.types, "  ");
        printCat(c.next);
    }

    private void printType(TypeNode t, String ind) {
        if (t == null) return;
        System.out.println(ind + "|-- [Type] " + t.name);
        for (ItemNode i = t.items; i != null; i = i.next)
            System.out.println(ind + "    * " + i.data.getAssetTag() + " | " + i.data.getName() + " | Status: " + i.data.getStatus());
        printType(t.next, ind);
    }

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

    private TypeNode getOrCreateType(CategoryNode cat, String name) {
        TypeNode p = null, c = cat.types;
        while (c != null) { 
            if (c.name.equalsIgnoreCase(name)) 
                return c; 
            p = c; 
            c = c.next; 
        }
        TypeNode n = new TypeNode(name);
        if (p == null) cat.types = n; else p.next = n;
        return n;
    }

    public List<String> getTraversalOrderTags() {
        List<String> tags = new ArrayList<>();
        for (CategoryNode c = root; c != null; c = c.next)
            for (TypeNode t = c.types; t != null; t = t.next)
                for (ItemNode i = t.items; i != null; i = i.next) tags.add(i.data.getAssetTag());
        return tags;
    }

    public int getTotalItems() { // O(1)
        return count; 
    }
    public boolean isEmpty() { // O(1)
        return root == null; 
    } 
}
