Q18. Contact Management Application
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        ArrayList<String> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(sc.nextLine());
        }
        String search = sc.nextLine();
        String oldName = sc.nextLine();
        String newName = sc.nextLine();
        String delete = sc.nextLine();
        if (list.contains(search)) {
            System.out.println("Contact Found: " + search);
        }
        else {
            System.out.println("Contact Not Found: " + search);
        }
        int index = list.indexOf(oldName);
        if (index != -1) {
            list.set(index, newName);
            System.out.println("Contact Updated Successfully");
        }
        if (list.remove(delete)) {
            System.out.println("Contact Deleted Successfully");
        }
        System.out.println("Final Contacts: " + list);
    }
}
