package ra.presentation;

import ra.business.DocumentBusiness;
import ra.entity.Document;

import java.util.Scanner;

public class DocumentManegerment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DocumentBusiness doc = DocumentBusiness.getInstance();

        int choice = 0;

        do {
            System.out.println("\n ********** Quản lý tài liệu số **********");
            System.out.println("1. Hiển thị danh sách");
            System.out.println("2. Thêm tài liệu mới");
            System.out.println("3. Cập nhật thông tin tài liệu");
            System.out.println("4. Xóa tài liệu theo mã tài liệu");
            System.out.println("5. Tìm kiếm tài lệu theo tên");
            System.out.println("6. Lọc danh sách tài liệu phổ biến (Lượt tải trên 1000)");
            System.out.println("7. Sắp xếp danh sách tài liệu giảm dần theo lượt tải");
            System.out.println("8. Thoát");
            System.out.println("------------------------------------------------------");
            System.out.printf("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    doc.displayDocument();
                    break;
                case 2:
                    Document d = new Document();
                    d.inputData(sc);
                    doc.addDocument(d);
                    break;
                case 3:
                    System.out.println("Nhập Id: ");
                    doc.update(sc.nextLine(), sc);
                    break;
                case 4:
                    System.out.println("Nhập Id: ");
                    doc.delete(sc.nextLine());
                    break;
                case 5:
                    System.out.println("Tên caanf tìm: ");
                    doc.searchName(sc.nextLine());
                    break;
                case 6:
                    break;
                case 7:
                    break;
                case 8:
                    System.out.println("Đang thoát chương trình");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ");
                    break;
            }

        } while (choice != 8);
    }
}
