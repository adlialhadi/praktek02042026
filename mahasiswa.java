/*
 *  NAMA ADLI AL HADI
 *  NIM 2501081004
 */
package com.mycompany.praktek02042026;

/**
 *
 * @author adli al hadi
 */
public class mahasiswa {
    
   String nama;
   String nobp;
   double tugas,UTS,UAS;
   
   mahasiswa(){
   }
   
   mahasiswa(double tgs,double uts,double uas){
       tugas=tgs;
       UTS=uts;
       UAS=uas;
   }
   double NilaiAkhir(){
       return((0.25 * tugas) + (0.35 *UTS)+ (0.40 *UAS));
   }
   void TampilData(){
       System.out.println("Nilai TUGAS"+tugas);
       System.out.println("Nilai UAS= "+UAS);
       System.out.println("Nilai UTS= "+UTS);
       System.out.println("Total nilai  akhir mahasiswa= "+NilaiAkhir());
   }
    
}
