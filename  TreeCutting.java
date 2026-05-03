import java.util.Scanner;

public class TreeCutting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        long M = sc.nextLong(); // ← M이 최대 20억 → long!

        int[] trees = new int[N];
        long maxHeight = 0;

        for (int i = 0; i < N; i++) {
            trees[i] = sc.nextInt();
            if (trees[i] > maxHeight) {
                maxHeight = trees[i]; // 이진 탐색 상한값
            }
        }

        // TODO: 2. 이진 탐색
        // TODO: 3. 출력
    }
}