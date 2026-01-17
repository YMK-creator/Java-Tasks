import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MyLinkedList<Integer> list1 = new MyLinkedList<>();

        do {
            Integer x;
            Scanner sc = new Scanner(System.in);
            x = sc.nextInt();
            list1.addLast(x);
        } while (list1.size() != 10);
        list1.print();

        MyLinkedList<String> list2 = new MyLinkedList<>();

        do {
            String str;
            Scanner sc = new Scanner(System.in);
            str = sc.nextLine();
            list2.addFirst(str);
        } while (list2.size() != 10);
        list2.print();
    }
}