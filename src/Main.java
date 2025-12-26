import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt(); // عدد حالات الاختبار

        while (t-- > 0) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int c = scanner.nextInt();
            int n = scanner.nextInt();

            int max = Math.max(a, Math.max(b, c));

            int needed = (max - a) + (max - b) + (max - c);

            if (needed > n) {
                System.out.println("NO");
                continue;
            }
            n -= needed;
            if (n % 3 == 0) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }

        scanner.close();
    }
}