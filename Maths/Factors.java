package Maths;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Factors {
    public static void main(String[] args) {
        // factor1(20);
        factor2(36);
        
    }
    private static void factor1(int number){
        for(int i = 1;i<=number;i++){
            if (number%i==0){
                System.out.print(i+" ");
            }
        }
    }
    private static void factor2(int number){
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = 1;i<=Math.sqrt(number);i++){
            if(number % i == 0){
                if(i == number/i){
                    arr.add(i);
                    // System.out.print(" " +  i + " ");
                }else{
                    arr.add(i);
                    arr.add(number/i);
                    // System.out.print(" " +  i + " " + number/i);
                }
            }
        }
        Collections.sort(arr);
        arr.stream().forEach(x -> System.out.print(x + " "));
    }
}
