/*
 * NAMA ADLI AL HADI
 * NIM 2501081004
 */
package com.mycompany.praktek02042026;

/**
 *
 * @author adli al hadi
 */
import java.util.Scanner;
public class mainpersegeiPanjang {
     public static  void main(String[]args){
        
        persegeiPanjang pp1 = new persegeiPanjang();
        pp1.panjang=10;
        pp1.lebar=7;
        System.out.println("akses method dalam main class ");
        System.out.println("Luas persegi panjang= "+pp1.HitungLuas());
        System.out.println("Keliling persegi panjang= "+pp1.HitungKel());
        
        System.out.println();
        pp1.TampilData();
        
        //object pp2 menggunakan constructor 2
        System.out.println("Object 2 menggunakan constructor 2 ");
        persegeiPanjang pp2 = new persegeiPanjang(19,20);
        System.out.println("akses method dalam main class ");
        System.out.println("Luas persegi panjang= "+pp2.HitungLuas());
        System.out.println("Keliling  persegi panjang=  "+pp2.HitungKel());
        
        System.out.println();
        pp1.TampilData();
        //object pp3 menggunakan constructor 2
        System.out.println("\nObject 3 menggunakan constructor 3");
        System.out.println("Panjang dan Lebar input user");
        
        
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan panjang= ");
        int p=input.nextInt();
        
        System.out.print("Masukkan lebar= ");
        int l=input.nextInt();
        
        persegeiPanjang pp3 = new persegeiPanjang(p,l);
        pp3.TampilData();
        
        
    }
}
