public class Main {
    static int maxOfThree(int a, int b, int c) {
        int m = a;
        if (b > m) m = b;
        if (c > m) m = c;
        return m;
    }

    static boolean isPrime(int n) {
        if (n < 2) return false;                      
        for (int i = 2; (long) i * i <= n; i++)        
            if (n % i == 0) return false;
        return true;
    }

    static long sumToLoop(int n) {
        long sum = 0;
        for (int i = 1; i <= n; i++) sum += i;
        return sum;
    }

    static long factorialLoop(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) result *= i;
        return result;
    }

    static long powerLoop(long x, int n) {
        long result = 1;                               
        for (int i = 0; i < n; i++) result *= x;
        return result;
    }

    public static void main(String[] args) {
        System.out.println(maxOfThree(3, 9, 4) + " " + maxOfThree(9, 3, 4));                                
        System.out.println(isPrime(17) + " " + isPrime(21) + " " + isPrime(1) + " " + isPrime(2));          
        System.out.println(sumToLoop(100));                                                                 
        System.out.println(factorialLoop(10));                                                              
        System.out.println(powerLoop(2, 10));                                                               
}
}