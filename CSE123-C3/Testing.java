import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.Scanner;
import org.junit.Test;

public class Testing {

    private CollectionManager createManagerFromFile(String filename) throws FileNotFoundException {
        Scanner scanner = new Scanner(new File(filename));
        return new CollectionManager(scanner);
    }

    @Test
    public void testDefaultConstructor() {
        CollectionManager cm = new CollectionManager();
        assertNotNull("Default constructor returned null.", cm);
        assertEquals("Default constructor should create an empty collection.", "", cm.toString());
    }

    @Test
    public void testScannerConstructor() throws FileNotFoundException {
        CollectionManager cm = createManagerFromFile("./input1.txt");
        String expected = "WALMART (WALL): $30.10\n" +
                "APPLE (APPL): $44.20\n" +
                "INTEL (INTL): $48.20\n" +
                "GOOGLE (GOGL): $50.20\n" +
                "NVIDIA (NVDA): $100.00\n" +
                "TARGET (TARG): $120.00\n";
        assertEquals("Scanner constructor did not build the collection correctly.", expected, cm.toString());
    }

    @Test
    public void testAdd() throws FileNotFoundException {
        CollectionManager cm = createManagerFromFile("input3.txt");
        cm.add(new Stock("NEW", "NEW", 10.50));
        String expectedAfterAdd = "BETA (MINI): $10.20\n" +
                "BETA-B (BETA): $10.20\n" +
                "NEW (NEW): $10.50\n" +
                "ALPHA (ALPH): $11.10\n";
        assertEquals("Add method did not insert the new item in sorted order.",
                expectedAfterAdd, cm.toString());
    }

    @Test
    public void testContains() throws FileNotFoundException {
        CollectionManager cm = createManagerFromFile("input2.txt");
        assertTrue("contains() returned false for an existing stock.",
                cm.contains(new Stock("MICROSOFT", "MSFT", 320.99)));
        assertFalse("contains() returned true for a non-existing stock.",
                cm.contains(new Stock("NONEXISTENT", "NONE", 0.0)));
    }

    @Test
    public void testToString() throws FileNotFoundException {
        CollectionManager cm = createManagerFromFile("input1.txt");
        String expected = "WALMART (WALL): $30.10\n" +
                "APPLE (APPL): $44.20\n" +
                "INTEL (INTL): $48.20\n" +
                "GOOGLE (GOGL): $50.20\n" +
                "NVIDIA (NVDA): $100.00\n" +
                "TARGET (TARG): $120.00\n";
        assertEquals("toString() did not produce the correct formatted, in-order string.", expected, cm.toString());
    }

    @Test
    public void testSave() throws FileNotFoundException {
        CollectionManager cm = createManagerFromFile("input3.txt");
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);
        cm.save(ps);

        String originalContent = "";
        try (Scanner fileScanner = new Scanner(new File("input3.txt"))) {
            while (fileScanner.hasNextLine()) {
                originalContent += fileScanner.nextLine() + "\n";
            }
        }
        assertEquals("save() output does not match the original input file format.", originalContent, baos.toString());
    }

    @Test
    public void testRemove() throws FileNotFoundException {
        CollectionManager cm = createManagerFromFile("input2.txt");
        cm.remove(100.0);
        String expected = "NVIDIA (NVDA): $120.50\n" +
                "TARGET (TARG): $120.50\n" +
                "AMAZON (AMZN): $135.60\n" +
                "ORACLE (ORCL): $135.60\n" +
                "MICROSOFT (MSFT): $320.99\n" +
                "BERKSHIRE (BRK): $400.75\n";
        assertEquals("remove() did not produce the expected result.", expected, cm.toString());
    }
}