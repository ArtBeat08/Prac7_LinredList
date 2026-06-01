public class Main {

    public static void main(String[] args) {

        MyLinkedList list = new MyLinkedList();

        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        System.out.println("Початковий список:");
        list.printList();

        list.addFirst(5);

        System.out.println("Після addFirst(5):");
        list.printList();

        list.add(2, 15);

        System.out.println("Після add(2, 15):");
        list.printList();

        System.out.println("Елемент з індексом 2:");
        System.out.println(list.get(2));

        System.out.println("Size = " + list.size());
        System.out.println("Capacity = " + list.capacity());

        list.remove(1);

        System.out.println("Після remove(1):");
        list.printList();

        list.clear();

        System.out.println("Після clear():");
        list.printList();

        System.out.println("Size = " + list.size());
    }
}