import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] memory = new int[3];
        int count = 0;

        while (scanner.hasNextInt()) {
            int number = scanner.nextInt();
            if (count < 3) {
                memory[count] = number;
                count++;
            } else {
                int minIndex = 0;
                for (int i = 1; i < 3; i++) {
                    if (memory[i] < memory[minIndex]) {
                        minIndex = i;
                    }
                }
                memory[minIndex] = number;
            }
            for (int i = 0; i < count; i++) {
                System.out.print(memory[i] + " ");
            }
            System.out.println();
        }
        scanner.close();
    }
}
