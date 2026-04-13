import java.util.*;
import java.io.*;

// Rehan Shah
// 12/04/2025
// CSE 123
// C3
// TA: Adain Suin

/**
 * This class manages a sorted collection of Stock objects.
 * It allows adding, removing, and checking for the existence of stocks,
 * as well as saving and loading the collection to and from a file.
 */
public class CollectionManager {
    private StockNode overallRoot;

    /**
     * Constructs a new, empty CollectionManager.
     */
    public CollectionManager() {
    }

    /**
     * Constructs a new CollectionManager and initializes it with stocks read from a
     * Scanner. The input is expected to be in a pre-order traversal format.
     *
     * Each node in the tree is represented by:
     * 1. An integer (0, 1, 2, or 3) indicating the node's children:
     * - 0: no children
     * - 1: left child only
     * - 2: right child only
     * - 3: both left and right children
     *
     * 2. Stock data formatted as: "Name (SYMBOL): $Price", with the price shown to
     * two decimal places. Example: "2 Microsoft (MSFT): $300.00"
     *
     * The nodes together are expected to form a binary search tree.
     *
     * @param input the Scanner to read stock data from
     */
    public CollectionManager(Scanner input) {
        overallRoot = parse(input);
    }

    /**
     * Recursively parses a tree of stocks from the given scanner.
     * This method reads an integer code to determine the structure of the subtree
     * (no children, left only, right only, or both) and then recursively calls
     * itself to build those subtrees.
     * 
     * @param input The scanner to read the tree data from.
     * @return The root StockNode of the parsed subtree, or null if the scanner is
     *         empty.
     */
    private StockNode parse(Scanner input) {
        if (input.hasNext()) {
            int nodesBelow = input.nextInt();
            Stock stock = Stock.parse(input);
            return new StockNode(stock,
                    nodesBelow == 1 || nodesBelow == 3 ? parse(input) : null,
                    nodesBelow == 2 || nodesBelow == 3 ? parse(input) : null);
        }

        return null;
    }

    /**
     * Adds a stock to the collectio
     * 
     * @param stock The Stock object to add.
     * @throws IllegalArgumentException if a stock with the same properties is
     *                                  already in the tree.
     */
    public void add(Stock stock) {
        overallRoot = add(stock, overallRoot);
    }

    /**
     * A recursive helper method to add a stock to a subtree.
     * It traverses the tree to find the correct insertion point. After the
     * insertion,
     * it returns the root of the subtree it was originally passed. This pattern
     * ensures
     * that the parent node's link to this subtree is correctly maintained.
     * 
     * @param stock The stock to add to the tree.
     * @param root  The root of the current subtree/tree being considered.
     * @return The root of the subtree that was passed in.
     */
    private StockNode add(Stock stock, StockNode root) {
        if (root == null) {
            return new StockNode(stock);
        }

        if (stock.equals(root.item)) {
            throw new IllegalArgumentException("Item already in the tree");
        }

        if (root.item.compareTo(stock) > 0) {
            root.left = add(stock, root.left);
            return root;
        }

        if (root.item.compareTo(stock) < 0) {
            root.right = add(stock, root.right);
            return root;
        }

        return root;
    }

    /**
     * Checks if a stock is in the collection.
     * 
     * @param stock The Stock object to check for.
     * @return A boolean, true if the stock is in the collection, false otherwise or
     *         input is null.
     */
    public boolean contains(Stock stock) {
        return contains(stock, overallRoot);
    }

    /**
     * A recursive helper method to find if a stock exists in the tree.
     * It performs a binary search, traversing left or right down the tree
     * based on the comparison of the target stock and the current node's stock.
     * 
     * @param stock The stock to search for.
     * @param root  The root of the current subtree being searched.
     * @return true if the stock is found, false otherwise.
     */
    private boolean contains(Stock stock, StockNode root) {
        if (root == null)
            return false;

        if (stock.compareTo(root.item) > 0)
            return contains(stock, root.right);

        if (stock.compareTo(root.item) < 0)
            return contains(stock, root.left);

        return true;
    }

