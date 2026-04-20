package org.example.bai2;

import java.util.Scanner;

public class Bai2 {

    static float sum = 0;
    static float diemTB;
    static float diemMin = Float.MAX_VALUE;
    static float diemMax = Float.MIN_VALUE;
    static int cnt = 0;

    public static void chucNang1(){
        Scanner scanner = new Scanner(System.in);
        float diem;
        do {
            System.out.println("nhap diem");
            float tmp = scanner.nextFloat();
            if (tmp >=0 && tmp <=10){
                if (tmp >=0 && tmp <5){
                    System.out.println("Hoc luc: Yeu");
                }
                else if (tmp >=5 && tmp <7) {
                    System.out.println("Hoc luc: Trung Binh");
                } else if (tmp >=7 && tmp <8) {
                    System.out.println("Hoc luc: Kha");
                } else if (tmp >=8 && tmp <9) {
                    System.out.println("Hoc luc: Gioi");
                } else {
                    System.out.println("Hoc luc: Xuat sac");
                }
                ++cnt;
                sum += tmp;
                diemTB = sum/cnt;
                if(tmp<diemMin)
                    diemMin = tmp;
                if (tmp>diemMax)
                    diemMax = tmp;

            }else {
                System.out.println("diem nhap khong hop le");
            }
            diem = tmp;
        }while (diem!=(-1));

    }

    public static void chucNang2(){

        if (cnt==0){
            System.out.println("chua co du lieu");
            return;
        }

        System.out.println("--- Ket qua ---");
        System.out.printf("Diem trung binh: %.2f\n",diemTB);
        System.out.printf("Diem cao nhat: %.2f\n",diemMax);
        System.out.printf("Diem thap nhat: %.2f\n",diemMin);
    }

    public static void main(String[] args) {
        while (true) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("====== MENU ======");
            System.out.println("1.Nhap diem hoc vien");
            System.out.println("2.Hien thi thong ke");
            System.out.println("3.Thoat");
            System.out.println("Lua chon cua ban:");
            int chose = scanner.nextInt();
            switch (chose){
                case 1:
                    chucNang1();
                    break;
                case 2:
                    chucNang2();
                    break;
                case 3:
                    System.out.println("ket thuc chuong trinh");
                    return;
            }
        }
    }
}
