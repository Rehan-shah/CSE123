import java.util.Random;

public class IntTree {
    public IntTreeNode overallRoot;
    private static final Random rand = new Random();

    // pre : max >= 0 (throws IllegalArgumentException if not)
    // post: constructs a sequential tree with given number of nodes
    public IntTree(int max) {
        if (max < 0) {
            throw new IllegalArgumentException("max: " + max);
        }
        overallRoot = buildTree(1, max);
    }

    // ---------- existing sequential builder ----------
    // post: returns a sequential tree with n as its root unless n is greater
    // than max, in which case it returns an empty tree
    private IntTreeNode buildTree(int n, int max) {
        if (n > max) {
            return null;
        } else {
            IntTreeNode left = buildTree(2 * n, max);
            IntTreeNode right = buildTree(2 * n + 1, max);
            return new IntTreeNode(n, left, right);
        }
    }

    // ---------- random generator (added) ----------
    // post: generates a random binary tree with values 0-9, depth up to maxDepth.
    // deeper levels have higher probability of creating children.
    public void generateRandomTree(int maxDepth) {
        if (maxDepth < 1) {
            throw new IllegalArgumentException("maxDepth must be >= 1");
        }
        overallRoot = generateRandomNode(1, maxDepth);
    }

    // post: helper that returns a random node (or null if none) at given depth
    private IntTreeNode generateRandomNode(int currentDepth, int maxDepth) {
        // Always create a node at this position
        IntTreeNode node = new IntTreeNode(rand.nextInt(10)); // 0..9

        // If we've reached the max depth, force leaf
        if (currentDepth == maxDepth) {
            return node;
        }

        // Probability increases with depth (shallow nodes less likely to create
        // children)
        double prob = (double) currentDepth / maxDepth * 2; // e.g., 1/4, 2/4, 3/4 for maxDepth=4

        // Decide left child
        if (rand.nextDouble() < prob) {
            node.left = generateRandomNode(currentDepth + 1, maxDepth);
        }

        // Decide right child
        if (rand.nextDouble() < prob) {
            node.right = generateRandomNode(currentDepth + 1, maxDepth);
        }

        return node;
    }

    // ---------- traversal / printing methods (unchanged) ----------
    public void printPreorder() {
        System.out.print("preorder:");
        printPreorder(overallRoot);
        System.out.println();
    }

    private void printPreorder(IntTreeNode root) {
        if (root != null) {
            System.out.print(" " + root.data);
            printPreorder(root.left);
            printPreorder(root.right);
        }
    }

    public void printInorder() {
        System.out.print("inorder:");
        printInorder(overallRoot);
        System.out.println();
    }

    public void add(IntTree other) {

        overallRoot = add(overallRoot, other.overallRoot);
    }

    private IntTreeNode add(IntTreeNode root1, IntTreeNode root2) {

        if (root1 == null)
            return root2;
        if (root2 == null)
            return root1;

        IntTreeNode node = new IntTreeNode(root1.data + root2.data,
                add(root1.left, root2.left), add(root1.right, root2.right));

        return node;
    }

    private void printInorder(IntTreeNode root) {
        if (root != null) {
            printInorder(root.left);
            System.out.print(" " + root.data);
            printInorder(root.right);
        }
    }

    public void printPostorder() {
        System.out.print("postorder:");
        printPostorder(overallRoot);
        System.out.println();
    }

    private void printPostorder(IntTreeNode root) {
        if (root != null) {
            printPostorder(root.left);
            printPostorder(root.right);
            System.out.print(" " + root.data);
        }
    }

    public void printSideways() {
        printSideways(overallRoot, 0);
    }

    private void printSideways(IntTreeNode root, int level) {
        if (root != null) {
            printSideways(root.right, level + 1);
            for (int i = 0; i < level; i++) {
                System.out.print("    ");
            }
            System.out.println(root.data);
            printSideways(root.left, level + 1);
        }
    }

    static public class IntTreeNode {
        public int data;
        public IntTreeNode left;
        public IntTreeNode right;

        // constructs a leaf node with given data
        public IntTreeNode(int data) {
            this(data, null, null);
        }

        // constructs a branch node with given data, left subtree,
        // right subtree
        public IntTreeNode(int data, IntTreeNode left,
                IntTreeNode right) {
            this.data = data;
            this.left = left;
            this.right = right;
        }
    }

    // ---------- original mystery method ----------
    public void mystery(int n) {
        overallRoot = mystery(overallRoot, n);
    }

    private IntTreeNode mystery(IntTreeNode root, int n) {
        if (root != null) {
            root.left = mystery(root.left, n);
            root.right = mystery(root.right, n);
            if (root.left != null || root.right != null || root.data > n) {
                return root;
            }
        }
        return null;
    }

    // ---------- demonstration ----------
    public static void main(String[] args) {
        IntTree tree = new IntTree(0); // starts empty (sequential tree of 0 nodes)
        // Use the random generator now (replaces overallRoot)
        System.out.println("\nRandomly generated tree (max depth 4):");
        tree.generateRandomTree(4);
        tree.printSideways();

    }
}
