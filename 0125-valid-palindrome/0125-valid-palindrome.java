import java.util.Stack;
class Solution {
    public boolean isPalindrome(String s) {
       String str=s.replaceAll("[^A-Za-z0-9]","");
       String lower=str.toLowerCase();
       int n=lower.length();
       Stack<Character> stack=new Stack();
       char[] original=new char[n];
       for(int i=0;i<n;i++){
        original[i]=lower.charAt(i);
       }
       char[] reversed=new char[n];
       for(int i=0;i<n;i++){
             stack.push(original[i]);
       }
       for(int i=0;i<n;i++){
             reversed[i]=stack.pop();
       }
       String rev=new String(reversed);
       return lower.equals(rev);
    }
}