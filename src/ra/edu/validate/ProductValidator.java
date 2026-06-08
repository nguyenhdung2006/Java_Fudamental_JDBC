package ra.edu.validate;

public class ProductValidator {
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    public static boolean validateName(String name) {
        return !isEmpty(name) && name.length() <= 100;
    }

    public static boolean validatePrice(float price) {
        return price > 0;
    }

    public static boolean validateTitle(String title) {
        return !isEmpty(title) && title.length() <= 200;
    }

    public static boolean validateCatalog(String catalog) {
        return !isEmpty(catalog) && catalog.length() <= 100;
    }
}