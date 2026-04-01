import java.util.*;

public abstract class HocBong{
protected String maHB;
protected String tenSV;
protected double diemTB;
protected double giaTriHB;

public HocBong(){

}

public HocBong(String maHB, String tenSV, double diemTB, double giaTriHB) {
    this.maHB = maHB;
    this.tenSV = tenSV;
    this.diemTB = diemTB;
    this.giaTriHB = giaTriHB;
}
public void nhap(){
    Scanner sc = new Scanner(System.in);
    System.out.print("Ma HB: ");
    maHB = sc.nextLine();
    System.out.print("Ten Sv: ");
    tenSV = sc.nextLine();
    System.out.print("Diem TB: ");
    diemTB = sc.nextDouble();
    sc.nextLine();
    System.out.print("Gia Tri HB: ");
    giaTriHB = sc.nextDouble();
    sc.nextLine();

}
public void xuat(){
    System.out.println("Ma So HB: " + maHB);
    System.out.println("Ten SV: " + tenSV);
    System.out.println("Diem TB cua SV: " + diemTB);
    System.out.println("HB tri gia: " + giaTriHB); 
}
public abstract boolean ktHBtieubieu();

public String getMaLoai(){
    return maHB;
}

}