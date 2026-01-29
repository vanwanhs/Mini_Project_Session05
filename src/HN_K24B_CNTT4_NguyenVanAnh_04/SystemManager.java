package HN_K24B_CNTT4_NguyenVanAnh_04;
import java.util.Scanner;
import java.util.regex.Pattern;

public class SystemManager {

    static String[] mssvList = new String[100];
    static int size = 0;
    static  String MSSV_REGEX = "^B\\d{7}$";
    static Scanner scanner = new Scanner(System.in);
    static void showMenu() {
        System.out.println("\n===== MENU QUAN LY MSSV =====");
        System.out.println("1. Hien thi danh sach MSSV");
        System.out.println("2. Them moi MSSV");
        System.out.println("3. Cap nhat MSSV theo vi tri");
        System.out.println("4. Xoa MSSV");
        System.out.println("5. Tim kiem MSSV");
        System.out.println("6. Thoat");
    }
    // Kiểm tra regex
    static boolean isValidMSSV(String mssv) {
        return Pattern.matches(MSSV_REGEX, mssv);
    }
    //In ra danh sách sinh viên
    static void display() {
        if (size == 0) {
            System.out.println("Danh sach rong!");
            return;
        }
        System.out.println("Danh sach MSSV:");
        for (int i = 0; i < size; i++) {
            System.out.println((i + 1) + ". " + mssvList[i]);
        }
    }
    // Thêm sinh viên
    static void addMSSV() {
        if (size == 100) {
            System.out.println("Mang da day!");
            return;
        }
        String mssv;
        do {
            System.out.print("Nhap MSSV moi (B + 7 chu so): ");
            mssv = scanner.nextLine();
            if (!isValidMSSV(mssv)) {
                System.out.println("Sai dinh dang! Vui long nhap lai.");
            }
        } while (!isValidMSSV(mssv));

        mssvList[size++] = mssv;
        System.out.println("Them thanh cong!");
    }
    // Cập nhật sinh viên
    static void updateMSSV() {
        if (size == 0) {
            System.out.println("Danh sach rong!");
            return;
        }

        System.out.print("Nhap vi tri can sua (1 - " + size + "): ");
        int index = Integer.parseInt(scanner.nextLine()) - 1;

        if (index < 0 || index >= size) {
            System.out.println("Vi tri khong hop le!");
            return;
        }

        String newMSSV;
        do {
            System.out.print("Nhap MSSV moi: ");
            newMSSV = scanner.nextLine();
            if (!isValidMSSV(newMSSV)) {
                System.out.println("Sai dinh dang! Nhap lai.");
            }
        } while (!isValidMSSV(newMSSV));

        mssvList[index] = newMSSV;
        System.out.println("Cap nhat thanh cong!");
    }
// Xóa sinh viên
    static void deleteMSSV() {
        if (size == 0) {
            System.out.println("Danh sach rong!");
            return;
        }

        System.out.print("Nhap MSSV can xoa: ");
        String mssv = scanner.nextLine();

        int pos = -1;
        for (int i = 0; i < size; i++) {
            if (mssvList[i].equalsIgnoreCase(mssv)) {
                pos = i;
                break;
            }
        }

        if (pos == -1) {
            System.out.println("Khong tim thay MSSV!");
            return;
        }
        for (int i = pos; i < size - 1; i++) {
            mssvList[i] = mssvList[i + 1];
        }
        size--;
        System.out.println("Xoa thanh cong!");
    }
// Tìm kiếm sinh viên
    static void searchMSSV() {
        if (size == 0) {
            System.out.println("Danh sach rong!");
            return;
        }
        System.out.print("Nhap chuoi can tim: ");
        String keyword = scanner.nextLine().toLowerCase();
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (mssvList[i].toLowerCase().contains(keyword)) {
                System.out.println((i + 1) + ". " + mssvList[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong co MSSV phu hop!");
        }
    }
    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            System.out.print("Chon chuc nang: ");
            choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    display();
                    break;
                case 2:
                    addMSSV();
                    break;
                case 3:
                    updateMSSV();
                    break;
                case 4:
                    deleteMSSV();
                    break;
                case 5:
                    searchMSSV();
                    break;
                case 6:
                    System.out.println("Thoat chuong trinh!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (choice != 6);
    }
}
