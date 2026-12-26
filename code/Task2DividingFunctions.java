/**
 * Task 2: Dividing recursive functions.
 * Implements all three dividing functions from the coursework
 * along with per-level and total operation counters to verify recursion trees.
 */
public class Task2DividingFunctions {

    public static class RunStats {
        public long printOps = 0;
        public long totalCalls = 0;
        public int maxDepth = 0;
    }

    // Function 1: T(n) = T(n / 2) + 1 -> Theta(log n)
    public static void fun1(int n) {
        if (n > 1) {
            System.out.println(n);
            fun1(n / 2);
        }
    }

    public static void fun1Instrumented(int n, int depth, RunStats stats) {
        stats.totalCalls++;
        if (depth > stats.maxDepth) {
            stats.maxDepth = depth;
        }
        if (n > 1) {
            stats.printOps++;
            fun1Instrumented(n / 2, depth + 1, stats);
        }
    }

    // Function 2: T(n) = T(n / 2) + n -> Theta(n)
    public static void fun2(int n) {
        if (n > 1) {
            for (int i = 0; i < n; i++) {
                System.out.println(n);
            }
            fun2(n / 2);
        }
    }

    public static void fun2Instrumented(int n, int depth, RunStats stats) {
        stats.totalCalls++;
        if (depth > stats.maxDepth) {
            stats.maxDepth = depth;
        }
        if (n > 1) {
            for (int i = 0; i < n; i++) {
                stats.printOps++;
            }
            fun2Instrumented(n / 2, depth + 1, stats);
        }
    }

    // Function 3: T(n) = 2T(n / 2) + n -> Theta(n log n)
    public static void fun3(int n) {
        if (n > 1) {
            for (int i = 0; i < n; i++) {
                System.out.println(n);
            }
            fun3(n / 2);
            fun3(n / 2);
        }
    }

    public static void fun3Instrumented(int n, int depth, RunStats stats) {
        stats.totalCalls++;
        if (depth > stats.maxDepth) {
            stats.maxDepth = depth;
        }
        if (n > 1) {
            for (int i = 0; i < n; i++) {
                stats.printOps++;
            }
            fun3Instrumented(n / 2, depth + 1, stats);
            fun3Instrumented(n / 2, depth + 1, stats);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Task 2: Sample Outputs for n = 4 ===");
        System.out.println("-- Function 1: T(n) = T(n / 2) + 1 --");
        fun1(4);
        System.out.println("-- Function 2: T(n) = T(n / 2) + n --");
        fun2(4);
        System.out.println("-- Function 3: T(n) = 2T(n / 2) + n --");
        fun3(4);

        System.out.println();
        System.out.println("=== Task 2: Operation Counts (println executions) ===");
        System.out.printf("%-6s | %-14s | %-14s | %-16s | %-10s%n",
                "n", "F1: O(log n)", "F2: O(n)", "F3: O(n log n)", "Height");
        System.out.println("-------+----------------+----------------+------------------+-----------");

        int[] testSizes = {2, 4, 8, 16, 32, 64, 128};
        for (int n : testSizes) {
            RunStats s1 = new RunStats();
            RunStats s2 = new RunStats();
            RunStats s3 = new RunStats();

            fun1Instrumented(n, 0, s1);
            fun2Instrumented(n, 0, s2);
            fun3Instrumented(n, 0, s3);

            System.out.printf("%-6d | %-14d | %-14d | %-16d | %-10d%n",
                    n, s1.printOps, s2.printOps, s3.printOps, s1.maxDepth);
        }
    }
}
