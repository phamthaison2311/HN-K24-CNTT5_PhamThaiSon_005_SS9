package ra.business;

import ra.entity.Document;

import javax.print.Doc;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class DocumentBusiness {
    List<Document> list =  new ArrayList<>();
    private static DocumentBusiness instance;

    private DocumentBusiness() {}

    public static DocumentBusiness getInstance() {
        if (instance == null) {
            instance = new DocumentBusiness();
        }
        return instance;
    }

    // hiển thị danh sách
    public void displayDocument() {
        if (list.isEmpty()) {
            System.out.println("Danh sách trống");
            return;
        }
        System.out.println("| ID | Tên tài liệu | Size | Lượt tải |");
        list.forEach(Document :: displayData);
    }

    public boolean isDuplicate(String id) {
        return list.stream().allMatch(d -> d.getDocumentId().equalsIgnoreCase(id));
    }

    // thêm
    public void addDocument(Document document) {
//        if (isDuplicate(document.getDocumentId())) {
//            System.out.println("ID đã tồn tại");
//            return;
//        }
        list.add(document);
    }

    // xóa
    public Optional<Document> findById(String id) {
        return list.stream().filter(d -> d.getDocumentId().equals(id)).findFirst();
    }

    public void delete(String id) {
        int sizeBefore = list.size();
        list.removeIf(d -> d.getDocumentId().equals(id));
        if (list.size()  == sizeBefore) {
            System.out.println("Khong tìm thấy !!!");
        }
    }

    // cập nhật
    public void update(String id, Scanner scanner) {
        Optional<Document> opt =  findById(id);
        if (!opt.isPresent()) {
            System.out.println("Không tồn tai");
            return;
        }

        Document d = opt.get();

        System.out.println("1.Tên\n 2.Size\n 3.Download");
        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {
            case 1:
                System.out.println("Tên mới: ");
                d.setDocumentName(scanner.nextLine());
                break;
            case 2:
                System.out.println("Kích thước mới: ");
                d.setFileSize(Double.parseDouble(scanner.nextLine()));
                break;
            case 3:
                System.out.println("Lượt tải mới: ");
                d.setDownloads(Integer.parseInt(scanner.nextLine()));
                break;
        }
    }

    // tìm kiếm
    public void searchName(String searchName) {
        List<Document> result = list.stream()
                .filter(d -> d.getDocumentName().toLowerCase().contains(searchName.toLowerCase()))
                .collect(Collectors.toUnmodifiableList());
        System.out.println(result);
    }


}
