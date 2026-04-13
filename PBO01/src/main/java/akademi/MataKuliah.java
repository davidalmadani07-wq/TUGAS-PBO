
package akademi;


public class MataKuliah {
    public String kodeMK;
    public String namaMK;
    
    public MataKuliah(String kodeMK, String namaMK){
        this.kodeMK = kodeMK;
        this.namaMK = namaMK;
    }
    public void tampilData(){
        System.out.println("===Data Mata Kuliah===");
        System.out.println("Kode MK\t\t:" + this.kodeMK);
        System.out.println("Nama MK\t\t:" + this.namaMK);
        System.out.println("======================================");
    }
    
}

