package DoAnCaNhan;

import java.util.*;

public class Person {
    private String cccd;
    private String name;
    private int age;
    private BirthDay birthDay;
    private String job;

    
    public void input(Scanner sc) {
        while (true) {
            System.out.print("Nhập CCCD (12 chữ số): ");
            cccd = sc.nextLine().trim();
            if (cccd.matches("\\d{12}")) break;
            else System.out.println("CCCD không hợp lệ!");
        }

        while (true) {
            System.out.print("Nhập Họ và Tên (mỗi từ ≤5 chữ cái): ");
            name = sc.nextLine().trim();
            if (name.matches("([A-Za-z]{1,5}\\s?)+")) break;
            else System.out.println("Họ và Tên không hợp lệ!");
        }

        birthDay = new BirthDay();
        birthDay.input(sc);

        age = 2025 - birthDay.getYear();
        if (age < 0 || age > 100) {
            System.out.println("Tuổi không hợp lệ, đặt về 0");
            age = 0;
        }

        while (true) {
            System.out.print("Nhập nghề nghiệp: ");
            job = sc.nextLine().trim();
            if (job.matches("[A-Za-z ]+")) break;
            else System.out.println("Nghề nghiệp phải là chữ!");
        }
    }

    public String getCccd() { return cccd; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public BirthDay getBirthDay() { return birthDay; }
    public String getJob() { return job; }

    public String toString() {
        return "CCCD: " + cccd + "\nHọ và Tên: " + name + "\nTuổi: " + age +
               "\nNgày sinh: " + birthDay + "\nNghề nghiệp: " + job;
    }
}
