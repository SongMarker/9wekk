import java.util.Scanner;

public class TreeCutting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        long M = sc.nextLong();

        int[] trees = new int[N];
        long maxHeight = 0;

        for (int i = 0; i < N; i++) {
            trees[i] = sc.nextInt();
            if (trees[i] > maxHeight) {
                maxHeight = trees[i];
            }
        }

        long low = 0;
        long high = maxHeight;
        long answer = 0;

        while (low <= high) {
            long mid = (low + high) / 2;
            long sum = getWoodAmount(trees, mid);

            if (sum >= M) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println(answer);
    }

    static long getWoodAmount(int[] trees, long height) {
        long sum = 0;
        for (int tree : trees) {
            if (tree > height) {
                sum += (tree - height);
            }
        }
        return sum;
    }
}