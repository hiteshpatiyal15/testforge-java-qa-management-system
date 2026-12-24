public class Main {

    public static void main(String[] args) {
        System.out.println("================================");
        System.out.println("       WELCOME TO TESTFORGE");
        System.out.println("================================");

        System.out.println("QA Test Management System");
        System.out.println("Project Status: In Development");

        System.out.println("================================");

        String projectName = "TestForge";
        int totalTestCases = 100;
        int passedTestCases = 80;
        int failedTestCases = 30;

        int pendingTestCases = calculatePendingTestCases(
                totalTestCases,
                passedTestCases,
                failedTestCases);

        printExecutionSummary(
                projectName,
                totalTestCases,
                passedTestCases,
                failedTestCases,
                pendingTestCases);

        System.out
                .println("Test Cases Passed Percentage: " + calculatePercentage(totalTestCases, passedTestCases) + "%");

        System.out.println("Test Case Execution Results: "
                + getExecutionStatus(totalTestCases, passedTestCases, failedTestCases));
    }

    public static int calculatePendingTestCases(int total, int passed, int failed) {
        return total - passed - failed;
    }

    public static void printExecutionSummary(String projectName, int total, int passed, int failed, int pending) {
        System.out.println("===== TEST EXECUTION SUMMARY =====");
        System.out.println("Project Name: " + projectName);
        System.out.println("Total Test Cases: " + total);
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Pending: " + pending);
    }

    public static double calculatePercentage(int total, int passed) {
        if (total < 0 || passed < 0 || passed > total) {
            throw new IllegalArgumentException("Invalid test case values");
        }
        return (passed * 100.0) / total;
    }

    public static String getExecutionStatus(int toal, int passed, int failed) {
        int sumOfPassedFailedTC = passed + failed;
        if (sumOfPassedFailedTC == toal) {
            return "COMPLETED";
        } else if (sumOfPassedFailedTC < toal) {
            return "IN PROGRESS";
        } else if (sumOfPassedFailedTC > toal) {
            return "INVALID DATA";
        } else {
            return "Invalid Test Counts Provided";
        }
    }

}