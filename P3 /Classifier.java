// Rehan Shah
// 11/19/2025
// CSE 123
// P3
// TA: Aidan suen

import java.io.*;
import java.util.*;

/**
 * This class represents a classifier for text blocks. It can be trained on data
 * to build a model, which is then used to classify new text blocks. The
 * classifier can be constructed from a file representing a saved model or from
 * data in memory. It also provides functionality to save the learned model to a
 * file and calculate its accuracy.
 */
public class Classifier {

    private ClassifierNode overallRoot;

    /**
     * Behavior:
     * - Builds the classifier by reading its contents from the given Scanner.
     * Each feature is read in two lines:
     *
     * Feature: <feature name>
     * Threshold: <number>
     *
     * Each label is read on its own line. Each label matches the set of
     * feature thresholds that come before it. For example:
     *
     * Feature: here
     * Threshold: 0.12
     * Feature: for
     * Threshold: 0.16
     * ham
     *
     * Parameters:
     * - input: the Scanner to read from (must not be null)
     *
     * Exceptions:
     * - IllegalArgumentException: if input is null
     * - IllegalStateException: if the data cannot be read correctly
     */
    public Classifier(Scanner input) {
        if (input == null) {
            throw new IllegalArgumentException();
        }
        overallRoot = createTree(input);
        if (overallRoot == null) {
            throw new IllegalStateException();
        }
    }

    /**
     * Behavior:
     * - Recursively builds a decision tree by reading its pre-order structure from
     * a Scanner.
     * This is a helper method for the public constructor.
     * Returns:
     * - The root of the constructed subtree, or null if the input is exhausted.
     * Parameters:
     * - input: The Scanner to read the tree data from.
     */
    private ClassifierNode createTree(Scanner input) {
        if (!input.hasNextLine()) {
            return null;
        }
        String line = input.nextLine();
        if (line.startsWith("Feature: ")) {
            String feature = line.split(": ")[1];
            String thrLine = input.nextLine();
            double threshold = Double.parseDouble(thrLine.split(": ")[1]);
            ClassifierNode left = createTree(input);
            ClassifierNode right = createTree(input);
            return new ClassifierNode(feature, threshold, left, right);
        } else {
            return new ClassifierNode(line, null);
        }
    }

    /*
     * Behavior:
     * - Constructs a Classifier and trains it on the given data and labels.
     * Parameters:
     * - data: a list of TextBlock objects to train on.
     * - labels: a corresponding list of labels for the training data.
     * Exceptions:
     * - IllegalArgumentException: if the data or labels are null, empty, or of
     * different sizes.
     */
    public Classifier(List<TextBlock> data, List<String> labels) {
        if (data == null || labels == null ||
                data.isEmpty() || labels.isEmpty() ||
                data.size() != labels.size()) {
            throw new IllegalArgumentException();
        }

        overallRoot = new ClassifierNode(labels.get(0), data.get(0));
        train(data, labels, 1);
    }

    /**
     * Behavior:
     * - Recursively trains the classifier by inserting data points from the given
     * index
     * onwards. This is a helper method for the training constructor.
     * Parameters:
     * - data: The list of all TextBlock examples.
     * - labels: The list of corresponding labels.
     * - idx: The index of the current example to process.
     */
    private void train(List<TextBlock> data, List<String> labels, int idx) {
        if (idx >= data.size())
            return;
        TextBlock prevExample = data.get(idx - 1);
        overallRoot = insert(overallRoot, data.get(idx), labels.get(idx), prevExample);
        train(data, labels, idx + 1);
    }

    /**
     * Behavior:
     * - Recursively inserts a new example into the decision tree. If it reaches a
     * leaf node
     * with a different label, it replaces the leaf with a new feature node that
     * splits
     * the two examples.
     * Returns:
     * - The root of the modified subtree.
     * Parameters:
     * - node: The current node in the traversal.
     * - example: The new TextBlock example to insert.
     * - label: The label for the new example.
     * - prevExample: The previous example used for comparison when creating a new
     * split.
     */
    private ClassifierNode insert(ClassifierNode node, TextBlock example, String label,
            TextBlock prevExample) {
        if (node == null) {
            return new ClassifierNode(label, example);
        }

        if (node.left == null && node.right == null) {
            if (label.equals(node.label)) {
                return node;
            }

            TextBlock stored = node.firstExample != null ? node.firstExample : prevExample;
            String word = example.findBiggestDifference(stored);
            double threshold = midpoint(example.get(word), stored.get(word));
            double curVal = example.get(word);

            ClassifierNode newLeafForCurrent = new ClassifierNode(label, example);
            ClassifierNode newLeafForStored = new ClassifierNode(node.label, stored);

            if (curVal < threshold) {
                return new ClassifierNode(word, threshold, newLeafForCurrent, newLeafForStored);
            } else {
                return new ClassifierNode(word, threshold, newLeafForStored, newLeafForCurrent);
            }
        }

        double val = example.get(node.word);
        if (val < node.threshold) {
            node.left = insert(node.left, example, label, prevExample);
        } else {
            node.right = insert(node.right, example, label, prevExample);
        }
        return node;
    }

    /**
     * Behavior:
     * - Classifies a given TextBlock and returns the predicted label.
     * Parameters:
     * - input: the TextBlock to classify.
     * Returns:
     * - String: the predicted label for the input TextBlock.
     * Exceptions:
     * - IllegalArgumentException: if the input is null.
     */
    public String classify(TextBlock input) {
        if (input == null) {
            throw new IllegalArgumentException();
        }
        ClassifierNode leaf = classify(input, overallRoot);
        return leaf.label;
    }

