public class BSTSearch {
    static class Node {
        int key;
        Node left, right;
        Node(int data) {
            key = data;
            left = right = null;
        }
    }

    Node root;

    boolean search(Node root, int key) {
        if (root == null) return false;
        if (root.key == key) return true;
        return key < root.key ? search(root.left, key) : search(root.right, key);
    }

    Node insert(Node root, int key) {
        if (root == null) return new Node(key);
        if (key < root.key) root.left = insert(root.left, key);
        else root.right = insert(root.right, key);
        return root;
    }

    public static void main(String[] args) {
        BSTSearch bst = new BSTSearch();
        int[] keys = {50, 30, 70, 20, 40, 60, 80};
        for (int k : keys) bst.root = bst.insert(bst.root, k);
        int keyToSearch = 40;
        System.out.println("Key " + keyToSearch + " found: " + bst.search(bst.root, keyToSearch));
    }
}
