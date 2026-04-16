import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Simulasi Input Mahasiswa
        System.out.print("Masukkan Nama Mahasiswa: ");
        String sName = scanner.nextLine();
        System.out.print("Masukkan Alamat Mahasiswa: ");
        String sAddress = scanner.nextLine();
        
        Student mhs = new Student(sName, sAddress);
        mhs.addCourseGrade("PBO", 95);
        mhs.addCourseGrade("AI", 88);

        // Simulasi Input Dosen
        System.out.print("\nMasukkan Nama Dosen: ");
        String tName = scanner.nextLine();
        System.out.print("Masukkan Alamat Dosen: ");
        String tAddress = scanner.nextLine();
        
        Teacher dosen = new Teacher(tName, tAddress);
        dosen.addCourse("Pemrograman Berorientasi Objek");

        // Tampilkan Output
        System.out.println("\n--- Hasil Simulasi ---");
        System.out.println(mhs.toString());
        mhs.printGrades();
        System.out.println("Rata-rata Nilai: " + mhs.getAverageGrade());
        
        System.out.println(dosen.toString());

        scanner.close();
    }
}