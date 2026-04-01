import java.util.*;
public class QuanLy {
  ArrayList<HocBong> dsql = new ArrayList<>();
  int n = 0;
  
  public QuanLy(){
    
  }

  public QuanLy(int n) {
    this.n = n;
  }
  public void nhapDs(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Nhap so luong HB: ");
    n = sc.nextInt();
    sc.nextLine();
    for(int i = 0; i < n; i++){
        System.out.println("1. Hb Khuyen Kich");
        System.out.println("2. HB Tai Nang");
        System.out.println("Chon loai HB: ");
        int chon = sc.nextInt();
        sc.nextLine();
        
        HocBong hb;
        if(chon == 1){
            hb = new HocBongKhuyenKhich();
        }else{
            hb = new HocBongTaiNang();
        }
        hb.nhap();
        dsql.add(hb);
    }
  }

  public void printall(){
        for(HocBong hb : dsql){
            hb.xuat();
        }
  }
  
  public void xuatTB(){
    System.out.println("HB Tieu Bieu");
    for(HocBong hb : dsql){
        hb.xuat();
    }
  }
  public void demSL(){
    int demkk = 0, demtn = 0;
    for(HocBong hb : dsql){
        if(hb instanceof HocBongKhuyenKhich){
            demkk++;
        }else if(
            hb instanceof HocBongTaiNang){
                demtn++;
            }
        System.out.println("So HB Khuyen Kich: " + demkk);
        System.out.println("So HB Tai Nang: " + demtn);
    }
  }

}
