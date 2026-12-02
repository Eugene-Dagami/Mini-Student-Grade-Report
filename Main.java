public class Main {
    public static void main(String[] args) {

        int scores[] = {50, 99, 70, 60, 88, 95, 101};

        int total = 0;
        int highest = scores[0];
        int lowest = scores[0];
        int passedCount = 0;
        int failedCount = 0;

        for (int i = 0; i < scores.length; i++) {
            if (scores[i] < 75) {
                System.out.println("Score " + (i + 1) + ": " + scores[i] + " - FAILED");
                failedCount++;
            } else {
                System.out.println("Score " + (i + 1) + ": " + scores[i] + " - PASSED");
                passedCount++;
            }
              total += scores[i];

               if (scores[i] > highest) {
            highest = scores[i];
        }
        if (scores[i] < lowest) {
            lowest = scores[i];
        }
    }

        double average = (double) total / scores.length;

        System.out.println();
        System.out.println("Total: " + total);
        System.out.println("Highest: " + highest);
        System.out.println("Lowest: " + lowest);
        System.out.println("Passed: " + passedCount);
        System.out.println("Failed: " + failedCount);
        System.out.printf("Average %.2f%n", average);

        if (average >= 90) {
            System.out.println("Remark: Excellent");
        } else if (average >= 80) {
            System.out.println("Remark: Very Good");
        } else if (average >= 75) {
            System.out.println("Remark: Satisfactory");
        } else {
            System.out.println("Remark: Needs Improvement");
        }

       
        

      


        
    }
}