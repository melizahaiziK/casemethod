import java.util.Scanner;
public class casemethod {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== INPUT DATA MAHASISWA =====");
        System.out.print("Nama  : ");
        String nama = sc.nextLine().trim();
        System.out.print("NIM   : ");
        String NIM = sc.nextLine().trim();
        System.out.println(" ");

           System.out.println("--- Mata kuliah 1: Algoritma dan Pemrogaman ---"); 
           System.out.print("UTS 1   : ");
           int UTS1 = sc.nextInt();
           System.out.print("UAS 1   : ");
           int UAS1 = sc.nextInt();
           System.out.print("Tugas 1 : ");
           int Tugas1 = sc.nextInt();
           System.out.println(" ");

           System.out.println("--- Mata Kuliah 2: Struktur data ---");
           System.out.print("UTS 2   : ");
           int UTS2 = sc.nextInt();
           System.out.print("UAS 2   : ");
           int UAS2 = sc.nextInt();
           System.out.print("Tugas 2 : ");
           int Tugas2 = sc.nextInt();
           System.out.println(" ");

               System.out.println("================== HASIL PENILAIAN AKADEMIK ==================");
               System.out.println("Nama  : " +nama);
               System.out.println("NIM   : " +NIM);
               System.out.println(" ");

               double Nilaiakhirmatkul1 = (UTS1*0.30) + (UAS1*0.40) + (Tugas1*0.30);
               double Nilaiakhirmatkul2 = (UTS2*0.30) + (UAS2*0.40) + (Tugas2*0.30);
               double RatarataNilaiakhir = (Nilaiakhirmatkul1+Nilaiakhirmatkul2)/2.00;

               int Nilaiangka1 = (int) Nilaiakhirmatkul1;
               String pesan1 =" ";
               if (Nilaiangka1 >= 80 && Nilaiangka1 <= 100) {
                  pesan1 = "A";
               } else if (Nilaiangka1 > 73 && Nilaiangka1 >= 80) {
                  pesan1 = "B+";
               } else if (Nilaiangka1 > 65 && Nilaiangka1 >= 73) {
                     pesan1 = "B";
               } else if (Nilaiangka1 > 60 && Nilaiangka1 >= 65) {
                     pesan1 = "C+";
               } else if (Nilaiangka1 > 50 && Nilaiangka1 >= 60) {
                     pesan1 = "C";
               } else if (Nilaiangka1 > 39 && Nilaiangka1 >= 50) {
                     pesan1 = "D";
               } else if (Nilaiangka1 > 39) {
                     pesan1 = "E";
               } 

               int Nilaiangka2 = (int) Nilaiakhirmatkul2;
               String pesan2 =" ";
               if (Nilaiangka2 >= 80 && Nilaiangka2 <= 100) {
                  pesan2 = "A";
               } else if (Nilaiangka2 > 73 && Nilaiangka2 >= 80) {
                  pesan2 = "B+";
               } else if (Nilaiangka2 > 65 && Nilaiangka2 >= 73) {
                  pesan2 = "B";
               } else if (Nilaiangka2 > 60 && Nilaiangka2 >= 65) {
                  pesan2 = "C+";
               } else if (Nilaiangka2 > 50 && Nilaiangka2 >= 60) {
                  pesan2 = "C";
               } else if (Nilaiangka2 > 39 && Nilaiangka2 >= 50) {
                  pesan2 = "D";
               } else if (Nilaiangka2 > 39) {
                  pesan2 = "E";
               }
               
               String Matkul1 = " ";
               String Matkul2 = " ";
               String Semester = " ";
               int Status = (int)Nilaiakhirmatkul1;
               if (Nilaiakhirmatkul1 >= 60) { 
                  Matkul1 = "LULUS";
                  if (Nilaiakhirmatkul2 >= 60) {
                     Matkul2 = "LULUS";
                     if (RatarataNilaiakhir >= 70) {
                        Semester = "LULUS (rata rata >=70)";
                      } else {
                         Matkul1 = "TIDAK LULUS";
                      }
                     }  else {
                        Matkul2 = "TIDAK LULUS";
                     }
                     } else { 
                        Semester = "TIDAK LULUS (rata rata kurang)";
               }

                  System.out.println("Mata Kuliah                  UTS         UAS       Tugas     Nilai Akhir     Nilai Huruf        Status");
                  System.out.println("----------------------------------------------------------------------------------------");
                  System.out.println("Algoritma Pemrogaman"         +"         "  +UTS1 +"          "  +UAS1 +"         "  +Tugas1 +"          "  +Nilaiakhirmatkul1 +"              "  +pesan1 +"             "  +Matkul1);
                  System.out.println("Struktur Data       "         +"         "  +UTS2 +"          "  +UAS2 +"         "  +Tugas2 +"          "  +Nilaiakhirmatkul2 +"              "  +pesan2 +"             "  +Matkul2);
                  System.out.println("Rata-Rata Nilai AKhir : " + RatarataNilaiakhir);
                  System.out.println("Status Semester       : " + Semester);
            
     }
}
