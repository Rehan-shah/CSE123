import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Testing {

    @Test
    public void testWinCondition() {
        ConnectFour g = new ConnectFour();

        g.makeMove("1"); // P1
        g.makeMove("7"); // P2
        g.makeMove("2"); // P1
        g.makeMove("7"); // P2
        g.makeMove("3"); // P1
        g.makeMove("7"); // P2
        g.makeMove("4"); // P1

        assertEquals(1, g.getWinner(), "Player 1 should be the winner after a horizontal four-in-a-row.");
    }

    @Test
    public void testIllegalMove() {
        ConnectFour g = new ConnectFour();

        assertThrows(IllegalArgumentException.class, () -> g.makeMove("8"));
    }
}