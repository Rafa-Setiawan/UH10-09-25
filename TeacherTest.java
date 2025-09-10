public class TeacherTest {
     public static void main(String[] args) {
        // Membuat objek Teacher
        Teacher teacher1 = new Teacher("Matematika", "Ibu Sari", 5000000.0, 35);

        // Menampilkan data
        teacher1.print();

        // Mengubah data menggunakan setter
        teacher1.setName("Ibu Ani");
        teacher1.setSalary(6000000.0);

        // Menampilkan data setelah perubahan
        System.out.println("\nSetelah diubah:");
        teacher1.print();

        // Mengakses data menggunakan getter
        System.out.println("\nNama guru adalah: " + teacher1.getName());
    }
}
     

    

