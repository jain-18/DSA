package Maths;

public class PrimeNumber {
    public static void main(String[] args) {
        int n = 29;
        System.out.println(isPrime(n));
        seiveOfEratosthenes(40);
    }

    private static boolean isPrime(int n){
        if(n<=1){
            return false;
        }
        for(int i = 2;i*i<=n;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }

    private static void seiveOfEratosthenes(int n){
        boolean[] isPrime = new boolean[n+1];
        for(int i = 2;i*i<=n;i++){
            if(!isPrime[i]){
                for(int j = i*i;j<=n;j+=i){
                    isPrime[j] = true;
                }
            }
        }
        for(int i = 2;i<=n;i++){
            if(!isPrime[i]){
                System.out.print(i+" ");
            }
        }
    }
}
