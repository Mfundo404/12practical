import java.util.Random;

public class practical12 {

    static long countOn3 = 0;
    static long countOn2A = 0;
    static long countOn2B = 0;
    static long countOn = 0;

    public static int mcs0n3(int[] X){
        int n =X.length ;
        int maxSoFar = 0;
        countOn3 = 0;

        for(int low = 0; low < n; low++){
            for(int high = low; high < n; high++){
                int sum = 0;

                for(int r = low; r<high; r++){
                    countOn3++;
                    sum = sum + X[r];
                }

                if (sum>maxSoFar){
                    maxSoFar = sum;
                }

            }

        }
        return maxSoFar;
    }
    public static int mcsOn2A(int[] X){
        int n = X.length;
        int maxSoFar = 0;
        countOn2A = 0;

        for( int low = 0; low<n; low++){
            int sum = 0;

            for(int r = low; r<n; r++){
                countOn2A++;
                sum += X[r];

                if(sum>maxSoFar){
                    maxSoFar = sum;
                }

            }
        }
    return maxSoFar;
    }
    public static int mcsOn2B(int[] X) {
        int n = X.length;
        int [] sumTo = new int[n + 1];
        countOn2B = 0;

        for (int i = 0; i < n; i++){
            sumTo[i + 1] = sumTo[i] + X[i];
        }
        int maxSoFar = 0;

        for (int low = 0; low < n; low++){
            for (int high = low; high < n; high++){
                countOn2B++;
                int sum = sumTo[high + 1] - sumTo[low];

                if (sum>maxSoFar){
                    maxSoFar = sum;
                }
            }
        }
    return maxSoFar;
    }

    public static int mcsOn(int [] X){
        int N = X.length;
        int maxSoFar = 0;
        int maxToHere = 0;
        countOn = 0;

        for(int i = 0; i < N; i++){
            maxToHere = Math.max(maxToHere + X[i], 0);
            maxSoFar = Math.max(maxSoFar, maxToHere);

        }
    return maxSoFar;
    }
    public static int[] generateAnArray(int n){
        Random rand = new Random();
        int[] X = new int[n];

        for(int i = 0; i < n; i++){
            int value = rand.nextInt(n) + 1;
            if (rand.nextInt(3) == 0){
                value = -value;
            }
            X[i] = value;
        }
        return X;
    }
    public static void main (String [] args) {
        int[] sizes = {100, 1000, 10000, 100000};

        for (int n : sizes) {

            int[] X = generateAnArray(n);

            if (n <= 2000) {
                mcs0n3(X);
            } else {
                countOn3 = -1;
            }

            mcsOn2A(X);
            mcsOn2B(X);
            mcsOn(X);

            System.out.printf("%-10d %-15d %-15d %-15d %-15d%n",
                    n,
                    countOn3,
                    countOn2A,
                    countOn2B,
                    countOn);

        }
    }

}

