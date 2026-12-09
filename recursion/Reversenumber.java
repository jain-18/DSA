package recursion;

public class Reversenumber {
    public static void main(String[] args) {
        System.out.println(reverseNumber(12345,0));
    }

    public static int reverseNumber(int n,int sum){
        if (n == 0){
            return sum;
        }

        return reverseNumber(n/10, sum*10 + n%10);
    }
}
