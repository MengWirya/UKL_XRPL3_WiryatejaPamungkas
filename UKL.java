import java.util.Scanner;
import java.util.ArrayList;

public class UKL {
    public static void main(String[] args) {
        clearScreen();
        Scanner scanner = new Scanner(System.in);

        int opsi;

        System.out.println("UKL - Praktikum Pemrograman");
        System.out.println("============================");
        System.out.println("1. Deret Fibonacci");
        System.out.println("2. Pola");
        System.out.println("3. Penghitung Faktorial");
        System.out.println("4. Game Tebak Angka");
        System.out.println("5. Frekuensi angka dalam array");
        System.out.println("6. Penghitung Penggunaan Listrik");
        System.out.println("7. Laba Rugi Photobooth");
        System.out.print("Pilih opsi :");
        opsi = scanner.nextInt();
        scanner.nextLine();

        switch (opsi) {
            case 1:
                Soal1();
                break;
            case 2:
                Soal2();
                break;
            case 3:
                Soal3();
                break;
            case 4:
                Soal4();
                break;
            case 5:
                Soal5();    
                break;
            case 6:
                Soal6();
                break;
            case 7:
                Soal7();
                break;                        
            default:
                break;
        }
        scanner.close();
    }

    public static void Soal1() {
        clearScreen();
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nMasukkan jumlah deret Fibonacci yang diinginkan: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        int DeretFibonnaci[] = new int[n];
        
        
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                DeretFibonnaci[i] = 1;
            } else if (i == 1) {
                DeretFibonnaci[i] = 1;
            } else {
                DeretFibonnaci[i] = DeretFibonnaci[i - 1] + DeretFibonnaci[i - 2];
            }
            System.out.print(DeretFibonnaci[i] + " ");
        }

        int jumlahGenap = 0;
        int jumlahGanjil = 0;

        for (int i = 0; i < n; i++) {
            if (DeretFibonnaci[i] % 2 == 0) {
                jumlahGenap++;
            } else {
                jumlahGanjil++;
            }
        }

        System.out.println("\nJumlah bilangan genap: " + jumlahGenap);
        System.out.println("Jumlah bilangan ganjil: " + jumlahGanjil);

        int jumlah = 0;

        for (int i = 0; i < DeretFibonnaci.length; i++) {
            jumlah += DeretFibonnaci[i];
        }

        System.out.println("Jumlah dari deret fibonnaci : " + jumlah);
        scanner.close();
    }

    public static void Soal2() {
        clearScreen();
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nSoal 2");
        System.out.println("Pola");

        System.out.print("Masukan jenis Pola : ");
        String JenisPola = scanner.nextLine();

        switch (JenisPola) {
            case "I":
                for (int i = 1; i <= 50; i++) {
                if(i==1) {
                       System.out.println(i + ". Aku Senang");
                    } else if (i % 3 == 0) {
                        System.out.println(i + ". Saya Moklet");
                    } else if (i % 2 == 0) {
                        System.out.println(i + ". Saya Wikusama");
                    } else {
                        System.out.println(i + ". Saya Angkatan 33");
                    }
                }
                break;
            case "D":
                for (int i = 50; i >= 1; i--) {
                if(i==1) {
                       System.out.println(i + ". Aku Senang");
                    } else if (i % 3 == 0) {
                        System.out.println(i + ". Saya Moklet");
                    } else if (i % 2 == 0) {
                        System.out.println(i + ". Saya Wikusama");
                    } else {
                        System.out.println(i + ". Saya Angkatan 33");
                    }
                }
                break;
            default:
                break;
        }
        scanner.close();

                
    }

    public static void Soal3() {
        clearScreen();
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nSoal 3");
        System.out.println("Penghitung Faktorial");
        System.out.print("Masukkan angka untuk menghitung faktorial: ");
        int angka = scanner.nextInt();
        scanner.nextLine();

        int HasilFaktorial = 1;

        for (int i = 1; i <= angka; i++) {
            HasilFaktorial = HasilFaktorial * i;
        }

        for (int i = 1; i <= angka; i++) {
            if (i == angka) {
                System.out.print(i + " = ");
            } else {
                System.out.print(i + " X ");
            }
        }

        System.out.println(HasilFaktorial);
        scanner.close();
    }

    public static void Soal4() {
        clearScreen();
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nSoal 4");
        System.out.println("Tebak Angka");

        int AngkaRandom = (int) (Math.random() * 99) + 1;
        int tebakan;
        ArrayList<Integer> history = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            System.out.print("Tebak angka antara 1-100: ");
            tebakan = scanner.nextInt();
            scanner.nextLine();
            history.add(tebakan);

            if (tebakan == AngkaRandom) {
                System.out.println("Selamat! Tebakan Anda benar.");
            } else if (tebakan > AngkaRandom) {
                System.out.println("Tebakan Anda terlalu tinggi.");
            } else {
                System.out.println("Tebakan Anda terlalu rendah.");
            }
        }

        System.out.println("Riwayat tebakan Anda: " + history);
        scanner.close();
    }

    public static void Soal5() {
        clearScreen();
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nSoal 5");
        System.out.println("Penghitung frekuensi angka dalam array");
        System.out.print("\nMasukan panjang array : ");
        int panjangArray = scanner.nextInt();
        scanner.nextLine();

        int[] arrayAngka = new int[panjangArray];
        Boolean[] sudahDihitung = new Boolean[panjangArray];
        
        for (int i = 0; i < panjangArray; i++) {
            System.out.print("Masukan angka ke-" + (i + 1) + ": ");
            arrayAngka[i] = scanner.nextInt();
            scanner.nextLine();
        }


        int PosisiAngkaTerbesar = 0;
        int FrekuensiAngkaTerbesar = 0;
        int PosisiAngkaTerkecil = 0;
        int FrekuensiAngkaTerkecil = Integer.MAX_VALUE;

        for (int i = 0; i < panjangArray; i++) {
            if (sudahDihitung[i] != null && sudahDihitung[i]) {
                continue;
            }
            int frekuensi = 1;
            for (int j = i + 1; j < panjangArray; j++) {
                if (arrayAngka[i] == arrayAngka[j]) {
                    frekuensi++;
                    sudahDihitung[j] = true;
                }
            }
            System.out.println("Angka " + arrayAngka[i] + " muncul sebanyak " + frekuensi + " kali.");
            sudahDihitung[i] = true;

            if (frekuensi > FrekuensiAngkaTerbesar) {
                FrekuensiAngkaTerbesar = frekuensi;
                PosisiAngkaTerbesar = arrayAngka[i];
            }

            if (frekuensi < FrekuensiAngkaTerkecil) {
                FrekuensiAngkaTerkecil = frekuensi;
                PosisiAngkaTerkecil = arrayAngka[i];
            }
        }

        System.out.print("Masukan apakah kamu ingin angka dengan frekuensi terbesar atau angka dengan frekuensi terkecil: ");
        String Pilihan = scanner.nextLine();
        if (Pilihan.equalsIgnoreCase("terbesar")) {
            System.out.println("Angka yang paling sering muncul adalah " + PosisiAngkaTerbesar + " dengan frekuensi " + FrekuensiAngkaTerbesar + " kali.");
        } else {
            System.out.println("Angka yang paling jarang muncul adalah " + PosisiAngkaTerkecil + " dengan frekuensi " + FrekuensiAngkaTerkecil + " kali.");
        }
        scanner.close();
    }

    public static void Soal6() {
        clearScreen();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Soal 6 - History Pemimjaman Buku");
        System.out.print("Masukan jumlah pengguna listrik: ");
        int JumlahPengguna = scanner.nextInt();
        scanner.nextLine();
        Object[][] history = new Object[JumlahPengguna][3];

        for (int i = 0; i < JumlahPengguna; i++) {
            System.out.print("\nMasukan nama pelanggan: ");
            history[i][0] = scanner.nextLine();
            System.out.print("Masukan Golongan listrik Pelanggan (A/B/C): ");
            history[i][1] = scanner.nextLine();
            System.out.print("Masukan pemakaian listrik (kWh): ");
            history[i][2] = scanner.nextInt();
            scanner.nextLine();
        }

        for (int i = 0; i < JumlahPengguna; i++) {
            System.out.println("\nData Peminjaman ke-" + (i + 1));
            System.out.println("Nama Pelanggan: " + history[i][0]);
            System.out.println("Golongan Listrik: " + history[i][1]);
            if (history[i][1].equals("a") || history[i][1].equals("A")) {
                System.out.println("Tarif per kWh: Rp 1200");
            } else if (history[i][1] == "b" || history[i][1] == "B") {
                System.out.println("Tarif per kWh: Rp 1500");
            } else if (history[i][1] == "c" || history[i][1] == "C") {
                System.out.println("Tarif per kWh: Rp 1800");   
            } else {
                System.out.println("Golongan listrik tidak valid.");
            }
            System.out.println("Pemakaian Listrik (kWh): " + history[i][2]);

            int TotalTagihan = 0;
            if (history[i][1].equals("a") || history[i][1].equals("A")) {
                TotalTagihan = 1200 * (int) history[i][2];
            } else if (history[i][1].equals("b") || history[i][1].equals("B")) {
                TotalTagihan = 1500 * (int) history[i][2];
            } else if (history[i][1].equals("c") || history[i][1].equals("C")) {
                TotalTagihan = 1800 * (int) history[i][2];
            }
            System.out.println("Total Tagihan sebelum denda: Rp. " + TotalTagihan);            


            double TotalSetelahDenda = 0;
            if ((int) history[i][2] > 500 && (history[i][1].equals("a") || history[i][1].equals("A"))) {
                System.out.println("Pelanggan dikenakan denda karena pemakaian melebihi 500 kWh.");
                TotalSetelahDenda = TotalTagihan + (0.1 * TotalTagihan);
                System.out.println("Total Tagihan setelah denda: Rp " + TotalSetelahDenda);
            } else if ((int) history[i][2] > 500 && (history[i][1].equals("b") || history[i][1].equals("B"))) {
                System.out.println("Pelanggan dikenakan denda karena pemakaian melebihi 500 kWh.");
                TotalSetelahDenda = TotalTagihan + (0.2 * TotalTagihan);
                System.out.println("Total Tagihan setelah denda: Rp " + TotalSetelahDenda);
            } else if ((int) history[i][2] > 500 && (history[i][1].equals("c") || history[i][1].equals("C"))) {
                System.out.println("Pelanggan dikenakan denda karena pemakaian melebihi 500 kWh.");
                TotalSetelahDenda = TotalTagihan + (0.3 * TotalTagihan);
                System.out.println("Total Tagihan setelah denda: Rp " + TotalSetelahDenda);
            } else {
                System.out.println("Pelanggan tidak dikenakan denda.");
                TotalSetelahDenda = TotalTagihan;
                System.out.println("Total Tagihan: Rp " + TotalSetelahDenda);
            }
        }
        scanner.close();
    }

    public static void Soal7() {
        clearScreen();
        System.out.println("Latihan 7 - Penghitung Laba dan Rugi Photobooth");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukan banyaknya paket yang dijual: ");
        int BanyakPaket = scanner.nextInt();
        scanner.nextLine();
        Object[][] transaksi = new Object[BanyakPaket][4];

        for (int i = 0; i < BanyakPaket; i++) {
            System.out.print("\nMasukan jenis paket: ");
            transaksi[i][0] = scanner.nextLine();
            System.out.print("Masukan biaya produksi per event: ");
            transaksi[i][1] = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Masukan harga jual per event: ");
            transaksi[i][2] = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Masukan jumlah event terjual: ");
            transaksi[i][3] = scanner.nextInt();
            scanner.nextLine();
        }

        Object[][] laporan = new Object[BanyakPaket][5];
        for (int i = 0; i < BanyakPaket; i++) {
            laporan[i][0] = transaksi[i][0];
            int hargaProduksi = (int) transaksi[i][1];
            int hargaJual = (int) transaksi[i][2];
            int jumlahTerjual = (int) transaksi[i][3];

            int totalProduksi = hargaProduksi * jumlahTerjual;
            int totalPendapatan = hargaJual * jumlahTerjual;
            int labaRugi = totalPendapatan - totalProduksi;

            laporan[i][1] = totalProduksi;
            laporan[i][2] = totalPendapatan;
            laporan[i][3] = labaRugi;
            laporan[i][4] = (labaRugi >= 0) ? "Laba" : "Rugi";
        }

        System.out.println("\nLaporan Penjualan Event:");
        System.out.printf("%-15s %-15s %-15s %-15s %-10s%n", "Nama Paket", "Total Biaya", "Total Pendapatan", "Laba/Rugi", "Status");
        for (int i = 0; i < BanyakPaket; i++) {
            System.out.printf("%-15s Rp %-13d Rp %-13d Rp %-13d %-10s%n", laporan[i][0], laporan[i][1], laporan[i][2], laporan[i][3], laporan[i][4]);
        }

        int totalLabaRugi = 0;
        System.out.print("\nTotal Laba/Rugi Keseluruhan:");
        for (int i = 0; i < BanyakPaket; i++) {
            totalLabaRugi += (int) laporan[i][3];
        }
        System.out.print("Rp " + totalLabaRugi);

        System.out.print("\nPaket dengan laba tertinggi:");
        for (int i = 0; i < BanyakPaket; i++) {
            if (laporan[i][4].equals("Laba")) {
                int labaTertinggi = (int) laporan[i][3];
                String namaPaket = (String) laporan[i][0];
                for (int j = 0; j < BanyakPaket; j++) {
                    if (laporan[j][4].equals("Laba") && (int) laporan[j][3] > labaTertinggi) {
                        labaTertinggi = (int) laporan[j][3];
                        namaPaket = (String) laporan[j][0];
                    }
                }
                System.out.println(namaPaket + " dengan laba Rp " + labaTertinggi);
                break;
            }
        }
        
        System.out.println("\nPaket dengan rugi tertinggi");
        for (int i = 0; i < BanyakPaket; i++) {
            if (laporan[i][4].equals("Rugi")) {
                int RugiTertinggi = (int) laporan[i][3];
                String namaPaket = (String) laporan[i][0];
                for (int j = 0; j < BanyakPaket; j++) {
                    if (laporan[j][4].equals("Rugi") && (int) laporan[j][3] < RugiTertinggi) {
                        RugiTertinggi = (int) laporan[j][3];
                        namaPaket = (String) laporan[j][0];
                    }
                }
                System.out.println(namaPaket + " dengan laba Rp " + RugiTertinggi);
                break;
            }
        }

        scanner.close();
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}    