package recursion;

public class DigitProduct {
    public static void main(String[] args) {
        System.out.println(productDigit(28));
    }
    public static int productDigit(int n){
        if(n%10 == n ){
            return n;
        }
        return (n%10) * productDigit(n/10);
    }
}
