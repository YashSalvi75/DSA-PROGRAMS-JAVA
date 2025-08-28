// Experiment 12(a): Hashing using Separate Chaining in Java

import java.util.LinkedList;

class SeparateChainingHashTable {
    private final int SIZE = 10;
    private LinkedList<Integer>[] table;

    public SeparateChainingHashTable() {
        table = new LinkedList[SIZE];
        for (int i = 0; i < SIZE; i++)
            table[i] = new LinkedList<>();
    }

    private int hash(int key) {
        return key % SIZE;
    }

    public void insert(int key) {
        int index = hash(key);
        if (!table[index].contains(key)) {
            table[index].add(key);
        }
    }

    public void delete(int key) {
        int index = hash(key);
        table[index].remove((Integer) key);
    }

    public boolean search(int key) {
        int index = hash(key);
        return table[index].contains(key);
    }

    public void display() {
        for (int i = 0; i < SIZE; i++) {
            System.out.print(i + ": ");
            for (int val : table[i])
                System.out.print(val + " -> ");
            System.out.println("null");
        }
    }

    public static void main(String[] args) {
        SeparateChainingHashTable ht = new SeparateChainingHashTable();
        ht.insert(10);
        ht.insert(20);
        ht.insert(15);
        ht.insert(7);
        ht.insert(37);

        System.out.println("Hash Table with Separate Chaining:");
        ht.display();

        System.out.println("Search 20: " + ht.search(20));
        ht.delete(20);
        System.out.println("Search 20 after deletion: " + ht.search(20));
    }
}

