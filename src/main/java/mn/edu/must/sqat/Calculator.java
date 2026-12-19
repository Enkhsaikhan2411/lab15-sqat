package mn.edu.must.sqat;

/**
 * Лаб 15 — Энгийн тооны машин.
 *
 * <p>add, subtract, multiply, divide үйлдлүүдтэй.</p>
 */
public final class Calculator {

    /** Хоёр тооны нийлбэр. */
    public int add(int a, int b) {
        return a + b;
    }

    /** Хоёр тооны ялгавар. */
    public int subtract(int a, int b) {
        return a - b;
    }

    /** Хоёр тооны үржвэр. int-ийн хязгаараас халивал ArithmeticException шиднэ. */
    public int multiply(int a, int b) {
        return Math.multiplyExact(a, b);
    }

    /**
     * Хоёр тооны бүхэл хуваалт (0-ийг чиглэн таслана). b == 0 үед IllegalArgumentException шиднэ.
     * Анхаар: divide(Integer.MIN_VALUE, -1) нь int-ийн хязгаараас халж MIN_VALUE буцаана.
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }

    public double percentOf(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a * 100.0 / b;
    }
}