    /**
     * Behavior:
     * - Recursively traverses the tree to find the leaf node corresponding to the
     * given input.
     * This is a helper method for the public classify method.
     * Returns:
     * - The leaf ClassifierNode that the input is sorted into.
     * Parameters:
     * - input: The TextBlock to classify.
     * - node: The current node in the traversal.
     */
    private ClassifierNode classify(TextBlock input, ClassifierNode node) {
        if (node == null)
            return null;
        if (node.left == null && node.right == null)
            return node;
        double val = input.get(node.word);
        if (val < node.threshold)
            return classify(input, node.left);
        return classify(input, node.right);
    }

    /**
     * Behavior:
     * - Writes the contents of the classifier to the given PrintStream.
     * - output: The PrintStream to write the model's data to.
     * Each feature is printed in two lines:
     *
     * Feature: <feature name>
     * Threshold: <number>
     *
     * After all features are printed, each label in the classifier
     * is printed on its own line. Each label matches the set of
     * feature thresholds that lead to that result. For example:
     *
     * Feature: here
     * Threshold: 0.12
     * Feature: for
     * Threshold: 0.16
     * ham
     * 
     * Exceptions:
     * - IllegalArgumentException: if the provided PrintStream is null.
     */
    public void save(PrintStream output) {
        if (output == null) {
            throw new IllegalArgumentException();
        }
        save(output, overallRoot);
    }

    /**
     * Behavior:
     * - Recursively traverses the tree in pre-order and prints its structure to the
     * given PrintStream. This is a helper method for the public save method.
     * Parameters:
     * - output: The PrintStream to write to.
     * - root: The current node in the traversal.
     */
    private void save(PrintStream output, ClassifierNode root) {
        if (root == null)
            return;
        if (root.left != null || root.right != null) {
            output.println("Feature: " + root.word);
            output.println("Threshold: " + root.threshold);
            save(output, root.left);
            save(output, root.right);
        } else {
            output.println(root.label);
        }
    }

    /**
     * This private inner class represents a node in the decision tree. A node can
     * either be a
     * feature node (an internal node that splits based on a word's frequency) or a
     * leaf
     * node (which holds a final classification label).
     */
    private static class ClassifierNode {
        public final String word;
        public final double threshold;
        public final String label;
        public TextBlock firstExample;
        public ClassifierNode left;
        public ClassifierNode right;

        /**
         * Constructor for a leaf node.
         */
        public ClassifierNode(String label, TextBlock firstExample) {
            this.word = null;
            this.threshold = 0.0;
            this.label = label;
            this.firstExample = firstExample;
            this.left = null;
            this.right = null;
        }

        /**
         * Constructor for a feature (internal) node.
         */
        public ClassifierNode(String word, double threshold, ClassifierNode left,
                ClassifierNode right) {
            this.word = word;
            this.threshold = threshold;
            this.left = left;
            this.right = right;
            this.label = null;
            this.firstExample = null;
        }
    }

    ////////////////////////////////////////////////////////////////////
    // PROVIDED METHODS - **DO NOT MODIFY ANYTHING BELOW THIS LINE!** //
    ////////////////////////////////////////////////////////////////////

    // Helper method to calculate the midpoint of two provided doubles.
    private static double midpoint(double one, double two) {
        return Math.min(one, two) + (Math.abs(one - two) / 2.0);
    }

    // Behavior: Calculates the accuracy of this model on provided Lists of
    // testing 'data' and corresponding 'labels'. The label for a
    // datapoint at an index within 'data' should be found at the
    // same index within 'labels'.
    // Exceptions: IllegalArgumentException if the number of datapoints doesn't
    // match the number
    // of provided labels
    // Returns: a map storing the classification accuracy for each of the
    // encountered labels when
    // classifying
    // Parameters: data - the list of TextBlock objects to classify. Should be
    // non-null.
    // labels - the list of expected labels for each TextBlock object.
    // Should be non-null.
    public Map<String, Double> calculateAccuracy(List<TextBlock> data, List<String> labels) {
        // Check to make sure the lists have the same size (each datapoint has an
        // expected label)
        if (data.size() != labels.size()) {
            throw new IllegalArgumentException(
                    String.format("Length of provided data [%d] " +
                            "doesn't match provided labels [%d]",
                            data.size(), labels.size()));
        }

        // Create our total and correct maps for average calculation
        Map<String, Integer> labelToTotal = new HashMap<>();
        Map<String, Double> labelToCorrect = new HashMap<>();
        labelToTotal.put("Overall", 0);
        labelToCorrect.put("Overall", 0.0);

        for (int i = 0; i < data.size(); i++) {
            String result = classify(data.get(i));
            String label = labels.get(i);

            // Increment totals depending on resultant label
            labelToTotal.put(label, labelToTotal.getOrDefault(label, 0) + 1);
            labelToTotal.put("Overall", labelToTotal.get("Overall") + 1);
            if (result.equals(label)) {
                labelToCorrect.put(result, labelToCorrect.getOrDefault(result,
                        0.0) + 1);

                labelToCorrect.put("Overall", labelToCorrect.get("Overall") + 1);
            }
        }

        // Turn totals into accuracy percentage
        for (String label : labelToCorrect.keySet()) {
            labelToCorrect.put(label, labelToCorrect.get(label) / labelToTotal.get(label));
        }

        return labelToCorrect;
    }
}