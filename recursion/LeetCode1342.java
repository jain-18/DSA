package recursion;

public class LeetCode1342 {
    public static void main(String[] args) {
        System.out.println(numberOfSteps(8));
    }
    public static int numberOfSteps(int n){
        return steps(n,0);
    }
    public static int steps(int n, int count){
        if(n==0){
            return count;
        }
        return n%2==0 ? steps(n/2, count+1) : steps(n-1, count+1);
    }
}