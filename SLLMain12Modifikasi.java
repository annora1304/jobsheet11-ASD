import java.util.Scanner;
public class SLLMain12Modifikasi {
    public static void main(String[] args) {
        SingleLinkedList12 sll = new SingleLinkedList12();
        Scanner scanner = new Scanner(System.in);

        
            System.out.print("Masukkan NIM (atau ketik 'exit' untuk berhenti): ");
            String nim = scanner.nextLine();
            if (nim.equalsIgnoreCase("exit")) {
            }

            System.out.print("Masukkan Nama: ");
            String nama = scanner.nextLine();

            System.out.print("Masukkan Kelas: ");
            String kelas = scanner.nextLine();

            System.out.print("Masukkan IPK: ");
            double ipk = scanner.nextDouble();
            scanner.nextLine(); 
            Mahasiswa12 mhs = new Mahasiswa12(nim, nama, kelas, ipk);
            sll.addLast(mhs); 
            sll.print(); 
        }
    }

