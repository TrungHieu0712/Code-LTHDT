import java.util.*;
public class HocBongTaiNang extends HocBong {
    private String linhVuc;
    private int soGiaiThuong;
    private String capGiaiThuong;
    
    public HocBongTaiNang(){


    }

    public HocBongTaiNang(String maHB, String tenSV, double diemTB, double giaTriHB, String linhVuc, int soGiaiThuong,
            String capGiaiThuong) {
        super(maHB, tenSV, diemTB, giaTriHB);
        this.linhVuc = linhVuc;
        this.soGiaiThuong = soGiaiThuong;
        this.capGiaiThuong = capGiaiThuong;
    }

    @Override
    public void nhap(){
        Scanner sc= new Scanner(System.in);
        super.nhap();
        System.out.println("Linh Vuc nao: ");
        linhVuc = sc.nextLine();
        System.out.println("Dat duoc so giai: ");
        soGiaiThuong = sc.nextInt();
        sc.nextLine();
        System.out.println("Giai thuong dat duoc o cap nao: ");
        capGiaiThuong = sc.nextLine();
    }
    @Override
    public void xuat(){
        super.xuat();
        System.out.println("Linh Vuc: " + linhVuc);
        System.out.println("So Giai Thuong Dat Duoc: " + soGiaiThuong);
        System.out.println("Da dat duoc o cap: " + capGiaiThuong);
    }
    @Override
    public boolean ktHBtieubieu(){
        return soGiaiThuong >= 2 && (capGiaiThuong.equalsIgnoreCase("Quoc Gia") || capGiaiThuong.equalsIgnoreCase("Quoc Te"));
    }
}
