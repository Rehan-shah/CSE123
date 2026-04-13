import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SubsetSum {
    public static void main(String[] args) {
        ArrayList<Integer> n = new ArrayList<Integer>();
        n.add(1);
        n.add(2);
        n.add(3);
        n.add(4);
        n.add(5);

        System.out.println(subsetSum(n, 6));

    }

    public static Set<Integer> subsetSum(List<Integer> options, int n) {
        if (n <= 0)
            throw new IllegalArgumentException();
        return subsetSum(options, n, new HashSet<>(), 0, ,new HashSet<>());

    }

    private static Set<Integer> subsetSum(List<Integer> o, int target, Set<Integer> current,
            int index, int currentSum, Set<Integer> best) {
        for (int i = index; i < o.size(); i++) {
            int val = o.get(i);
            current.add(val);
            int newSum = currentSum + val;

            if (newSum == target) {
                if (best == null || best.isEmpty() || current.size() < best.size()) {
                    best = new HashSet<>(current);
                }
            } else if (newSum < target) {
                Set<Integer> candidate = subsetSum(o, target, new HashSet<>(current), i + 1, newSum, best);
                if (candidate != null && (!candidate.isEmpty()) &&
                        (best == null || best.isEmpty() || candidate.size() < best.size())) {
                    best = new HashSet<>(candidate);
                }
            }

            current.remove(val);
        }
        return best == null ? new HashSet<>() : best;
    }

}