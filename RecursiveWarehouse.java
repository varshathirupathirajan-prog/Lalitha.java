Q10. Recursive Warehouse Box Counter
import java.util.Scanner;
class Main {
    static int calculateBoxes(int n) {
        if (n == 1) {
            return 1;
        }
        return n + calculateBoxes(n - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Total Boxes: " + calculateBoxes(n));
    }
}
