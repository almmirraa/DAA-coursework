/**
 * Task 1: Decreasing recursive functions.
 * Implements all four decreasing functions from the coursework
 * along with operation-counting helpers to verify the theoretical recurrences.
 */
public class Task1DecreasingFunctions {

    public static class RunStats {
        public long printOps = 0;
        public long totalCalls = 0;
        public int maxDepth = 0;
    }

    // Function 1: T(n) = T(n - 1) + 1 -> Theta(n)
    public static void fun1(int n) {
        if (n > 0) {
            System.out.println(n);
            fun1(n - 1);
        }
    }

    public static void fun1Instrumented(int n, int depth, RunStats stats) {
        stats.totalCalls++;
        if (depth > stats.maxDepth) {
            stats.maxDepth = depth;
        }
        if (n > 0) {
            stats.printOps++;
            fun1Instrumented(n - 1, depth + 1, stats);
        }
    }

    // Function 2: T(n) = T(n - 1) + n -> Theta(n^2)
    public static void fun2(int n) {
        if (n > 0) {
            for (int i = 0; i < n; i++) {
                System.out.println(n);
            }
            fun2(n - 1);
        }
    }

    public static void fun2Instrumented(int n, int depth, RunStats stats) {
        stats.totalCalls++;
        if (depth > stats.maxDepth) {
            stats.maxDepth = depth;
        }
        if (n > 0) {
            for (int i = 0; i < n; i++) {
                stats.printOps++;
            }
            fun2Instrumented(n - 1, depth + 1, stats);
        }
    }

    // Function 3: T(n) = T(n - 1) + log n -> Theta(n log n)
    public static void fun3(int n) {
        if (n > 0) {
            for (int i = 1; i < n; i = i * 2) {
                System.out.println(n);
            }
            fun3(n - 1);
        }
    }

    public static void fun3Instrumented(int n, int depth, RunStats stats) {
        stats.totalCalls++;
        if (depth > stats.maxDepth) {
            stats.maxDepth = depth;
        }
        if (n > 0) {
            for (int i = 1; i < n; i = i * 2) {
                stats.printOps++;
            }
            fun3Instrumented(n - 1, depth + 1, stats);
        }
    }

    // Function 4: T(n) = 2T(n - 1) + 1 -> Theta(2^n)
    public static void fun4(int n) {
        if (n > 0) {
            System.out.println(n);
            fun4(n - 1);
            fun4(n - 1);
        }
    }

    public static void fun4Instrumented(int n, int depth, RunStats stats) {
        stats.totalCalls++;
        if (depth > stats.maxDepth) {
            stats.maxDepth = depth;
        }
        if (n > 0) {
            stats.printOps++;
            fun4Instrumented(n - 1, depth + 1, stats);
            fun4Instrumented(n - 1, depth + 1, stats);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Task 1: Sample Outputs for n = 3 ===");
        System.out.println("-- Function 1: T(n) = T(n - 1) + 1 --");
        fun1(3);
        System.out.println("-- Function 2: T(n) = T(n - 1) + n --");
        fun2(3);
        System.out.println("-- Function 3: T(n) = T(n - 1) + log n --");
        fun3(3);
        System.out.println("-- Function 4: T(n) = 2T(n - 1) + 1 --");
        fun4(3);

        System.out.println();
        System.out.println("=== Task 1: Operation Counts (println executions) ===");
        System.out.printf("%-6s | %-12s | %-12s | %-12s | %-12s | %-10s%n",
                "n", "F1: O(n)", "F2: O(n^2)", "F3: O(nlogn)", "F4: O(2^n)", "Depth");
        System.out.println("-------+--------------+--------------+--------------+--------------+-----------");

        int[] testSizes = {1, 2, 4, 8, 12, 16};
        for (int n : testSizes) {
            RunStats s1 = new RunStats();
            RunStats s2 = new RunStats();
            RunStats s3 = new RunStats();
            RunStats s4 = new RunStats();

            fun1Instrumented(n, 0, s1);
            fun2Instrumented(n, 0, s2);
            fun3Instrumented(n, 0, s3);
            fun4Instrumented(n, 0, s4);

            System.out.printf("%-6d | %-12d | %-12d | %-12d | %-12d | %-10d%n",
                    n, s1.printOps, s2.printOps, s3.printOps, s4.printOps, s1.maxDepth);
        }
    }
}
