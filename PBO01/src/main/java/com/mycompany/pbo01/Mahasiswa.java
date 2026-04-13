package com.mycompany.pbo01;

public class Mahasiswa {
    public String npm;
    public String nama;
    public double ipk;
    public int semester;
    
    public Mahasiswa(String npm, String nama, double ipk, int semester){
    this.npm = npm ;
    this.nama = nama;
    this.ipk = ipk ;
    this.semester = semester;
    }
    public void tampilData(){
        System.out.println("===Data Mahasiswa===");
        System.out.println("NPM\t\t:" + npm);
        System.out.println("Nama\t\t:" + nama);
        System.out.println("IPK\t\t:" + ipk);
        System.out.println("Semester\t:" + semester);
    }
    
}