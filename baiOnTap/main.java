import java.util.*;
public class main {
    public static void main(String[] args) {
        QuanLy SV = new QuanLy();
            int choie = 0;
            Scanner sc = new Scanner(System.in);
            System.out.println("1. Nhập DSHB: ");
            System.out.println("2. In DSHB: ");
            System.out.println("3. In DSHB Tiêu Biểu: ");
            System.out.println("4. Thống Kê SLHB Tài Năng: ");
            System.out.println("5. Thoát");
            do{
                System.out.print("Nhập lựa chọn của bạn: ");
                choie = sc.nextInt();
                sc.nextLine();
                    switch (choie) {
                        case 1:
                            int chon;
                            System.out.println("1. HBKK");
                            System.out.println("2. HBTN");
                            chon = sc.nextInt();
                            sc.nextLine();
                            HocBong hb;
                            switch (chon) {
                                case 1:
                                    hb = new HocBongKhuyenKhich();
                                    hb.nhap();
                                    SV.nhapDs();
                                    break;
                                case 2:
                                    hb = new HocBongTaiNang();
                                    hb.nhap();
                                    SV.nhapDs();
                                    break;
                            }

                            break;
                        case 2:
                            SV.printall();
                            break;
                        case 3:
                            SV.xuatTB();
                            break;
                        case 4:
                            SV.demSL();
                            break;
                        case 5:
                            break;
                        default:
                            System.out.println("Bạn Đã Nhập Sai!");
                    }
            }while (choie != 5);
                
            
        }
    }

