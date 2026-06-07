
class AVLTreeDemo {

    static class Node {
        int key, height;
        Node left, right;

        Node(int key) {
            this.key = key;
            height = 1;
        }
    }

    static Node root;

    static int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    static int getBalance(Node n) {
        return (n == null) ? 0 : height(n.left) - height(n.right);
    }

    static Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        System.out.println("Performed RIGHT Rotation (LL case)");
        return x;
    }

    static Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        System.out.println("Performed LEFT Rotation (RR case)");
        return y;
    }

    static Node insert(Node node, int key) {
        if (node == null) return new Node(key);

        if (key < node.key)
            node.left = insert(node.left, key);
        else if (key > node.key)
            node.right = insert(node.right, key);
        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // LL
        if (balance > 1 && key < node.left.key)
            return rightRotate(node);

        // RR
        if (balance < -1 && key > node.right.key)
            return leftRotate(node);

        // LR
        if (balance > 1 && key > node.left.key) {
            System.out.println("Performed LEFT-RIGHT Rotation (LR case)");
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL
        if (balance < -1 && key < node.right.key) {
            System.out.println("Performed RIGHT-LEFT Rotation (RL case)");
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    static void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.key + " ");
            inorder(root.right);
        }
    }

    static boolean isBalanced(Node node) {
        if (node == null) return true;

        int balance = getBalance(node);
        if (balance > 1 || balance < -1)
            return false;

        return isBalanced(node.left) && isBalanced(node.right);
    }

    // ---------- Simple BST for comparison ----------
    static class BSTNode {
        int key;
        BSTNode left, right;

        BSTNode(int key) {
            this.key = key;
        }
    }

    static BSTNode bstInsert(BSTNode root, int key) {
        if (root == null) return new BSTNode(key);

        if (key < root.key)
            root.left = bstInsert(root.left, key);
        else
            root.right = bstInsert(root.right, key);

        return root;
    }

    static int bstHeight(BSTNode root) {
        if (root == null) return 0;
        return 1 + Math.max(bstHeight(root.left), bstHeight(root.right));
    }

    public static void main(String[] args) {

        int[] keys = {10, 20, 30, 40, 50, 25};

        Node avlRoot = null;
        BSTNode bstRoot = null;

        System.out.println("AVL Insertions:");
        for (int key : keys) {
            avlRoot = insert(avlRoot, key);
        }

        System.out.print("AVL Inorder: ");
        inorder(avlRoot);
        System.out.println();

        System.out.println("AVL Balanced: " + isBalanced(avlRoot));
        System.out.println("AVL Height: " + height(avlRoot));

        System.out.println("\nBST Insertions:");
        for (int key : keys) {
            bstRoot = bstInsert(bstRoot, key);
        }

        System.out.println("BST Height: " + bstHeight(bstRoot));
    }
}