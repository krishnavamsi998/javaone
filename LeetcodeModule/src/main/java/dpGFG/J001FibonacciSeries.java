package dpGFG;

/*
https://www.geeksforgeeks.org/problems/nth-fibonacci-number1335/1
 */
class FibonacciSeries1 {
    public int nthFibonacci(int n) {
        if(n == 0)return 0;
        int a = 1, b = 1;
        for(int i = 3; i<=n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }
}


class FibonacciSeries2 {
    public int nthFibonacci(int n) {
        if(n == 0 || n == 1)return n;
        int[][] mat = new int[][]{{1, 1}, {1, 0}};
        matPower(mat, n - 1);
        return mat[0][0];
    }

    private void matPower(int[][] mat, int n) {
        if(n == 0 || n == 1)return;

        matPower(mat, n/2);
        matMultiply(mat, mat);
        if(n%2 == 1) matMultiply(mat, new int[][]{{1,1}, {1,0}});
        return;
    }

    private void matMultiply(int[][] mat1, int[][] mat2) {
        int x = mat1[0][0]*mat2[0][0] + mat1[0][1]*mat2[1][0];
        int y = mat1[0][0]*mat2[0][1] + mat1[0][1]*mat2[1][1];
        int z = mat1[1][0]*mat2[0][0] + mat1[1][1]*mat2[1][0];
        int w = mat1[1][0]*mat2[0][1] + mat1[1][1]*mat2[1][1];

        mat1[0][0] = x;
        mat1[0][1] = y;
        mat1[1][0] = z;
        mat1[1][1] = w;
    }
}