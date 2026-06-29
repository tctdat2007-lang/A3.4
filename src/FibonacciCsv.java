import java.io.FileWriter;

public class FibonacciCsv {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("fibonacci.csv");

            long first = 0;
            long second = 1;

            writer.write("Index,Fibonacci\n");

            for (int i = 1; i <= 60; i++) {
                writer.write(i + "," + first + "\n");

                long next = first + second;
                first = second;
                second = next;
            }

            writer.close();

            System.out.println("Fibonacci sequence written to fibonacci.csv");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}