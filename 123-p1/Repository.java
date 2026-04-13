// Rehan Shah 
// 10/22/2025
// CSE 123 
// P1: Mini-Git
// TA: Aidan Suen

import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Represents a repository of commits.
 *
 * A repository maintains a chronologically ordered history of commits.
 * It supports operations for adding new commits, querying commit history,
 * checking for specific commit identifiers, removing commits,
 * and synchronizing with another repository.
 */
public class Repository {

    private Commit head;
    private String name;

    /**
     * Constructs a new, empty Repository with the given name.
     * 
     * @param name The name for this repository.
     * @throws IllegalArgumentException if the given name is null or empty.
     */
    public Repository(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.name = name;
    }

    /**
     * Returns the unique identifier of the head commit.
     * 
     * @return The ID of the head commit, or null if the repository is empty.
     */
    public String getRepoHead() {
        if (head == null) {
            return null;
        }
        return head.id;
    }

    /**
     * Calculates and returns the total number of commits in the repository.
     * 
     * @return The number of commits in the repository's history.
     */
    public int getRepoSize() {
        int size = 0;
        Commit current = head;
        while (current != null) {
            size++;
            current = current.past;
        }
        return size;
    }

    /**
     * Returns a string representation of the repository in the following format:
     * <name> - Current head: <head>
     * <head> should be the string representation of the current head commit.
     * If there are no commits in this repository, instead return:
     * <name> - No commits
     *
     * @return A string describing the repository's current state.
     */
    public String toString() {
        if (head == null) {
            return name + " - No commits";
        }
        return name + " - Current head: " + head;
    }

    /**
     * Checks if a commit with the specified ID exists in the repository's history.
     * 
     * @param targetId The unique ID of the commit to search for.
     * @return true if a commit with the given ID is found, false otherwise.
     * @throws IllegalArgumentException if targetId is null.
     */
    public boolean contains(String targetId) {
        if (targetId == null) {
            throw new IllegalArgumentException();
        }
        Commit current = head;
        while (current != null) {
            if (current.id.equals(targetId)) {
                return true;
            }
            current = current.past;
        }
        return false;
    }

    /**
     * Generates a string containing the history of the last 'n' commits.
     * Each commit is represented on a new line, starting with the most recent.
     * If n is greater than the number of commits in the repository, the entire
     * history is returned. If the repository is empty, this method returns an
     * empty string.
     * 
     * @param n The number of commits to include in the history.
     * @return A string representing the commit history.
     * @throws IllegalArgumentException if n is less than or equal to 0.
     */
    public String getHistory(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException();
        }

        Commit current = head;
        String result = "";
        boolean first = true;

        while (current != null && n > 0) {
            if (!first) {
                result += "\n";
            }
            result += current.toString();
            first = false;

            current = current.past;
            n--;
        }

