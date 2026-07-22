import java.util.LinkedList;

class Hashmap {
    private Node[] table;
    private float loadFactor = 0.75f;
    private int entries = 0;

    class Node {
        int key;
        int val;
        Node next;
        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
        int getValue() {
            return this.val;
        }
        int getKey() {
            return this.key;
        }
    }

    Hashmap() {
        table = new Node[4];
    }
    Hashmap(int initialCapacity) {
        table = new Node[initialCapacity];
    }
    Hashmap(int initialCapacity, float loadFactor) {
        table = new Node[initialCapacity];
        this.loadFactor = loadFactor;
    }

    private int hashFunction(int key) {
        Integer k = key;
        return (k.hashCode())%table.length;
    }

    private void rehash() {
        int newCapacity = table.length*2;
        Node[] oldTable = table;
        Node[] newTable = new Node[newCapacity];
        table = newTable;
        entries = 0;  // very important (shouldn't be ignored)
        for(int i = 0; i<oldTable.length; i++) {
            Node temp = oldTable[i];
            while(temp != null) {
                put(temp.key, temp.val);
                temp = temp.next;
            }
        }
    }

    void put(int key, int value) {
        if(entries >= loadFactor*table.length) {
            rehash();
        }
        int hK = hashFunction(key);
        Node temp = table[hK];
        if(containsKey(key)) {  //update the value
            while(temp.key != key) temp = temp.next;
            temp.val = value;
        } else {  //insert the entry
            Node n = new Node(key, value);
            if(temp==null) table[hK] = n;
            else {
                while(temp.next != null) temp = temp.next;
                temp.next = n;
            }
            entries++;
        }
    }

    int get(int key) {
        int hK = hashFunction(key);
        Node temp = table[hK];
        while(temp!=null) {
            if(temp.key==key) return temp.val;
            temp = temp.next;
        }
        return -1;
    }

    int remove(int key) {
        int hK = hashFunction(key);
        Node temp = table[hK];
        if(containsKey(key)) {
            entries--;
            if(temp.key == key) {
                table[hK] = temp.next;
                return temp.val;
            }
            while(temp.next.key != key) temp = temp.next;
            int val = temp.next.val;
            temp.next = temp.next.next;
            return val;
        }
        return -1;
    }

    boolean containsKey(int key) {
        int hK = hashFunction(key);
        Node temp = table[hK];
        while(temp != null) {
            if(temp.key==key) return true;
            temp = temp.next;
        }
        return false;
    }

    int[] keySet() {
        int[] arr = new int[entries];
        int j = 0;
        for(int i = 0; i<table.length; i++) {
            Node temp = table[i];
            while(temp != null) {
                arr[j++] = temp.key;
                temp = temp.next;
            }
        }
        return arr;
    }

    int[] values() {
        int[] arr = new int[entries];
        int j = 0;
        for(int i = 0; i<table.length; i++) {
            Node temp = table[i];
            while(temp != null) {
                arr[j++] = temp.val;
                temp = temp.next;
            }
        }
        return arr;
    }

    Node[] entrySet() {
        Node[] arr = new Node[entries];
        int j = 0;
        for(int i = 0; i<table.length; i++) {
            Node temp = table[i];
            while(temp != null) {
                Node n = new Node(temp.key, temp.val);
                arr[j++] = n;
                temp = temp.next;
            }
        }
        return arr;
    }

    int size() {
        return entries;
    }
}

class MyHashMap<K, V> {
    private LinkedList<Node>[] table;  //just create an array whose element stores references of LinkedList but it will not create actual LinkedList objects at each index of array
    private float loadFactor = 0.75f;
    private int entries;

    private class Node {
        K key;
        V value;
        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    MyHashMap() {
        table = new LinkedList[4];
        initTable();
    }
    MyHashMap(int initialCapacity) {
        table = new LinkedList[initialCapacity];
        initTable();
    }
    MyHashMap(int initialCapacity, float loadFactor) {
        table = new LinkedList[initialCapacity];
        this.loadFactor = loadFactor;
        initTable();
    }

    private void initTable() {
        for(int i = 0; i<table.length; i++) {
            table[i] = new LinkedList<>();
        }
    }

    private int hashFunction(K key) {
        return Math.abs(key.hashCode())%table.length;
    }

    private Node search(K key) {
        int hashCode = hashFunction(key);
        for(var node : table[hashCode]) {
            if(node.key == key) return node;
        }
        return null; 
    }

    private void rehash() {
        LinkedList<Node>[] oldTable = table;
        LinkedList<Node>[] newTable = new LinkedList[table.length*2];
        table = newTable;
        initTable();
        entries = 0;
        for(var ll : oldTable) {
            for(var node : ll) {
                put(node.key, node.value);
            }
        }
    }

    void put(K key, V value) {
        if(entries >= loadFactor*table.length) rehash();
        int hashCode = hashFunction(key);
        Node checkNode = search(key);
        if(checkNode != null) checkNode.value = value;
        else {
            Node temp = new Node(key, value);
            table[hashCode].add(temp);
            entries++;
        }
    }

    V remove(K key) {
        int hashCode = hashFunction(key);
        Node checkNode = search(key);
        if(checkNode != null) {
            V value = checkNode.value;
            table[hashCode].remove(checkNode);
            return value;
        }
        return null;
    }

    V get(K key) {
        Node checkNode = search(key);
        if(checkNode != null) return checkNode.value;
        return null;
    }
    
    int size() {
        return entries;
    }
}

public class HashMapImplementation {
    
    public static void main(String[] args) {
        // int[] arr = {1, 3, 2, 1, 4, 1, 4, 4, 2, 2, 5, 5, 5};
        // Hashmap mp = new Hashmap();
        // for(var i : arr) {
        //     if(mp.containsKey(i)) {
        //         int val = mp.get(i);
        //         mp.put(i, ++val);
        //     } else mp.put(i, 1);
        // }
        // System.out.println("Size : " + mp.size());
        // System.out.println(mp.remove(5));
        // System.out.println("Size : " + mp.size()); 
        // int max = arr[0];
        // for(var e : mp.entrySet()) {
        //     if(e.getValue() > mp.get(max)) max = e.getKey();
        // }
        // System.out.printf("%d appeared the most number of times", max);

        MyHashMap<String, Integer> mp = new MyHashMap<>();
        mp.put("Pencil", 30);
        mp.put("Notebook", 45);
        System.out.println(mp.size());
        mp.put("Eraser", 34);
        mp.put("Sharpner", 56);
        mp.put("Ruler", 32);
        System.out.println(mp.size());
        mp.put("Pencil", 76);
        System.out.println(mp.get("Pencil"));
        System.out.println(mp.get("Sharpner"));
        System.out.println(mp.remove("Sharpner"));
        System.out.println(mp.remove("Sharpner"));
        System.out.println(mp.get("Sharpner"));
    }
}