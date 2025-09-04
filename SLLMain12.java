public class SLLMain12 {
    public static void main(String[] args) {
        SingleLinkedList12 sll = new SingleLinkedList12();

        Mahasiswa12 mhs1 = new Mahasiswa12("21212203", "Dirga", "SIB-4D", 3.6);
        Mahasiswa12 mhs2 = new Mahasiswa12("22212202", "Cintia", "SIB-3C", 3.5);
        Mahasiswa12 mhs3 = new Mahasiswa12("23212201", "Bimon", "SIB-2B", 3.8);
        Mahasiswa12 mhs4 = new Mahasiswa12("24212200", "Alvaro", "SIB-1A", 4.0);

        System.out.println("data index 1: ");
        sll.getData(1);

        System.out.println("data mahasiswa an Bimon berada pada index : " + sll.indexOf("bimon"));
        System.out.println();


        sll.removeFirst();
        sll.removeLast();
        sll.print(); 
        sll.print();
        sll.addFirst(mhs4);
        sll.print();
        sll.addLast(mhs1);
        sll.print();
        sll.insertAfter("Dirga", mhs3);
        sll.insertAt(2, mhs2);
        sll.print();
        sll.removeAt(0);
        sll.print();
    }
}   