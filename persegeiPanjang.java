/*
 * NAMA ADLI AL HADI
 * NIM 2501081004
 */
package com.mycompany.praktek02042026;

/**
 *
 * @author adli al hadi
 */
public class persegeiPanjang {///public acces modifier
    //atribut variabel
        int panjang;
        int lebar;
       
        
        //constructor kosong   
        persegeiPanjang){
            
        }
        
        //constructor 2-overloading
        persegeiPanjangint p, int l){
            panjang=p;
            lebar=l;
            
        }
        
        //method dengan nilai kembalian
        int HitungLuas(){
            return(panjang*lebar);
        }
         
        int HitungKel(){
            return(2*(panjang+lebar));
        }
        
        void TampilData(){
            System.out.println("Panjang persegi panjang= "+panjang);
            System.out.println("Lebar persegi panjang= "+lebar);
            System.out.println("Luas persegi panjang= "+HitungLuas());
            System.out.println("Keliling persegi panjang= "+HitungKel());
        }
    
}
