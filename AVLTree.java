class Node {
    int key, height;
    Node left, right;

    Node(int d) {
        key = d;
        height = 1;
    }
}

class AVLTree {

    Node root;

    int height(Node N) {
        if (N == null)
            return 0;
        return N.height;
    }

    int max(int a, int b) {
        return (a > b) ? a : b;
    }

    Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;

        return x;
    }

    Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;

        return y;
    }

    int getBalance(Node N) {
        if (N == null)
            return 0;

        return height(N.left) - height(N.right);
    }

    Node insert(Node node, int key) {

        if (node == null)
            return new Node(key);

        if (key < node.key)
            node.left = insert(node.left, key);

        else if (key > node.key)
            node.right = insert(node.right, key);

        else
            return node;

        node.height = 1 + max(height(node.left),
                height(node.right));

        int balance = getBalance(node);

        if (balance > 1 && key < node.left.key)
            return rightRotate(node);

        if (balance < -1 && key > node.right.key)
            return leftRotate(node);

        if (balance > 1 && key > node.left.key) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (balance < -1 && key < node.right.key) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    Node minValue(Node node) {
        Node current = node;

        while (current.left != null)
            current = current.left;

        return current;
    }

    Node delete(Node root, int key) {

        if (root == null)
            return root;

        if (key < root.key)
            root.left = delete(root.left, key);

        else if (key > root.key)
            root.right = delete(root.right, key);

        else {

            if ((root.left == null) ||
                    (root.right == null)) {

                Node temp;

                if (root.left != null)
                    temp = root.left;
                else
                    temp = root.right;

                if (temp == null) {
                    temp = root;
                    root = null;
                } else
                    root = temp;

            } else {

                Node temp = minValue(root.right);

                root.key = temp.key;

                root.right = delete(root.right,
                        temp.key);
            }
        }

        if (root == null)
            return root;

        root.height = max(height(root.left),
                height(root.right)) + 1;

        int balance = getBalance(root);

        if (balance > 1 &&
                getBalance(root.left) >= 0)
            return rightRotate(root);

        if (balance > 1 &&
                getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        if (balance < -1 &&
                getBalance(root.right) <= 0)
            return leftRotate(root);

        if (balance < -1 &&
                getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.key + " ");
            inorder(node.right);
        }
    }

    public static void main(String[] args) {

        AVLTree tree = new AVLTree();

        int[] ids = {
                20, 30, 35, 40, 45,
                50, 60, 65, 70,
                75, 80, 85, 90
        };

        System.out.println("Inserting Patient IDs:");

        for (int id : ids) {
            System.out.print(id + " ");
            tree.root =
                    tree.insert(tree.root, id);
        }

        System.out.println("\n");

        System.out.println("Tree After Insertions:");
        tree.inorder(tree.root);

        System.out.println("\n");

        int[] deletions = {30, 70, 50};

        for (int d : deletions) {
            System.out.println(
                    "Deleting Patient ID: " + d);
            tree.root =
                    tree.delete(tree.root, d);
        }

        System.out.println("\nFinal In-order Traversal:");

        tree.inorder(tree.root);

        System.out.println("\n");

        System.out.println(
                "Insert Complexity: O(log n)");
        System.out.println(
                "Delete Complexity: O(log n)");
        System.out.println(
                "Search Complexity: O(log n)");

        System.out.println(
                "AVL Tree maintained balanced indexing.");
    }
}