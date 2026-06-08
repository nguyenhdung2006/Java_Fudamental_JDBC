package ra.edu.dao;

import ra.edu.config.DBConnection;
import ra.edu.entity.Product;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {
    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();
        Connection conn = null;
        CallableStatement callSt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.openConnection();
            callSt = conn.prepareCall("SELECT * FROM get_all_products()");
            rs = callSt.executeQuery();

            while (rs.next()) {
                Product product = getProductFromResultSet(rs);
                list.add(product);
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi lấy danh sách sản phẩm");
        } finally {
            close(conn, callSt, rs);
        }

        return list;
    }

    public boolean addProduct(Product product) {
        Connection conn = null;
        CallableStatement callSt = null;

        try {
            conn = DBConnection.openConnection();
            conn.setAutoCommit(false);

            callSt = conn.prepareCall("CALL add_product(?, ?, ?, ?, ?, ?)");
            callSt.setString(1, product.getProductName());
            callSt.setFloat(2, product.getProductPrice());
            callSt.setString(3, product.getProductTitle());
            callSt.setDate(4, Date.valueOf(product.getProductCreated()));
            callSt.setString(5, product.getProductCatalog());
            callSt.setBoolean(6, product.isProductStatus());

            callSt.executeUpdate();
            conn.commit();
            return true;
        } catch (SQLException e) {
            rollback(conn);
            System.out.println("Lỗi khi thêm sản phẩm. Có thể tên sản phẩm bị trùng.");
        } finally {
            close(conn, callSt, null);
        }

        return false;
    }

    public boolean updateProduct(Product product) {
        Connection conn = null;
        CallableStatement callSt = null;

        try {
            conn = DBConnection.openConnection();
            conn.setAutoCommit(false);

            callSt = conn.prepareCall("CALL update_product(?, ?, ?, ?, ?, ?, ?)");
            callSt.setInt(1, product.getProductId());
            callSt.setString(2, product.getProductName());
            callSt.setFloat(3, product.getProductPrice());
            callSt.setString(4, product.getProductTitle());
            callSt.setDate(5, Date.valueOf(product.getProductCreated()));
            callSt.setString(6, product.getProductCatalog());
            callSt.setBoolean(7, product.isProductStatus());

            int result = callSt.executeUpdate();
            conn.commit();
            return true;
        } catch (SQLException e) {
            rollback(conn);
            System.out.println("Lỗi khi cập nhật sản phẩm.");
        } finally {
            close(conn, callSt, null);
        }

        return false;
    }

    public boolean deleteProduct(int id) {
        Connection conn = null;
        CallableStatement callSt = null;

        try {
            conn = DBConnection.openConnection();
            conn.setAutoCommit(false);

            callSt = conn.prepareCall("CALL delete_product(?)");
            callSt.setInt(1, id);

            callSt.executeUpdate();
            conn.commit();
            return true;
        } catch (SQLException e) {
            rollback(conn);
            System.out.println("Lỗi khi xóa sản phẩm.");
        } finally {
            close(conn, callSt, null);
        }

        return false;
    }

    public Product getProductById(int id) {
        Product product = null;
        Connection conn = null;
        CallableStatement callSt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.openConnection();
            callSt = conn.prepareCall("SELECT * FROM get_product_by_id(?)");
            callSt.setInt(1, id);
            rs = callSt.executeQuery();

            if (rs.next()) {
                product = getProductFromResultSet(rs);
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi tìm sản phẩm theo mã");
        } finally {
            close(conn, callSt, rs);
        }

        return product;
    }

    public List<Product> searchProductByName(String keyword) {
        List<Product> list = new ArrayList<>();
        Connection conn = null;
        CallableStatement callSt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.openConnection();
            callSt = conn.prepareCall("SELECT * FROM search_product_by_name(?)");
            callSt.setString(1, keyword);
            rs = callSt.executeQuery();

            while (rs.next()) {
                list.add(getProductFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi tìm kiếm sản phẩm");
        } finally {
            close(conn, callSt, rs);
        }

        return list;
    }

    public List<Product> sortProductsByPriceAsc() {
        List<Product> list = new ArrayList<>();
        Connection conn = null;
        CallableStatement callSt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.openConnection();
            callSt = conn.prepareCall("SELECT * FROM sort_products_by_price_asc()");
            rs = callSt.executeQuery();

            while (rs.next()) {
                list.add(getProductFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi sắp xếp sản phẩm");
        } finally {
            close(conn, callSt, rs);
        }

        return list;
    }

    public void countProductByCatalog() {
        Connection conn = null;
        CallableStatement callSt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.openConnection();
            callSt = conn.prepareCall("SELECT * FROM count_product_by_catalog()");
            rs = callSt.executeQuery();

            System.out.println("===== THỐNG KÊ THEO DANH MỤC =====");
            while (rs.next()) {
                System.out.printf("Danh mục: %-15s | Số lượng: %d\n",
                        rs.getString("catalog"),
                        rs.getLong("total"));
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi thống kê sản phẩm");
        } finally {
            close(conn, callSt, rs);
        }
    }

    private Product getProductFromResultSet(ResultSet rs) throws SQLException {
        Product product = new Product();
        product.setProductId(rs.getInt("product_id"));
        product.setProductName(rs.getString("product_name"));
        product.setProductPrice(rs.getFloat("product_price"));
        product.setProductTitle(rs.getString("product_title"));

        Date date = rs.getDate("product_created");
        if (date != null) {
            product.setProductCreated(date.toLocalDate());
        } else {
            product.setProductCreated(LocalDate.now());
        }

        product.setProductCatalog(rs.getString("product_catalog"));
        product.setProductStatus(rs.getBoolean("product_status"));
        return product;
    }

    private void rollback(Connection conn) {
        try {
            if (conn != null) {
                conn.rollback();
            }
        } catch (SQLException e) {
            System.out.println("Rollback thất bại");
        }
    }

    private void close(Connection conn, Statement st, ResultSet rs) {
        try {
            if (rs != null) {
                rs.close();
            }
            if (st != null) {
                st.close();
            }
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi đóng kết nối");
        }
    }
}