package DoAnCaNhan;

import java.util.*;

public class BirthDay {
    private int day;
    private int month;
    private int year;

    public void input(Scanner sc) {
        while (true) {
            System.out.print("Nhập ngày: ");
            if (sc.hasNextInt()) {
                day = sc.nextInt();
                if (day > 0 && day <= 31) break;
                else System.out.println("Ngày không hợp lệ!");
            } else {
                System.out.println("Chỉ nhập số!");
                sc.next();
            }
        }
        while (true) {
            System.out.print("Nhập tháng: ");
            if (sc.hasNextInt()) {
                month = sc.nextInt();
                if (month > 0 && month <= 12) break;
                else System.out.println("Tháng không hợp lệ!");
            } else {
                System.out.println("Chỉ nhập số!");
                sc.next();
            }
        }
        while (true) {
            System.out.print("Nhập năm: ");
            if (sc.hasNextInt()) {
                year = sc.nextInt();
                if (year > 0) break;
                else System.out.println("Năm phải > 0!");
            } else {
                System.out.println("Chỉ nhập số!");
                sc.next();
            }
        }
        sc.nextLine();
    }

    public int getYear() { return year; }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", day, month, year);
    }
}
