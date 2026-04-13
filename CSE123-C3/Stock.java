import java.util.*;

// Rehan Shah
// 12/07/2025
// CSE 123
// C3
// TA: Aidan suen

/**
 * This class represents a stock with a name, symbol, and price.
 * It provides methods to get the price, compare stocks, and format the stock
 * information as a string.
 */
public class Stock implements Comparable<Stock> {
    private String symbol;
    private String name;
    private double price;

    /**
     * Constructs a new Stock object.
     *
     * @param name   The String name of the stock. Must not contain spaces.
     * @param symbol The String ticker symbol of the stock.
     * @param price  The price of the stock in a double.
     *
     * @throws IllegalArgumentException if the name contains any spaces.
     */
    public Stock(String name, String symbol, double price) {
        if (name.contains(" "))
            throw new IllegalArgumentException();

        this.name = name;
        this.symbol = symbol;
        this.price = price;
    }

    /**
     * Returns a string representation of this stock.
     *
     * @return a formatted string in the form:
     *         "name (symbol): $price", where price is shown with two decimal
     *         places.
     */
    public String toString() {
        return String.format("%s (%s): $%.2f", name, symbol, price);
    }

    /**
     * Gets the price of the stock.
     * 
     * @return the current stock price as a double.
     */
    public double getPrice() {
        return this.price;
    }

    /**
     * Checks if this stock is equal to another object.
     * The method first verifies if the other object is an instance of Stock.
     * If it is, it proceeds to check for equality by comparing their field values
     * (name, symbol, and price).
     * This is a value-based equality check, not a memory location check.
     * 
     * @param obj The Object to compare to.
     * @return A boolean, true if the object is a Stock and has the same field
     *         values, false otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (null == obj || !(obj instanceof Stock))
            return false;

        Stock other = (Stock) obj;

        return other.symbol.equals(this.symbol)
                && other.name.equals(this.name)
                && other.price == this.price;
    }

    /**
     * Computes the hash code for the stock.
     * 
     * @return An int representing the hash code.
     */
    @Override
    public int hashCode() {
        return symbol.hashCode() + name.hashCode() + (int) price;
    }

    /**
     * Compares this stock to another stock to determine their relative order.
     * The comparison is performed in this order:
     * 1. Price (lower prices come first)
     * 2. Symbol (alphabetical order)
     * 3. Name (alphabetical order)
     * Each next comparison is only used if all previous fields are equal.
     *
     * @param other The Stock object to compare to.
     * @return A negative integer if this stock should come before the other stock
     *         based on the comparison rules (for example, it has a lower price; or
     *         if prices are equal, its symbol comes earlier alphabetically; etc.).
     *         Returns zero if all compared fields are equal.
     *         Returns a positive integer if this stock should come after the other
     *         stock based on those same rules.
     *
     * @throws IllegalArgumentException if the other stock is null.
     */
    @Override
    public int compareTo(Stock other) {
        if (other == null)
            throw new IllegalArgumentException();

        if (this.price != other.price) {
            return Double.compare(this.price, other.price);
        }

        if (!this.symbol.equals(other.symbol))
            return this.symbol.compareTo(other.symbol);

        return this.name.compareTo(other.name);
    }

    /**
     * Parses a stock from a Scanner.
     * The method expects the input to be in the format: "Name (SYMBOL): $Price
     * (with 2 decimal places)"
     * For example: "Microsoft (MSFT): $300.00"
     * 
     * @param input The Scanner to read from, which should be positioned at the
     *              beginning of a stock entry.
     * @return A new Stock object created from the parsed data.
     * @throws IllegalArgumentException if the input scanner is null.
     */
    public static Stock parse(Scanner input) {
        if (input == null) {
            throw new IllegalArgumentException();
        }

        String name = input.next();
        String symbol = input.next()
                .replace("(", "")
                .replace(")", "")
                .replace(":", "");
        double price = Double.parseDouble(input.next().replace("$", ""));
        return new Stock(name, symbol, price);
    }
}