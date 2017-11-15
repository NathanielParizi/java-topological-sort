import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Queue;

public class TopologicalSort {
    // Each input pair is [course, prerequisite]. Course IDs start at zero.
    static Optional<List<Integer>> courseOrder(int courseCount, int[][] prerequisites) {
        List<List<Integer>> dependents = new ArrayList<>(courseCount);
        int[] remaining = new int[courseCount];
        for (int i = 0; i < courseCount; i++) {
            dependents.add(new ArrayList<>());
        }
        for (int[] pair : prerequisites) {
            int course = pair[0];
            int prerequisite = pair[1];
            dependents.get(prerequisite).add(course);
            remaining[course]++;
        }

        Queue<Integer> ready = new ArrayDeque<>();
        for (int course = 0; course < courseCount; course++) {
            if (remaining[course] == 0) ready.add(course);
        }

        List<Integer> order = new ArrayList<>(courseCount);
        while (!ready.isEmpty()) {
            int course = ready.remove();
            order.add(course);
            for (int next : dependents.get(course)) {
                if (--remaining[next] == 0) ready.add(next);
            }
        }
        return order.size() == courseCount ? Optional.of(order) : Optional.empty();
    }

    public static void main(String[] args) {
        int[][] prerequisites = {{1, 0}, {2, 0}, {3, 1}, {3, 2}};
        System.out.println(courseOrder(4, prerequisites).get());
        int[][] cycle = {{1, 0}, {0, 1}};
        System.out.println(courseOrder(2, cycle).isPresent());
    }
}
