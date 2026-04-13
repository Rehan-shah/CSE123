import java.util.*;

public class LinkedIntList {
    private ListNode front;

    /* TODO: */
    // implement takeSmallerFrom() below
    /*
     * 3 -> 5 -> 12
     * 2 -> 6 -> 10
     * 
     * Td = 3
     * Od = 2
     * 
     * temp = Td.next;
     * Td.next = Od.next;
     * Od.next = temp;
     * 
     * 
     * 
     */

    /*
     * 1 -> 2 -> 3
     * 
     */

    public void reverse() {
        this.front = reverse(this.front);
    }

    /*
     * 1 -> 2 -> 3 -> null
     * 1 -> 2 -> 3 -> 2 -> 3
     * 1 -> 2 -> null
     * 
     * 3 -> 2 -> 3
     * 1 -> 2 -> 1 -> 2
     * 
     */
    private ListNode reverse(ListNode curr) {
        if (curr == null || curr.next == null) {
            return curr;
        } else {
            ListNode evElse = reverse(curr.next);
            curr.next.next = curr;
            curr.next = null;
            return evElse;
        }
    }

    public void takeSmallerFrom(LinkedIntList other) {
        if (other == null) {
            throw new IllegalArgumentException();
        }

        if (other.front == null || this.front == null) {
            throw new IllegalArgumentException();
        }

        if (other.front.data < this.front.data) {
            ListNode temp = this.front;
            this.front = other.front;
            other.front = temp;

            temp = this.front.next;
            this.front.next = other.front.next;
            other.front.next = temp;
        }

        ListNode o = other.front;
        ListNode t = this.front;

        while (o != null && t != null) {
            if (o.data < t.data) {
                ListNode temp = t.next;
                t.next = o.next;
                o.next = temp;

                temp = t;
                t = o;
                o = temp;
            }

            o = o.next;
            t = t.next;
        }
    }

    // Constructs a list containing the given elements
    public LinkedIntList(int... elements) {
        if (elements.length > 0) {
            front = new ListNode(elements[0]);
            ListNode current = front;
            for (int i = 1; i < elements.length; i++) {
                current.next = new ListNode(elements[i]);
                current = current.next;
            }
        }
    }

    public LinkedIntList removeEvens() {
        LinkedIntList r = new LinkedIntList();

        if (front != null)

        {
            r.front = front;
            front = front.next;

            ListNode curr = front;
            ListNode curr2 = r.front;

            while (curr != null && curr.next != null) {
                ListNode temp = curr.next;
                curr.next = curr.next.next;
                curr2.next = temp;
                curr2 = curr2.next;

                curr = curr.next;
            }

            if (curr2 != null) {
                curr2.next = null;
            }

        }

        return r;

    }

    public void add(int value) {
        if (front == null) {
            front = new ListNode(value);
        } else {
            ListNode current = front;
            while (current.next != null) {
                current = current.next;
            }
            current.next = new ListNode(value);
        }
    }

    public String toString() {
        String res = "";
        ListNode curr = front;
        while (curr != null) {
            res += curr.data + " ";
            curr = curr.next;
        }
        return res;
    }

    private static class ListNode {
        public final int data;
        public ListNode next;

        public ListNode() {
            this(0, null);
        }

        public ListNode(int data) {
            this(data, null);
        }

        public ListNode(int data, ListNode next) {
            this.data = data;
            this.next = next;
        }
    }

    public static void printAll(ListNode x) {
        while (x != null) {
            System.out.print(x.data + "-> ");
            x = x.next;
        }
        System.out.println("/");
    }

    public void reverse3() {

        if (front != null && front.next != null && front.next.next != null) {

            ListNode t1 = front;
            front = front.next;
            ListNode t2 = front.next;

            t1.next = t2.next;
            t2.next = front;

            front.next = t1;
            front = t2;

            ListNode c = front.next.next;
            while (c.next != null && c.next.next != null && c.next.next.next != null) {

                t1 = c.next;
                c.next = c.next.next;
                t1.next = c.next.next.next;

                t2 = c.next;
                c.next = c.next.next;
                t2.next = t1;
                c.next.next = t2;

                c = c.next.next.next;
            }

        }

    }

    public void b() {
        if (front != null && front.next != null) {
            ListNode c = front;

            while (c.next.next != null) {
                c = c.next;
            }
            ListNode t = c.next;
            c.next = null;
            t.next = front;
            front = t;
        }
    }

    public static void bro() {
        List<Integer> b = new ArrayList<>();
        System.out.println("hi " + b.size());
        brok(b);
        System.out.println("hi " + b.size());
    }

    public static void brok(List<Integer> n) {
        n.add(2);
    }

    public static void main(String[] args) {

        LinkedIntList bro = new LinkedIntList(1, 2, 3, 4);
        bro.reverse();
        printAll(bro.front);

    }
}
