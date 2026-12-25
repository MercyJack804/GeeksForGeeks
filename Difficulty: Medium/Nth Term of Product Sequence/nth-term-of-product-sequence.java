class Solution {

    int mod = (int)1e9 + 7;

    public int findNthTerm(int n, int[] arr) {

        long[] seq = new long[n];

        long product = 1;
        int l = 0;

        for(int i = 0; i < n; i++) {

            if(i < arr.length) {

                seq[i] = arr[i];
                product = (product * arr[i]) % mod;

            } else {

                seq[i] = product;

                long inverse = power(seq[l++], mod-2);

                product = (product * inverse) % mod;
                product = (product * seq[i]) % mod;
            }
        }

        return (int)product;
    }

    long power(long a, long b) {

        long res = 1;

        while(b > 0) {

            if((b & 1) == 1)
                res = (res * a) % mod;

            a = (a * a) % mod;
            b >>= 1;
        }

        return res;
    }
}