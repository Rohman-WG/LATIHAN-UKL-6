package latihanukl;
//latihan utk membuat matriks
//soal sulit 6
import java.util.Scanner;
public class matrikssoal6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan jumlah baris matriks: ");
        int baris = input.nextInt();
        System.out.println("Masukkan jumlah kolom matriks: ");
        int kolom = input.nextInt();

        int[][] matriks = new int[baris][kolom];

        // Input elemen matriks
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Masukkan elemen matriks[" + i + "][" + j + "]: ");
                matriks[i][j] = input.nextInt();
            }
        }

        // Menampilkan matriks
        System.out.println("Matriks yang dimasukkan:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print(matriks[i][j] + "\t");
            }
            System.out.println();
        }
        input.close();
    }
}
