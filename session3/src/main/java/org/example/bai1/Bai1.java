package org.example.bai1;

import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
//        Nhap du lieu
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap ten khach hang:");
        String nameC = scanner.nextLine();
        System.out.println("Nhap ten san pham:");
        String nameP = scanner.nextLine();
        System.out.println("Nhap gia:");
        float price = scanner.nextFloat();
        System.out.println("Nhap so luong:");
        int quantity = scanner.nextInt();
        System.out.println("khach co the thanh vien khong?(co = true,khong = false):");
        boolean n = scanner.nextBoolean();

//        Xu ly du lieu
        float thanhTien = price * quantity;
        float giamGia = 0;
        if (n)
            giamGia = 0.1f;
        float vat = thanhTien*0.08f;
        float totalAmount = thanhTien -(thanhTien*giamGia)+vat;

//        in ra man hinh
        System.out.println("Khach hang: " + nameC);
        System.out.println("San pham: " + nameP);
        System.out.println("so luong: " + quantity);
        System.out.println("don gia: " + price);
        System.out.println("giam gia: " + giamGia);
        System.out.println("vat: " + vat);
        System.out.println("tong thanh toan: " + totalAmount);

    }
}
