import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("A = ");
        String strA = scanner.nextLine();
        SimpleVector2D a = new SimpleVector2D(strA);

        System.out.print("B = ");
        String strB = scanner.nextLine();
        SimpleVector2D b = new SimpleVector2D(strB);

        SimpleVector2D sum = (SimpleVector2D) a.add(b);
        System.out.printf("A + B = %s%n", sum);
    }
}