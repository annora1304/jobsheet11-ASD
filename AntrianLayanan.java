import java.util.LinkedList;
public class AntrianLayanan {
    private LinkedList<Mahasiswa> queue = new LinkedList<>();
    private int kapasitas;

    public AntrianLayanan(int kapasitas) {
        this.kapasitas = kapasitas;
    }
    public boolean isEmpty() {
        return queue.isEmpty();
    }
    public boolean isFull() {
        return queue.size() >= kapasitas;
    }
    public void enqueue(Mahasiswa mhs) {
        if (isFull()) {
            System.out.println("Antrian penuh! Tidak dapat menambahkan mahasiswa.");
        } else {
            queue.addLast(mhs);
            System.out.println("Mahasiswa berhasil ditambahkan ke antrian.");
        }
    }
    public Mahasiswa dequeue() {
        if (isEmpty()) {
            System.out.println("Antrian kosong! Tidak ada mahasiswa untuk dipanggil.");
            return null; 
        } else {
            Mahasiswa mhs = queue.removeFirst();
            System.out.println("Mahasiswa yang dipanggil: " + mhs);
            return mhs;
        }
    }
    public void tampilkanAntrian() {
        if (isEmpty()) {
            System.out.println("Antrian kosong!");
        } else {
            System.out.println("Daftar mahasiswa dalam antrian:");
            int i = 1;
            for (Mahasiswa mhs : queue) {
                System.out.println(i + ". " + mhs);
                i++;
            }
        }
    }
    public Mahasiswa tampilkanTerdepan() {
        if (!isEmpty()) {
            System.out.println("Mahasiswa terdepan: " + queue.getFirst());
            return queue.getFirst();
        } else {
            System.out.println("Antrian kosong.");
            return null; 
        }
    }
    public Mahasiswa tampilkanTerakhir() {
        if (!isEmpty()) {
            System.out.println("Mahasiswa terakhir: " + queue.getLast());
            return queue.getLast();
        } else {
            System.out.println("Antrian kosong.");
            return null; 
        }
    }
    public void kosongkanAntrian() {
        queue.clear();
        System.out.println("Antrian berhasil dikosongkan.");
    }
    public int jumlahAntrian() {
        System.out.println("Jumlah mahasiswa dalam antrian: " + queue.size());
        return queue.size();
    }
    public int getKapasitas() {
        return kapasitas;
    }
}