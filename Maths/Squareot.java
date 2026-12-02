package Maths;

public class Squareot {
        public static void main(String[] args) {
            int number = 40;
            int p = 3;
            System.out.println(squareRoot(number));
            System.out.println(sqrt(number,p));

        }

        private static double sqrt(int num, int p){
            int s = 0;
            int e = num;
            int m = 0;
            double root = 0.0;

            while (s<=e) {
                m = s + (e-s)/2;

                if(m == num / m && num % m == 0){
                    return m;
                }

                if(m*m>num){
                    e = m -1;
                }else{
                    s = m + 1;
                }
            }
            root = e;
            double incr = 0.1;
            for(int i = 0; i < p ; i++){
                while(root * root  <= num){
                    root += incr;
                }
                root -= incr;
                incr /= 10;
            }
            return  root;
            
        }

        private static double squareRoot(int number) {
            double squareRootNumber = binarySearch(number);
            while((squareRootNumber + 0.1) * (squareRootNumber + 0.1)<=number){
                squareRootNumber = squareRootNumber +  0.1;
            }
            return squareRootNumber;
        }

        private static int binarySearch(int number) {
            int start = 1;
            int end = number;
            int mid = 0;

            while(start<=end){
                mid = start + (end - start)/2;
                if(mid * mid == number){
                    return mid;
                }else if(mid * mid > number){
                    end = mid-1;
                }else{
                    start = mid + 1;
                }
            }
            
            return end;
        }
}
