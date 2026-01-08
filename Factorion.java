class FactorionRange {

    static int factorial(int n) {
        int f = 1;
        for(int i = 1; i <= n; i++)
            f *= i;
        return f;
    }

    static boolean isFactorion(int x) {
        int temp = x, sum = 0;

        while(temp > 0) {
            int d = temp % 10;
            sum += factorial(d);
            temp /= 10;
        }
        return sum == x;
    }

    public static void main(String[] args) {
        int L = 1, R = 50000;
        int count = 0;

        System.out.print("Factorion numbers: ");
        for(int i = L; i <= R; i++) {
            if(isFactorion(i)) {
                System.out.print(i + " ");
                count++;
            }
        }

        System.out.println("\nTotal Count = " + count);
    }
}
