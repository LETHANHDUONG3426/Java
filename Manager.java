package DoAnCaNhan;

import java.io.*;
import java.util.*;

public class Manager {
    private List<House> houses;

    public Manager() { houses = new ArrayList<>(); }

    public void inputHousesFromKeyboard() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Số hộ dân ban đầu: ");
        int n = 0;
        while (true) {
            if (sc.hasNextInt()) {
                n = sc.nextInt();
                sc.nextLine();
                if (n > 0) break;
            } else sc.next();
        }
        for (int i = 0; i < n; i++) {
            System.out.println("\nNhập thông tin hộ dân thứ " + (i + 1) + ":");
            addHouseFromKeyboard();
        }
    }

    public void addHouseFromKeyboard() {
        Scanner sc = new Scanner(System.in);
        House h = new House();
        h.input(sc);
        houses.add(h);
        System.out.println("Đã thêm hộ dân mới!");
    }

    public void saveToFile() {
        try (PrintWriter file = new PrintWriter(new FileWriter("src\\Khu Dan Cu.txt"))) {
            for (House h : houses) {
                file.println("Số người trong hộ: "+h.getPersons().size());
                file.println("Số nhà: "+h.getAddressNumber());
                for (Person p : h.getPersons()) {
                	file.println("Số CCCD: "+p.getCccd());
                	file.println("Họ va Tên: "+p.getName());
                	file.println("Tuổi: "+p.getAge());
                	file.println("Ngày tháng năm: "+p.getBirthDay());
                	file.println("Công việc : "+p.getJob());
                }
            }
            System.out.println("Đã lưu dữ liệu vào " + "File:src\\\\Khu Dan Cu.txt");
        } catch (IOException e) {}
    }
    public void deleteToFile() {
    	File file = new File("src\\\\Khu Dan Cu.txt");
        if(file.delete())
        {
            System.out.println("Đã xóa tệp thành công");
        }
        else
        {
            System.out.println("Không xóa được tệp");
        }
    }
    public void createFileExample() {
    	try {
    		 
            File file = new File("D:\\Java\\LETHANHDUONG\\src\\Khu Dan Cu.txt");
 
            if (file.createNewFile()) {
                System.out.println("Tập tin được tạo!");
            } else {
                System.out.println("Tệp đã tồn tại.");
            }
 
        } catch (IOException e) {
            e.printStackTrace();
        }
    } 
    public void menu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n----- QUẢN LÝ HOUSE -----");
            System.out.println("1. Nhập số hộ dân ban đầu");
            System.out.println("2. Chỉnh sửa Person theo CCCD");
            System.out.println("3. Tìm kiếm Person theo CCCD");
            System.out.println("4. Tìm kiếm House theo CCCD");
            System.out.println("5. Thêm hộ dân mới");
            System.out.println("6. Xem tất cả");
            System.out.println("7. Xóa file danh sách");
            System.out.println("8. Tạo file danh sách");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                	inputHousesFromKeyboard();
                	saveToFile();
                	break;
                case "2":
                    System.out.print("Nhập CCCD cần chỉnh sửa: ");
                    editPerson(sc.nextLine(), sc);
                    saveToFile();
                    break;
                case "3":
                    System.out.print("Nhập CCCD cần tìm: ");
                    Person p = findPerson(sc.nextLine());
                    if (p != null) System.out.println(p);
                    else System.out.println("Không tìm thấy!");
                    break;
                case "4":
                    System.out.print("Nhập CCCD để tìm hộ dân: ");
                    String cccd = sc.nextLine();
                    House h = findHouseByCccd(cccd);
                    if (h != null) System.out.println(h);
                    else System.out.println("Không tìm thấy hộ dân chứa CCCD này!");
                    break;
                case "5":
                    addHouseFromKeyboard();
                    saveToFile();
                    break;
                case "6":
                    showAll();
                    break;
                case "7":
                	deleteToFile();
                	break;
                case "8":
                	createFileExample();
                	break;
                case "0":
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    public Person findPerson(String cccd) {
        for (House h : houses) {
            for (Person p : h.getPersons()) {
                if (p.getCccd().equals(cccd)) return p;
            }
        }
        return null;
    }

    public House findHouseByCccd(String cccd) {
        for (House h : houses) {
            for (Person p : h.getPersons()) {
                if (p.getCccd().equals(cccd)) return h;
            }
        }
        return null;
    }

    public void editPerson(String cccd, Scanner sc) {
        Person p = findPerson(cccd);
        if (p != null) {
            System.out.println("Nhập thông tin mới:");
            p.input(sc);
            System.out.println("Cập nhật thành công!");
            saveToFile();
        } else System.out.println("Không tìm thấy người có CCCD: " + cccd);
    }

    public void showAll() {
        if (houses.isEmpty()) System.out.println("Danh sách rỗng!");
        for (House h : houses) System.out.println("================\n" + h);
    }

    public List<House> getHouses() { return houses; }
}
