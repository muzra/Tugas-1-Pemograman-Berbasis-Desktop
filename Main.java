import java.util.Scanner;

// Class Menu
class Menu {
    String nama;
    int harga;
    String kategori;

    Menu(String nama, int harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Menu[] daftarmenu = {
            new Menu("Nasi Goreng", 15000, "Makanan"),
            new Menu("Ayam Bakar", 20000, "Makanan"),
            new Menu("Nasi Putih", 10000, "Makanan"),
            new Menu("Mie Goreng", 12000, "Makanan"),           
            
            new Menu("Es Teler", 5000, "Minuman"),
            new Menu("Es Kelapa", 7000, "Minuman"),
            new Menu("Es Teh", 5000, "Minuman"),
            new Menu("Es Jeruk", 7000, "Minuman")
        };

        // Menampilkan menu
        System.out.println("====== Daftar Menu =======");
        for (int i = 0; i < daftarmenu.length; i++) {
            if (daftarmenu[i].kategori.equals("Makanan") || daftarmenu[i].kategori.equals("Minuman")) {
                System.out.println(daftarmenu[i].nama + " - Rp " + daftarmenu[i].harga
                    
                );
            }
        }
        // Soal nomor 2

        String[] pesanan = new String[4];
        int[] jumlah = new int[4];
        int[] totalItem = new int[4];

        int total = 0;
        int index = 0;

        String pilihan = "y";

        while(pilihan.equalsIgnoreCase("y") && index < 4) {
            System.out.print("Masukkan nama menu: ");
            pesanan[index] = input.nextLine();
            System.out.print("Masukkan jumlah: ");
            jumlah[index] = input.nextInt();
            input.nextLine(); 

            // Mengecek Menu
            for (int j = 0; j < daftarmenu.length; j++) {
               if(pesanan[index].equalsIgnoreCase(daftarmenu[j].nama)) {
                    totalItem[index] = daftarmenu[j].harga * jumlah[index];
                    total += totalItem[index];

                 System.out.println("Harga Menu: Rp " + daftarmenu[j].harga);
                 System.out.println("Total Harga: Rp " + totalItem[index]);

                }
            }
            System.out.print("Apakah Anda ingin memesan lagi? (y/n): :" );
            pilihan = input.nextLine();
            index++;
            
        }
        // Soal nomor 3 dan 4
        //pajak 
        int pajak = total * 10 / 100;

        //Biaya Pelayanan
        int Pelayanan = 20000;

        //Diskon
        int diskon = 0;
        if (total > 100000) {
            diskon = total * 10 / 100;
        }
        //promo minuman
        int promoMinuman = 0;
        if (total > 50000) {
          for (int i = 0; i <index; i++){
            
             switch(pesanan[i]) {
                case "Es Teler":
                    promoMinuman = 5000;
                    break;
                case "Es Kelapa":
                    promoMinuman = 7000;
                    break;
                case "Es Teh":
                    promoMinuman = 5000;
                    break;
                case "Es Jeruk":                    promoMinuman = 7000;
                    break;
                    default:
                        promoMinuman = promoMinuman;
             
        }
    }
}
//Total bayar
int totalBayar = total + pajak + Pelayanan - diskon - promoMinuman;

System.out.println("==============================");
System.out.println("STRUK PEMBAYARAN:");
System.out.println("==============================");
for (int i = 0; i < index; i++) {
    System.out.println(pesanan[i] + " x " + jumlah[i] + " = Rp " + totalItem[i]);
}
System.out.println("==============================");
System.out.println("Total           : Rp " + total);
System.out.println("Pajak (10%)     : Rp " + pajak);
System.out.println("Biaya Pelayanan : Rp " + Pelayanan);
System.out.println("Diskon          : Rp " + diskon);
System.out.println("Promo Minuman   : Rp " + promoMinuman);
System.out.println("==============================");
System.out.println("Total Bayar     : Rp " + totalBayar);
System.out.println("==============================");
System.out.println("Terima kasih atas pesanan Anda!Na");
System.out.println("==============================");
    }
}