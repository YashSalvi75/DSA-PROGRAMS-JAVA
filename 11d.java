public class BSTPredecessor {
    static class Node {
        int key;
        Node left, right;
        public Node(int item) {
            key = item;
            left = right = null;
        }
    }

    Node root;

    void insert(int key) {
        root = insertRec(root, key);
    }

    Node insertRec(Node root, int key) {
        if (root == null) return new Node(key);
        if (key < root.key)
            root.left = insertRec(root.left, key);
        else if (key > root.key)
            root.right = insertRec(root.right, key);
        return root;
    }

    Node findPredecessor(Node root, int key) {
        Node current = root, predecessor = null;
        while (current != null) {
            if (key > current.key) {
                predecessor = current;
                current = current.right;
            } else {
                current = current.left;
            }
        }
        return predecessor;
    }

    public static void main(String[] args) {
        BSTPredecessor bst = new BSTPredecessor();
        int[] keys = {50, 30, 70, 20, 40, 60, 80};
        for (int k : keys) bst.insert(k);
        Node pred = bst.findPredecessor(bst.root, 60);
        System.out.println("Predecessor of 60: " + (pred != null ? pred.key : "None"));
    }
}
