import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] input = scanner.nextLine().trim().split("\\s+");
        int[] numbers = new int[input.length];

        int sum = 0;

        for (int i = 0; i < input.length; i++) {
            numbers[i] = Integer.parseInt(input[i]);
            sum += numbers[i] * numbers[i];
        }

        System.out.println(sum);

        scanner.close();
    }
}
