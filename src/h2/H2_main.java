package h2;

public class H2_main {

    // Globales Array für fibonacciCached (Teil b)
    private static long[] cache = new long[1000];

    public static void main(String[] args) {
        // Beispielaufruf für n = 40
        benchmark(40);
    }

    public static void benchmark(int n) {
        // (a) Klassische Rekursion
        long startA = System.nanoTime();
        long resA = fibonacci(n);
        long endA = System.nanoTime();
        System.out.println("Ergebnis (fibonacci): " + resA);
        System.out.println("Elapsed nanoseconds (fibonacci): " + (endA - startA));

        // (b) Rekursion mit Cache
        long startB = System.nanoTime();
        long resB = fibonacciCached(n);
        long endB = System.nanoTime();
        System.out.println("Ergebnis (fibonacciCached): " + resB);
        System.out.println("Elapsed nanoseconds (fibonacciCached): " + (endB - startB));

        // (c) Iterativ
        long startC = System.nanoTime();
        long resC = fibonacciIterative(n);
        long endC = System.nanoTime();
        System.out.println("Ergebnis (fibonacciIterative): " + resC);
        System.out.println("Elapsed nanoseconds (fibonacciIterative): " + (endC - startC));
    }

    // (a) Einfache Rekursion
    public static long fibonacci(int n) {
        if (n <= 2) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // (b) Rekursion mit Memoization (Caching)
    public static long fibonacciCached(int n) {
        if (n <= 2) {
            return 1;
        }
        // Prüfen, ob Wert bereits im Cache (Array-Index n nutzen)
        if (n < cache.length && cache[n] != 0) {
            return cache[n];
        }

        long result = fibonacciCached(n - 1) + fibonacciCached(n - 2);

        // Ergebnis speichern
        if (n < cache.length) {
            cache[n] = result;
        }
        return result;
    }

    // (c) Iterative Lösung
    public static long fibonacciIterative(int n) {
        if (n <= 2) {
            return 1;
        }
        long a = 1; // F1
        long b = 1; // F2
        long current = 0;
        for (int i = 3; i <= n; i++) {
            current = a + b;
            a = b;
            b = current;
        }
        return b;
    }
}