import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class Testing {

    private List<Region> sites = new ArrayList<>(List.of(
            new Region("Foo", 100, 2000),
            new Region("Bar", 200, 4000),
            new Region("Baz", 50, 500),
            new Region("Qux", 150, 500)));

    @Test
    @DisplayName("Allocates All the resources")
    public void firstTestCase() {
        assertEquals(Client.allocateRelief(7000, sites).getRegions(), new HashSet<>(sites));
    }

    @Test
    @DisplayName("Allocates no resources")
    public void secondTestCase() {
        assertEquals(Client.allocateRelief(250, sites).getRegions(), new HashSet<>());

    }

    @Test
    @DisplayName("Allocates some resources")
    public void thirdTestCase() {
        assertEquals(Client.allocateRelief(2700, sites).getRegions(), new HashSet<>(List.of(
                new Region("Foo", 100, 2000),
                new Region("Qux", 150, 500))));
    }
}