    @Override
    /**
     * Returns a string representation of the entire collection. All stocks are
     * listed in ascending order, with each stock rendered using its toString method
     * method on a separate line.
     *
     * @return a string containing all stocks in the collection, one per line
     */
    public String toString() {
        return toString(overallRoot);
    }

    /**
     * A recursive helper method to build a string representation of the tree.
     * It performs an in-order traversal of the tree to construct a string
     * of all stocks in sorted order (the order is defined by stock's compareTo
     * method).
     * 
     * @param root The root of the current subtree.
     * @return A string containing the string representations of all stocks in the
     *         subtree.
     */
    private String toString(StockNode root) {
        if (root != null) {
            String res = toString(root.left);
            res += root.item.toString() + "\n";
            res += toString(root.right);
            return res;
        }

        return "";
    }

    /**
     * Saves the current collection of stocks to the provided PrintStream using
     * a pre-order traversal format. Each node is written as:
     * 1. An integer (0, 1, 2, or 3) indicating the presence of child nodes:
     * - 0: No children
     * - 1: Left child only
     * - 2: Right child only
     * - 3: Both left and right children
     * 2. The stock data formatted as: "Name (SYMBOL): $Price", with the price
     * displayed to two decimal places.
     * This format matches the expected input for the Scanner-based constructor,
     * allowing the tree to be fully reconstructed when loaded.
     *
     * @param output the PrintStream to which the stock data will be written
     * @throws IllegalArgumentException if the provided PrintStream is null
     */
    public void save(PrintStream output) {
        if (output == null)
            throw new IllegalArgumentException();

        save(output, overallRoot);
    }

    /**
     * A recursive helper method to save the tree to a PrintStream.
     * It performs a pre-order traversal, writing an integer code for the node's
     * children structure followed by the stock's data for each node.
     * 
     * @param output The PrintStream to write the data to.
     * @param root   The root of the current subtree to save.
     */
    private void save(PrintStream output, StockNode root) {
        if (root != null) {
            int val = 0;

            if (root.left != null)
                val += 1;

            if (root.right != null)
                val += 2;
            output.println("" + val + " " + root.item);
            save(output, root.left);
            save(output, root.right);
        }
    }

    /**
     * Removes all stocks from the collection that have a price less than or equal
     * to the specified price.
     * 
     * @param price The double price threshold for removal.
     */
    public void remove(double price) {
        overallRoot = remove(overallRoot, price);
    }

    /**
     * A recursive helper method to remove nodes from the tree.
     * It traverses the tree, and for each node, if the stock price is greater than
     * the target price, it continues searching in the left subtree. If the price is
     * less than or equal, it effectively prunes the current node and its entire
     * left
     * subtree by returning the result of the recursive call on the right subtree.
     * 
     * @param root  The root of the current subtree.
     * @param price The price threshold for removal.
     * @return The root of the modified subtree.
     */
    private StockNode remove(StockNode root, double price) {
        if (root == null)
            return null;

        if (root.item.getPrice() > price) {
            root.left = remove(root.left, price);
            return root;
        }

        root.left = null;
        root = remove(root.right, price);
        return root;
    }

    /**
     * A private inner class representing a single node in the binary search tree.
     * Each node contains a Stock item and references to its left and right
     * children.
     */
    private static class StockNode {
        private final Stock item;
        private StockNode left;
        private StockNode right;

        /**
         * Constructs a StockNode with the given item and no children.
         * 
         * @param item The stock to be stored in this node.
         */
        public StockNode(Stock item) {
            this.item = item;
        }

        /**
         * Constructs a StockNode with the given item and child nodes.
         * 
         * @param item  The stock to be stored in this node.
         * @param left  The left child of this node.
         * @param right The right child of this node.
         */
        public StockNode(Stock item, StockNode left, StockNode right) {
            this.item = item;
            this.left = left;
            this.right = right;
        }
    }
}