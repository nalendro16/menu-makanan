import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String[] menu = {"Soto", "Rawon", "Pecel", "Bakso", "Siomay"};
        int[] harga = {15000, 20000, 10000, 12500, 25000};
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Menu makanan yang dipesan (contoh: Soto 1 Rawon 2 atau Soto): ");
        String input = scanner.nextLine();
        String[] itemPesanan = input.split(" ");
        System.out.println("\nOutput :");
        System.out.println("Total Seluruh Menu:");
        int totalSeluruh = 0;

        for (int i = 0; i < itemPesanan.length; i += 2) {
            String namaPesanan = itemPesanan[i];
            
            
            int jumlahPorsi = 1; 
            if (i + 1 < itemPesanan.length) {
                jumlahPorsi = Integer.parseInt(itemPesanan[i + 1]);
            }
            
            int iMenu = -1;
            for (int j = 0; j < menu.length; j++) {
                if (menu[j].equalsIgnoreCase(namaPesanan)) {
                    iMenu = j;
                    break;
                }
            }

            if (iMenu != -1) {
                int hargaSatuan = harga[iMenu];
                int subTotal = hargaSatuan * jumlahPorsi;
                totalSeluruh += subTotal;

                System.out.println("✓ " + menu[iMenu] + " @" + hargaSatuan + " * " + jumlahPorsi + " = " + subTotal);
            } else {
                System.out.println("✕ Menu '" + namaPesanan + "' tidak terdaftar.");
            }
        }

        System.out.println("Total = " + totalSeluruh);        
        scanner.close();
    }
}