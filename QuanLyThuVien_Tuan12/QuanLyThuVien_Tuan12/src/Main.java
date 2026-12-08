public class Main {
    public static void main(String[] args) {
        SachGiaoKhoa sgk1 = new SachGiaoKhoa("SGK1","08/12/2026",30000,
                3,"Kim Dong","moi");
        SachGiaoKhoa sgk2 = new SachGiaoKhoa("SGK2","09/12/2016",
                25000,2,"Thanh Nien Viet Nam","cu");
        SachThamKhao stk = new SachThamKhao("STK1","08/12/2026",40000,5,
                "Tuoi Tre",0.3);

        Sach s1 = sgk1;
        Sach s2 = sgk2;
        Sach s3 = stk;

        Sach[] danhSach = {s1,s2,s3};

        double tongTien = 0;

        for (int i=0;i<danhSach.length; i++ ){
            tongTien += danhSach[i].tinhThanhTien();
        }

        System.out.println("Tong tien : " +tongTien);
    }
}