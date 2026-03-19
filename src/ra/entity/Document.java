package ra.entity;

import java.util.Scanner;

public class Document {
    String documentId;
    String documentName;
    double fileSize;
    int downloads;

    public Document() {
    }

    public Document(String documentId, String documentName, double fileSize, int downloads) {
        this.documentId = documentId;
        this.documentName = documentName;
        this.fileSize = fileSize;
        this.downloads = downloads;
    }

    public String getDocumentId() {
        return documentId;
    }

    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }

    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public double getFileSize() {
        return fileSize;
    }

    public void setFileSize(double fileSize) {
        this.fileSize = fileSize;
    }

    public int getDownloads() {
        return downloads;
    }

    public void setDownloads(int downloads) {
        this.downloads = downloads;
    }

    // phương thức inputData(Scanner scanner)
    public void inputData(Scanner scanner) {
        System.out.println("Nhập mã tài liệu (DOC0x): ");
        documentId = scanner.nextLine();

        System.out.println("Nhập tên tài liệu: ");
        documentName = scanner.nextLine();

        while (true) {
            System.out.println("Nhập kích thước file (MB): ");
            try {
                fileSize = Double.parseDouble(scanner.nextLine());
                if (fileSize > 0) {
                    break;
                } else {
                    System.out.println("Kích thước file phải lớn hơn 0. Vui lòng nhập lại.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Kích thước file phải là một số hợp lệ. Vui lòng nhập lại.");
            }
        }

        while (true) {
            System.out.println("Nhập số lượt tải: ");
            try {
                downloads = Integer.parseInt(scanner.nextLine());
                if (downloads >= 0) {
                    break;
                } else {
                    System.out.println("Số lượt tải phải lớn hơn hoặc bằng 0. Vui lòng nhập lại.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Số lượt tải không hợp lệ. Vui lòng nhập lại.");
            }
        }
    }

    // phương thức displayData()
    public void displayData() {
        System.out.printf("|%-10s|%-20s|%10.2f MB|%10d|\n", documentId, documentName, fileSize, downloads);
    }
}
