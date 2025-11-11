public class Scenario02 {
    public static void main(String[] args) {
        int[] myArr = {4, 8, 15, 16, 23, 42};

        System.out.println("a. Length of myArr: " + myArr.length);
        System.out.println("b. First element: " + myArr[0]);
        System.out.println("c. Index of last element: " + (myArr.length - 1));
        System.out.println("d. Third element: " + myArr[2]);
        System.out.println("e. Value of myArr[3]: " + myArr[3]);

        // f. The following line is intentional to show what happens when accessing an invalid index
        System.out.println("f. Trying to access myArr[10]: " + myArr[10]);

        /*
         * ERROR EXPLANATION:
         * When the program runs, it will throw this error:
         * Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 6
         * Meaning:
         * - You tried to access index 10, but valid indices are 0 to 5.
         * - Java immediately stops the program and throws an exception because
         *   arrays have a fixed size and cannot be accessed outside their bounds.
         */
    }
}

