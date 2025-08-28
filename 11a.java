public class BSTMin {
    static class Node {
        int key;
        Node left, right;
        public Node(int item) {
            key = item;
            left = right = null;
        }
    }

    Node root;

    int findMin(Node node) {
        if (node == null) return -1;
        while (node.left != null)
            node = node.left;
        return node.key;
    }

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

    public static void main(String[] args) {
        BSTMin bst = new BSTMin();
        int[] keys = {50, 30, 20, 40, 70, 60, 80};
        for (int k : keys) bst.insert(k);
        System.out.println("Minimum key = " + bst.findMin(bst.root));
    }
}
