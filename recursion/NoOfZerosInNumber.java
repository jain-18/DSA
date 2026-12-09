package recursion;

public class NoOfZerosInNumber {
    public static void main(String[] args) {
        System.out.println(numberOfZeroInNumber(0));
    }

    public static int numberOfZeroInNumber(int num){
        
        return num==0 ? 1 : helper(num,0);
    }
    public static int helper(int num , int count){
        if(num==0){
            return count;
        }else if(num%10 == 0){
            count ++;
        }
        return helper(num/10, count);
        
    }
}
