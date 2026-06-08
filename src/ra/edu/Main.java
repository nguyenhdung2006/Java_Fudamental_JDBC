package ra.edu;

import ra.edu.dao.ProductDAO;
import ra.edu.entity.Product;
import ra.edu.validate.ProductValidator;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ProductDAO productDAO = new ProductDAO();

    public static void main(String[] args) {
        do {
            System.out.println("\n********************PRODUCT MANAGEMENT****************");
            System.out.println("1. Danh sách sản phẩm");
            System.out.println("2. Thêm mới sản phẩm");
            System.out.println("3. Cập nhật sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm theo tên sản phẩm");
            System.out.println("6. Sắp xếp sản phẩm theo giá tăng dần");
            System.out.println("7. Thống kê số lượng sản phẩm theo danh mục");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int choice = inputInteger();

            switch (choice) {
                case 1:
                    displayProducts(productDAO.getAllProducts());
                    break;
                case 2:
                    addProduct();
                    break;
                case 3:
                    updateProduct();
                    break;
                case 4:
                    deleteProduct();
                    break;
                case 5:
                    searchProductByName();
                    break;
                case 6:
                    displayProducts(productDAO.sortProductsByPriceAsc());
                    break;
                case 7:
                    productDAO.countProductByCatalog();
                    break;
                case 8:
                    System.out.println("Thoát chương trình.");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Vui lòng chọn từ 1 đến 8.");
            }
        } while (true);
    }

    public static void displayProducts(List<Product> products) {
        if (products == null || products.isEmpty()) {
            System.out.println("Không có sản phẩm nào.");
            return;
        }

        System.out.println("================================================================================================================");
        System.out.printf("| %-3s | %-25s | %-12s | %-25s | %-12s | %-15s | %-10s |\n",
                "ID", "Name", "Price", "Title", "Created", "Catalog", "Status");
        System.out.println("================================================================================================================");

        for (Product product : products) {
            product.displayData();
        }

        System.out.println("================================================================================================================");
    }

    public static void addProduct() {
        System.out.println("===== THÊM MỚI SẢN PHẨM =====");

        Product product = inputProductData();
        boolean result = productDAO.addProduct(product);

        if (result) {
            System.out.println("Thêm sản phẩm thành công.");
        } else {
            System.out.println("Thêm sản phẩm thất bại.");
        }
    }

    public static void updateProduct() {
        System.out.print("Nhập mã sản phẩm cần cập nhật: ");
        int id = inputInteger();

        Product oldProduct = productDAO.getProductById(id);
        if (oldProduct == null) {
            System.out.println("Không tìm thấy sản phẩm.");
            return;
        }

        System.out.println("Thông tin cũ:");
        oldProduct.displayData();

        Product product = inputProductData();
        product.setProductId(id);

        boolean result = productDAO.updateProduct(product);

        if (result) {
            System.out.println("Cập nhật sản phẩm thành công.");
        } else {
            System.out.println("Cập nhật sản phẩm thất bại.");
        }
    }

    public static void deleteProduct() {
        System.out.print("Nhập mã sản phẩm cần xóa: ");
        int id = inputInteger();

        Product product = productDAO.getProductById(id);
        if (product == null) {
            System.out.println("Không tìm thấy sản phẩm.");
            return;
        }

        System.out.print("Bạn có chắc chắn muốn xóa không? y/n: ");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("y")) {
            boolean result = productDAO.deleteProduct(id);
            if (result) {
                System.out.println("Xóa sản phẩm thành công.");
            } else {
                System.out.println("Xóa sản phẩm thất bại.");
            }
        }
    }

    public static void searchProductByName() {
        System.out.print("Nhập tên sản phẩm cần tìm: ");
        String keyword = scanner.nextLine();

        List<Product> products = productDAO.searchProductByName(keyword);
        displayProducts(products);
    }

    public static Product inputProductData() {
        Product product = new Product();

        String name;
        do {
            System.out.print("Nhập tên sản phẩm: ");
            name = scanner.nextLine();
            if (!ProductValidator.validateName(name)) {
                System.out.println("Tên sản phẩm không được để trống và tối đa 100 ký tự.");
            }
        } while (!ProductValidator.validateName(name));
        product.setProductName(name);

        float price;
        do {
            System.out.print("Nhập giá sản phẩm: ");
            price = inputFloat();
            if (!ProductValidator.validatePrice(price)) {
                System.out.println("Giá sản phẩm phải lớn hơn 0.");
            }
        } while (!ProductValidator.validatePrice(price));
        product.setProductPrice(price);

        String title;
        do {
            System.out.print("Nhập tiêu đề sản phẩm: ");
            title = scanner.nextLine();
            if (!ProductValidator.validateTitle(title)) {
                System.out.println("Tiêu đề không được để trống và tối đa 200 ký tự.");
            }
        } while (!ProductValidator.validateTitle(title));
        product.setProductTitle(title);

        product.setProductCreated(LocalDate.now());

        String catalog;
        do {
            System.out.print("Nhập danh mục sản phẩm: ");
            catalog = scanner.nextLine();
            if (!ProductValidator.validateCatalog(catalog)) {
                System.out.println("Danh mục không được để trống và tối đa 100 ký tự.");
            }
        } while (!ProductValidator.validateCatalog(catalog));
        product.setProductCatalog(catalog);

        System.out.print("Nhập trạng thái sản phẩm true/false: ");
        boolean status = inputBoolean();
        product.setProductStatus(status);

        return product;
    }

    public static int inputInteger() {
        do {
            try {
                int number = Integer.parseInt(scanner.nextLine());
                return number;
            } catch (NumberFormatException e) {
                System.out.print("Vui lòng nhập số nguyên: ");
            }
        } while (true);
    }

    public static float inputFloat() {
        do {
            try {
                float number = Float.parseFloat(scanner.nextLine());
                return number;
            } catch (NumberFormatException e) {
                System.out.print("Vui lòng nhập số thực: ");
            }
        } while (true);
    }

    public static boolean inputBoolean() {
        do {
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("true")) {
                return true;
            } else if (input.equalsIgnoreCase("false")) {
                return false;
            } else {
                System.out.print("Vui lòng nhập true hoặc false: ");
            }
        } while (true);
    }
}