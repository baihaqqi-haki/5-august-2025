import java.util.Scanner;

public class BelanjaBarangBaki{
public static void main(String[] args) {
    Scanner input = new Scanner (System.in);
    System.out.println("masukan nama barang");
    String barang1 = input.nextLine();
    System.out.println("masukan harga "+barang1);
    double harga1 = input.nextDouble();
    System.out.println("masukan nama barang");
    String barang2 = input.next();
    System.out.println("masukan harga "+barang2);
    double harga2 = input.nextDouble();

    System.out.println("nama barang "+barang1 + "harga: "+harga1);
    System.out.println("nama barang "+barang2 + "harga: "+harga2);
    
}
}
