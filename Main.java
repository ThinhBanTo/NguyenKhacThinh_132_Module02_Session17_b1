package Session17.b1;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final MovieManagement manager = new MovieManagement();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== HỆ THỐNG QUẢN LÝ PHIM ===");
            System.out.println("1. Thêm phim");
            System.out.println("2. Liệt kê phim");
            System.out.println("3. Sửa phim");
            System.out.println("4. Xóa phim");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            String choiceStr = scanner.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số từ 0 đến 4.");
                continue;
            }

            switch (choice) {
                case 1: handleAddMovie(); break;
                case 2: manager.listMovies(); break;
                case 3: handleUpdateMovie(); break;
                case 4: handleDeleteMovie(); break;
                case 0:
                    System.out.println("Đã thoát chương trình!");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void handleAddMovie() {
        try {
            String title = inputRequiredString("Nhập tiêu đề phim: ");
            String director = inputRequiredString("Nhập đạo diễn: ");
            int year = inputRequiredInt("Nhập năm phát hành: ");
            manager.addMovie(title, director, year);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void handleUpdateMovie() {
        try {
            int id = inputRequiredInt("Nhập ID phim cần sửa: ");
            String title = inputRequiredString("Nhập tiêu đề mới: ");
            String director = inputRequiredString("Nhập đạo diễn mới: ");
            int year = inputRequiredInt("Nhập năm phát hành mới: ");
            manager.updateMovie(id, title, director, year);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void handleDeleteMovie() {
        try {
            int id = inputRequiredInt("Nhập ID phim cần xóa: ");
            manager.deleteMovie(id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static String inputRequiredString(String prompt) throws Exception {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            throw new Exception("Lỗi: Không được để trống!");
        }
        return input;
    }

    private static int inputRequiredInt(String prompt) throws Exception {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            throw new Exception("Lỗi: Không được để trống!");
        }
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new Exception("Lỗi: Vui lòng nhập số nguyên hợp lệ!");
        }
    }
}