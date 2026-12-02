package Maths;

public class NewtonRaphson {
    public static void main(String[] args) {
        int n = 40;
        double x = n;
       while(Math.abs(x - (n /x ))>=0.000001){
        x = 0.5 *(x + (n/x));
       }
       System.out.printf("%.6f%n", x);
    }
}
