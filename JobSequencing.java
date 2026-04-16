import java.util.Arrays;

public class JobSequencing {

    public static void main(String[] args) {

        int n = 5;

        int[] jobId = {1, 2, 3, 4, 5};
        int[] deadline = {2, 1, 2, 1, 3};
        int[] profit = {100, 19, 27, 25, 15};

        // Create index array
        Integer[] index = new Integer[n];
        for (int i = 0; i < n; i++) {
            index[i] = i;
        }

        // Sort jobs based on profit (descending)
        Arrays.sort(index, (a, b) -> profit[b] - profit[a]);

        // Find maximum deadline
        int maxDeadline = 0;
        for (int d : deadline) {
            if (d > maxDeadline)
                maxDeadline = d;
        }

        int[] result = new int[maxDeadline];
        boolean[] slot = new boolean[maxDeadline];

        // Job sequencing
        for (int i = 0; i < n; i++) {
            int idx = index[i];

            for (int j = deadline[idx] - 1; j >= 0; j--) {
                if (!slot[j]) {
                    slot[j] = true;
                    result[j] = jobId[idx];
                    break;
                }
            }
        }

        // Print result
        System.out.println("Selected Jobs:");
        for (int i = 0; i < maxDeadline; i++) {
            if (slot[i]) {
                System.out.print("J" + result[i] + " ");
            }
        }
    }
}