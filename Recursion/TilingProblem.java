public class TilingProblem {
    public static int tiling(int n) { // for 2 X n
        if (n == 0) return 0;
        if (n == 1) return 1;
        if (n == 2) return 2;

        int f1 = tiling(n-1);
        int f2 = tiling(n-2);

        int ways = f1 +  f2;

        return ways;
    }
    public static void main(String[] args) {
        int n = 6;
        System.out.println(tiling(n));
    }
}