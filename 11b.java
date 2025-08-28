public class BSTMax {
    static class Node {
        int key;
        Node left, right;
        public Node(int item) {
            key = item;
            left = right = null;
        }
    }

    Node root;

    int findMax(Node node) {
        if (node == null) return -1;
        while (node.right != null)
            node = node.right;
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
        BSTMax bst = new BSTMax();
        int[] keys = {50, 30, 20, 40, 70, 60, 80};
        for (int k : keys) bst.insert(k);
        System.out.println("Maximum key = " + bst.findMax(bst.root));
    }
}
