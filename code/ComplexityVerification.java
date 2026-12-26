/**
 * Runs empirical verification for all seven functions across Task 1 and Task 2,
 * comparing exact measured print counts against closed-form formulas.
 */
public class ComplexityVerification {

    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("EMPIRICAL VERIFICATION: TASK 1 (DECREASING FUNCTIONS)");
        System.out.println("============================================================");
        System.out.printf("%-4s | %-10s %-10s | %-10s %-10s | %-10s | %-10s %-10s%n",
                "n", "F1 ops", "n", "F2 ops", "n(n+1)/2", "F3 ops", "F4 ops", "2^n - 1");
        System.out.println("-----+-----------------------+-----------------------+------------+-----------------------");

        int[] task1Sizes = {1, 2, 4, 8, 12, 16};
        for (int n : task1Sizes) {
            Task1DecreasingFunctions.RunStats s1 = new Task1DecreasingFunctions.RunStats();
            Task1DecreasingFunctions.RunStats s2 = new Task1DecreasingFunctions.RunStats();
            Task1DecreasingFunctions.RunStats s3 = new Task1DecreasingFunctions.RunStats();
            Task1DecreasingFunctions.RunStats s4 = new Task1DecreasingFunctions.RunStats();

            Task1DecreasingFunctions.fun1Instrumented(n, 0, s1);
            Task1DecreasingFunctions.fun2Instrumented(n, 0, s2);
            Task1DecreasingFunctions.fun3Instrumented(n, 0, s3);
            Task1DecreasingFunctions.fun4Instrumented(n, 0, s4);

            long f2Formula = (long) n * (n + 1) / 2;
            long f4Formula = (1L << n) - 1;

            System.out.printf("%-4d | %-10d %-10d | %-10d %-10d | %-10d | %-10d %-10d%n",
                    n, s1.printOps, n, s2.printOps, f2Formula, s3.printOps, s4.printOps, f4Formula);
        }

        System.out.println();
        System.out.println("============================================================");
        System.out.println("EMPIRICAL VERIFICATION: TASK 2 (DIVIDING FUNCTIONS, n = 2^k)");
        System.out.println("============================================================");
        System.out.printf("%-4s | %-8s %-8s | %-8s %-8s | %-10s %-10s | %-6s%n",
                "n", "F1 ops", "log2(n)", "F2 ops", "2n - 2", "F3 ops", "n*log2(n)", "Height");
        System.out.println("-----+-------------------+-------------------+-----------------------+-------");

        int[] task2Sizes = {2, 4, 8, 16, 32, 64, 128};
        for (int n : task2Sizes) {
            Task2DividingFunctions.RunStats s1 = new Task2DividingFunctions.RunStats();
            Task2DividingFunctions.RunStats s2 = new Task2DividingFunctions.RunStats();
            Task2DividingFunctions.RunStats s3 = new Task2DividingFunctions.RunStats();

            Task2DividingFunctions.fun1Instrumented(n, 0, s1);
            Task2DividingFunctions.fun2Instrumented(n, 0, s2);
            Task2DividingFunctions.fun3Instrumented(n, 0, s3);

            int log2n = (int) (Math.log(n) / Math.log(2));
            long f2Formula = 2L * n - 2;
            long f3Formula = (long) n * log2n;

            System.out.printf("%-4d | %-8d %-8d | %-8d %-8d | %-10d %-10d | %-6d%n",
                    n, s1.printOps, log2n, s2.printOps, f2Formula, s3.printOps, f3Formula, s1.maxDepth);
        }
    }
}
