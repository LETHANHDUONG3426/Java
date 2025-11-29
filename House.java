package DoAnCaNhan;

import java.util.*;

public class House {
    private int soNguoi;
    private String address;
    private List<Person> persons;

    public House() { persons = new ArrayList<>(); }

    public void input(Scanner sc) {
        while (true) {
            System.out.print("Nhập số người trong nhà: ");
            if (sc.hasNextInt()) {
                soNguoi = sc.nextInt();
                sc.nextLine();
                if (soNguoi >= 0) break;
            } else sc.next();
        }

        System.out.print("Nhập số nhà: ");
        String soNha = sc.nextLine().trim();
        address = "Số " + soNha + ", Đường Số 4, Thôn Hà Tây, Phường Điện Bàn Bắc, Thành Phố ĐN";

        persons = new ArrayList<>();
        for (int i = 0; i < soNguoi; i++) {
            System.out.println("Nhập thông tin người thứ " + (i + 1) + ":");
            Person p = new Person();
            p.input(sc);
            persons.add(p);
        }
    }

    public List<Person> getPersons() { return persons; }

    public String getAddressNumber() {
        String[] parts = address.split(",");
        return parts[0].replace("Số ", "").trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Địa chỉ: ").append(address).append("\nSố người: ").append(soNguoi).append("\nThành viên:\n");
        for (Person p : persons) {
            sb.append("----------------\n").append(p).append("\n");
        }
        return sb.toString();
    }
}
