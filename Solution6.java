class Solution6 {
    public int fib(int n) {
        if (n <= 1) {
            return n; // Blank 1
        }

        int a = 0; // F(0)
        int b = 1; // F(1)

        for (int i = 2; i <= n; i++) {
            int next = a + b; // Blank 2
            a = b;            // Blank 3
            b = next;         // Blank 4
        }

        return b;
    }
}