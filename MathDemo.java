
//Exercise 7

public class MathDemo {

    public int min(int a, int b) {
        if (a < b) {
            return a;
        } else {
            return b;
        }
    }

    public int max(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }       
    }

    public int sum(int[] args) {
        int total = 0;

        for (int i = 0; i < args.length; i++) {
            total = total + args[i];
        }

        return total;
    }

    public float mean(int[] args) {
        int total = sum(args);   
        return (float) total / args.length;
    }

    public int factorial(int n) {
        int result = 1;

        for (int i = 1; i <= n; i++) {
            result = result * i;
        }

        return result;
    }
}
