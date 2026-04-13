import java.util.*;

// A client class for creating scenarios (list of regions) and allocating relief to said regions.
public class Client {
    private static final Random RAND = new Random();

    public static void main(String[] args) throws Exception {
        // List<Region> scenario = createRandomScenario(10, 10, 100, 1000, 100000);
        List<Region> scenario = createSimpleScenario();
        System.out.println(scenario);

        double budget = 2000;
        Allocation allocation = allocateRelief(budget, scenario);
        printResult(allocation, budget);
    }

    /**
     * Finds the best allocation (a set of regions from the given list) for the
     * available budget.
     * The goal is to help as many people as possible without exceeding the budget.
     * If two allocations help the same number of people, the one with the lower
     * total cost is chosen.
     * If both the number of people helped and the cost are the same, any allocation
     * may be returned.
     *
     * @param budget The total available budget.
     * @param sites  The list of regions to consider.
     * @param soFar  The current allocation (a set of regions from the given list).
     * @return The best allocation under the budget.
     * @throws IllegalArgumentException if sites is null.
     */
    public static Allocation allocateRelief(double budget, List<Region> sites) {
        if (sites == null) {
            throw new IllegalArgumentException();
        }
        return allocateRelief(budget, sites, new Allocation());
    }

    /**
     * This method recursively finds the best allocation of relief to a list of
     * regions given a budget.
     * This method uses recursion to explore all possible combinations of regions to
     * allocate relief to.
     * It uses a backtracking approach to explore the search space.
     * 
     * @param budget The budget to allocate.
     * @param sites  The list of regions to allocate relief to.
     * @param soFar  The current allocation of relief.
     * @return The best allocation of relief.
     */
    private static Allocation allocateRelief(double budget, List<Region> sites, Allocation soFar) {

        if (budget == 0 || sites.isEmpty()) {
            return soFar;
        }

        Allocation bestSoFar = soFar;

        for (int i = 0; i < sites.size(); i++) {
            Region site = sites.get(i);
            sites.remove(i);
            if (budget - site.getCost() >= 0) {
                Allocation result = allocateRelief(budget - site.getCost(),
                        sites, soFar.withRegion(site));
                if (result.totalPeople() > bestSoFar.totalPeople() ||
                        result.totalPeople() == bestSoFar.totalPeople() &&
                                result.totalCost() < bestSoFar.totalCost()) {
                    bestSoFar = result;
                }
            }
            sites.add(i, site);
        }

        return bestSoFar;
    }

    ///////////////////////////////////////////////////////////////////////////
    // PROVIDED HELPER METHODS - **DO NOT MODIFY ANYTHING BELOW THIS LINE!** //
    ///////////////////////////////////////////////////////////////////////////

    /**
     * Prints each allocation in the provided set. Useful for getting a quick
     * overview
     * of all allocations currently in the system.
     * 
     * @param allocations Set of allocations to print
     */
    public static void printAllocations(Set<Allocation> allocations) {
        System.out.println("All Allocations:");
        for (Allocation a : allocations) {
            System.out.println("  " + a);
        }
    }

    /**
     * Prints details about a specific allocation result, including the total people
     * helped, total cost, and any leftover budget. Handy for checking if we're
     * within budget limits!
     * 
     * @param alloc  The allocation to print
     * @param budget The budget to compare against
     */
    public static void printResult(Allocation alloc, double budget) {
        System.out.println("Result: ");
        System.out.println("  " + alloc);
        System.out.println("  People helped: " + alloc.totalPeople());
        System.out.printf("  Cost: $%.2f\n", alloc.totalCost());
        System.out.printf("  Unused budget: $%.2f\n", (budget - alloc.totalCost()));
    }

    /**
     * Creates a scenario with numRegions regions by randomly choosing the
     * population
     * and cost of each region.
     * 
     * @param numRegions Number of regions to create
     * @param minPop     Minimum population per region
     * @param maxPop     Maximum population per region
     * @param minCostPer Minimum cost per person
     * @param maxCostPer Maximum cost per person
     * @return A list of randomly generated regions
     */
    public static List<Region> createRandomScenario(int numRegions, int minPop, int maxPop,
            double minCostPer, double maxCostPer) {
        List<Region> result = new ArrayList<>();

        for (int i = 0; i < numRegions; i++) {
            int pop = RAND.nextInt(maxPop - minPop + 1) + minPop;
            double cost = (RAND.nextDouble(maxCostPer - minCostPer) + minCostPer) * pop;
            result.add(new Region("Region #" + i, pop, round2(cost)));
        }

        return result;
    }

    /**
     * Manually creates a simple list of regions to represent a known scenario.
     * 
     * @return A simple list of regions
     */
    public static List<Region> createSimpleScenario() {
        List<Region> result = new ArrayList<>();

        result.add(new Region("Region #1", 50, 500));
        result.add(new Region("Region #2", 100, 700));
        result.add(new Region("Region #3", 60, 1000));
        result.add(new Region("Region #4", 20, 1000));
        result.add(new Region("Region #5", 200, 900));

        return result;
    }

    /**
     * Rounds a number to two decimal places.
     * 
     * @param num The number to round
     * @return The number rounded to two decimal places
     */
    private static double round2(double num) {
        return Math.round(num * 100) / 100.0;
    }
}
