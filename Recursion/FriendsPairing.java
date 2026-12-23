public class FriendsPairing {
    static int countingPair(int n) {
        if(n == 1 || n == 2) return n;
        return countingPair(n-1) + (n-1)*countingPair(n-2);
    }
    public static void main(String[] args) {
        int n = 3;
        System.out.println(countingPair(n));
    }
}
