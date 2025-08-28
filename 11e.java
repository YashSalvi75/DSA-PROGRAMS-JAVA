public class BSTSuccessor {
    static class Node {
        int key;
        Node left, right;
        Node(int val) {
            key = val;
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
        else
            root.right = insertRec(root.right, key);
        return root;
    }

    Node findSuccessor(Node root, int key) {
        Node current = root, successor = null;
        while (current != null) {
            if (key < current.key) {
                successor = current;
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return successor;
    }

    public static void main(String[] args) {
        BSTSuccessor bst = new BSTSuccessor();
        int[] keys = {50, 30, 70, 20, 40, 60, 80};
        for (int k : keys) bst.insert(k);
        Node succ = bst.findSuccessor(bst.root, 60);
        System.out.println("Successor of 60: " + (succ != null ? succ.key : "None"));
    }
}
