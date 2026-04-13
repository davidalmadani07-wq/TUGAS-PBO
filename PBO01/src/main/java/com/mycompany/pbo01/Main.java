package com.mycompany.pbo01;

import akademi.MataKuliah;

public class Main {
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa("2410010487", "M. David Almadani", 3.75, 4);
        
        MataKuliah mk = new MataKuliah("MK01", "PBO");
        
        mhs.tampilData();
        
       
        mk.tampilData();
        
        
    }
}