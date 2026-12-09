package recursion;

public class Palindrome {
    public static void main(String[] args) {
        int n = 1231;
        System.out.println("Is Panlindrome :- "+isPalindome(n));
    }
    public static boolean isPalindome(int n){
        return (n == reverseNumber(n, 0));
    }

    public static int reverseNumber(int n,int sum){
        if (n == 0){
            return sum;
        }

        return reverseNumber(n/10, sum*10 + n%10);
    }
}
