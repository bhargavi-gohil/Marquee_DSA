public class subsetofStr {
    public static void findSubset(String str,int i,String ans) {
        if(i == str.length()) {
            if(ans.length() == 0) {
                System.out.println("null");
            } else {
                System.out.println(ans);
            }
            return;
        }
        findSubset(str, i+1, ans); // No 
        findSubset(str, i+1, ans+str.charAt(i)); // yes
    }
    public static void main(String[] args) {
        String str = "abc";
        findSubset(str, 0, "");
    }
}