        return result;
    }

    /**
     * Creates a new commit with the given message and assigns it as the current
     * commit (head) of the repository.
     * 
     * @param message The message for the new commit.
     * @return The unique ID of the newly created commit.
     * @throws IllegalArgumentException if the message is null.
     */
    public String commit(String message) {
        if (message == null) {
            throw new IllegalArgumentException();
        }
        head = new Commit(message, head);
        return head.id;
    }

    /**
     * Removes the commit with the specified ID from the repository history.
     * If the removed commit is the current head, the head is updated to the
     * previous commit.
     * 
     * @param targetId The ID of the commit to remove.
     * @return true if the commit was found and removed, false otherwise.
     * @throws IllegalArgumentException if targetId is null.
     */
    public boolean drop(String targetId) {
        if (targetId == null) {
            throw new IllegalArgumentException("targetId is null");
        }

        if (head == null) {
            return false;
        }

        if (targetId.equals(head.id)) {
            head = head.past;
            return true;
        }

        Commit curr = head;
        while (curr.past != null) {
            if (targetId.equals(curr.past.id)) {
                curr.past = curr.past.past;
                return true;
            }
            curr = curr.past;
        }

        return false;
    }

    /**
     * Merges commit history from another repository into this one. The commits
     * are interleaved based on their timestamps to create a single, sorted history
     * (most recent first). After synchronization, the other repository will be
     * empty.
     * 
     * @param other The repository to merge commits from.
     * @throws IllegalArgumentException if the other repository is null.
     */
    public void synchronize(Repository other) {
        // Empty and exceptions
        if (other == null) {
            throw new IllegalArgumentException();
        }

        if (this.head == null) {
            this.head = other.head;
            other.head = null;
        }

        // front
        Commit currentOtherCommit = other.head;
        while (currentOtherCommit != null && currentOtherCommit.timeStamp > this.head.timeStamp) {
            Commit tempCommit = currentOtherCommit;
            currentOtherCommit = currentOtherCommit.past;
            tempCommit.past = this.head;
            this.head = tempCommit;

        }

        // middle and end
        Commit currentThisCommit = this.head;
        while (currentOtherCommit != null && currentThisCommit != null) {
            if (safeVal(currentThisCommit.past) < currentOtherCommit.timeStamp) {
                Commit tempCommit = currentThisCommit.past;
                currentThisCommit.past = currentOtherCommit;
                currentOtherCommit = currentOtherCommit.past;
                currentThisCommit.past.past = tempCommit;
            }
            currentThisCommit = currentThisCommit.past;
        }
        other.head = null;
    }

    /**
     * A helper method to safely retrieve the timestamp from a Commit object,
     * handling the case where the object might be null.
     * 
     * @param object The commit to get the timestamp from.
     * @return The timestamp of the commit, or 0 if the commit is null.
     */
    private long safeVal(Commit object) {
        if (object == null)
            return 0;
        return object.timeStamp;
    }

    /**
     * DO NOT MODIFY
     * A class that represents a single commit in the repository.
     * Commits are characterized by an identifier, a commit message,
     * and the time that the commit was made. A commit also stores
     * a reference to the immediately previous commit if it exists.
     *
     * Staff Note: You may notice that the comments in this
     * class openly mention the fields of the class. This is fine
     * because the fields of the Commit class are public. In general,
     * be careful about revealing implementation details!
     */
    public static class Commit {

        private static int currentCommitID;

        /**
         * The time, in milliseconds, at which this commit was created.
         */
        public final long timeStamp;

        /**
         * A unique identifier for this commit.
         */
        public final String id;

        /**
         * A message describing the changes made in this commit.
         */
        public final String message;

        /**
         * A reference to the previous commit, if it exists. Otherwise, null.
         */
        public Commit past;

        /**
         * Constructs a commit object. The unique identifier and timestamp
         * are automatically generated.
         *
         * @param message A message describing the changes made in this commit. Should
         *                be non-null.
         * @param past    A reference to the commit made immediately before this
         *                commit.
         */
        public Commit(String message, Commit past) {
            this.id = "" + currentCommitID++;
            this.message = message;
            this.timeStamp = System.currentTimeMillis();
            this.past = past;
        }

        /**
         * Constructs a commit object with no previous commit. The unique
         * identifier and timestamp are automatically generated.
         *
         * @param message A message describing the changes made in this commit. Should
         *                be non-null.
         */
        public Commit(String message) {
            this(message, null);
        }

        /**
         * Returns a string representation of this commit. The string
         * representation consists of this commit's unique identifier,
         * timestamp, and message, in the following form:
         * "[identifier] at [timestamp]: [message]"
         * 
         * @return The string representation of this collection.
         */
        @Override
        public String toString() {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd 'at' HH:mm:ss z");
            Date date = new Date(timeStamp);
            return id + " at " + formatter.format(date) + ": " + message;
        }

        /**
         * Resets the IDs of the commit nodes such that they reset to 0.
         * Primarily for testing purposes.
         */
        public static void resetIds() {
            Commit.currentCommitID = 0;
        }
    }
}