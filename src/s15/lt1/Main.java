package s15.lt1;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static MovieManager<Movie> manager = new MovieManager<>();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== QUẢN LÝ PHIM =====");
            System.out.println("1. Thêm phim");
            System.out.println("2. Sửa phim");
            System.out.println("3. Xóa phim");
            System.out.println("4. Hiển thị phim");
            System.out.println("5. Tìm kiếm phim theo tên");
            System.out.println("6. Lọc phim rating > 8.0");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        addMovie();
                        break;
                    case 2:
                        updateMovie();
                        break;
                    case 3:
                        deleteMovie();
                        break;
                    case 4:
                        manager.displayMovies();
                        break;
                    case 5:
                        searchMovie();
                        break;
                    case 6:
                        manager.filterRatingGreaterThan8();
                        break;
                    case 0:
                        System.out.println("Thoát chương trình.");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số cho menu!");
                choice = -1;
            }

        } while (choice != 0);
    }

    public static void addMovie() {
        try {
            System.out.print("Nhập id: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Nhập tên phim: ");
            String title = sc.nextLine();

            System.out.print("Nhập đạo diễn: ");
            String director = sc.nextLine();

            System.out.print("Nhập ngày phát hành yyyy-MM-dd: ");
            LocalDate releaseDate = LocalDate.parse(sc.nextLine());

            System.out.print("Nhập rating: ");
            double rating = Double.parseDouble(sc.nextLine());

            Movie movie = new Movie(id, title, director, releaseDate, rating);
            manager.addMovie(movie);

            System.out.println("Thêm phim thành công!");

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Id hoặc rating phải là số!");
        } catch (DateTimeParseException e) {
            System.out.println("Lỗi: Ngày phát hành phải đúng định dạng yyyy-MM-dd!");
        }
    }

    public static void updateMovie() {
        try {
            System.out.print("Nhập id phim cần sửa: ");
            int id = Integer.parseInt(sc.nextLine());

            Movie movie = manager.findById(id);

            if (movie == null) {
                System.out.println("Không tìm thấy phim.");
                return;
            }

            System.out.print("Nhập tên phim mới: ");
            movie.setTitle(sc.nextLine());

            System.out.print("Nhập đạo diễn mới: ");
            movie.setDirector(sc.nextLine());

            System.out.print("Nhập ngày phát hành mới yyyy-MM-dd: ");
            movie.setReleaseDate(LocalDate.parse(sc.nextLine()));

            System.out.print("Nhập rating mới: ");
            movie.setRating(Double.parseDouble(sc.nextLine()));

            System.out.println("Sửa phim thành công!");

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Id hoặc rating phải là số!");
        } catch (DateTimeParseException e) {
            System.out.println("Lỗi: Ngày phát hành phải đúng định dạng yyyy-MM-dd!");
        }
    }

    public static void deleteMovie() {
        try {
            System.out.print("Nhập id phim cần xóa: ");
            int id = Integer.parseInt(sc.nextLine());

            if (manager.deleteMovie(id)) {
                System.out.println("Xóa phim thành công!");
            } else {
                System.out.println("Không tìm thấy phim.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Id phải là số!");
        }
    }

    public static void searchMovie() {
        System.out.print("Nhập tên phim cần tìm: ");
        String title = sc.nextLine();

        manager.searchByTitle(title);
    }
}