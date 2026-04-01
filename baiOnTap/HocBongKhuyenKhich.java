import java.util.*;
public class HocBongKhuyenKhich extends HocBong {
    private int soTinChi;
    private int soMonDatGioi;

    public HocBongKhuyenKhich(){
        
    }
    public HocBongKhuyenKhich(String maHB, String tenSV, double diemTB, double giaTriHB, int soTinChi,
            int soMonDatGioi) {
        super(maHB, tenSV, diemTB, giaTriHB);
        this.soTinChi = soTinChi;
        this.soMonDatGioi = soMonDatGioi;
    }

    @Override
    public void nhap(){
        Scanner sc= new Scanner(System.in);
        super.nhap();
        System.out.println("So Tin Chi: ");
        soTinChi = sc.nextInt();
        sc.nextLine();
        System.out.println("So mon dat loai gioi" );
        soMonDatGioi = sc.nextInt();
        sc.nextLine();

    }
    @Override
    public void xuat(){
        super.xuat();
        System.out.println("So tin chi: " + soTinChi);
        System.out.println("So mon dat: " + soMonDatGioi);
    }
    @Override
    public boolean ktHBtieubieu(){
        return diemTB >= 8 && soTinChi >= 30;
    }
        
    

}
