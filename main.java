import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter A Size  Of Array: ");
        int size = sc.nextInt();

        CircularArray ca = new CircularArray(size);
        ca.add(55);
        ca.add(56);
        ca.add(57);
        ca.remove();
        ca.display();
        ca.remove();
        ca.display();

        System.out.print("Enter A Search: ");
        int key = sc.nextInt();
        ca.search(key);
    }
}