//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] angka = {43, 5, 9, 42, 6, 11, 41, 36, 16, 35, 14, 30, 25, 7, 13, 100, 12, 70, 24, 40};

        SingleLinkedList list = new SingleLinkedList();

        // a. Insert semua deretan angka dan tampilkan
        for (int num : angka) {
            list.insertLast(num);
        }
        System.out.print("List awal: ");
        list.display();

        // b. Insert angka 15 setelah angka 12
        list.insertAfter(12, 15);
        System.out.print("Setelah insert 15 setelah 12: ");
        list.display();

        // c. Delete angka 24
        list.deleteByValue(24);
        System.out.print("Setelah delete 24: ");
        list.display();
    }
}