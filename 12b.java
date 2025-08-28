// Experiment 12(b): Hashing using Open Addressing (Linear Probing) in Java

class OpenAddressingHashTable {
    private final int SIZE = 10;
    private Integer[] table;

    public OpenAddressingHashTable() {
        table = new Integer[SIZE];
    }

    private int hash(int key) {
        return key % SIZE;
    }

    public void insert(int key) {
        int index = hash(key);
        int startIndex = index;

        while (table[index] != null) {
            index = (index + 1) % SIZE;
            if (index == startIndex) {
                System.out.println("Hash Table is Full");
                return;
            }
        }
        table[index] = key;
    }

    public boolean search(int key) {
        int index = hash(key);
        int startIndex = index;

        while (table[index] != null) {
            if (table[index].equals(key)) return true;
            index = (index + 1) % SIZE;
            if (index == startIndex) break;
        }
        return false;
    }

    public void delete(int key) {
        int index = hash(key);
        int startIndex = index;

        while (table[index] != null) {
            if (table[index].equals(key)) {
                table[index] = null;
                return;
            }
            index = (index + 1) % SIZE;
            if (index == startIndex) break;
        }
    }

    public void display() {
        for (int i = 0; i < SIZE; i++) {
            System.out.println(i + ": " + (table[i] != null ? table[i] : "null"));
        }
    }

    public static void main(String[] args) {
        OpenAddressingHashTable ht = new OpenAddressingHashTable();
        ht.insert(10);
        ht.insert(20);
        ht.insert(15);
        ht.insert(7);
        ht.insert(37);

        System.out.println("Hash Table with Open Addressing (Linear Probing):");
        ht.display();

        System.out.println("Search 20: " + ht.search(20));
        ht.delete(20);
        System.out.println("Search 20 after deletion: " + ht.search(20));
    }
}

