Q17. Grocery Shopping Cart
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        int total = 0;
        for (int i = 0; i < n; i++) {
            int price = sc.nextInt();
            list.add(price);
            total += price;
        }
        int max = list.get(0);
        int min = list.get(0);
        for (int price : list) {
            if (price > max) {
                max = price;
            }
            if (price < min) {
                min = price;
            }
        }
        System.out.println("Product Prices: " + list);
        System.out.println("Total Price: " + total);
        System.out.println("Highest Price: " + max);
        System.out.println("Lowest Price: " + min);
    }
}
Page 
