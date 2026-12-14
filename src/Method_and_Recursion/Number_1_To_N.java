package Method_and_Recursion;

public class Number_1_To_N {
        static void printNumbers(int n) {

            // Base condition
            if (n == 0) {
                return;
            }

            // Recursive call
            printNumbers(n - 1);

            // Print number
            System.out.print(n + " ");
        }

        public static void main(String[] args) {

            int n = 5;
            printNumbers(n);

        }
    }
