package CodeForces.Arrays;

public class RemoveDuplicates {
    static void removeDup(String str,int i,StringBuilder newStr,boolean[] map) {
        if(i == str.length()) {
            System.out.println(newStr);
            return;
        }
        char currChar = str.charAt(i);
        int index = currChar - 'a';
        if(index < 0 || index >= map.length) {
            removeDup(str, i + 1, newStr, map);
        } else if(map[index]) {
            removeDup(str,i+1,newStr,map);
        } else {
            newStr.append(currChar);
            map[index] = true;
            removeDup(str,i+1,newStr,map);
        }
    }
    public static void main(String[] args) {
        String str = "abcabc";
        boolean[] map = new boolean[26];
        removeDup(str, 0, new StringBuilder(""), map);
    }
}
