-- Tạo bảng Product
CREATE TABLE product (
                         product_id SERIAL PRIMARY KEY,
                         product_name VARCHAR(100) NOT NULL UNIQUE,
                         product_price FLOAT NOT NULL CHECK (product_price > 0),
                         product_title VARCHAR(200) NOT NULL,
                         product_created DATE NOT NULL,
                         product_catalog VARCHAR(100) NOT NULL,
                         product_status BOOLEAN DEFAULT TRUE
);

CREATE OR REPLACE FUNCTION get_all_products()
    RETURNS SETOF product
    LANGUAGE sql
AS $$
SELECT *
FROM product
ORDER BY product_id;
$$;


-- 2. Kiểm tra sự tồn tại của danh mục
CREATE OR REPLACE FUNCTION check_catalog_exists(catalog_name VARCHAR)
    RETURNS BOOLEAN
    LANGUAGE sql
AS $$
SELECT EXISTS (
    SELECT 1
    FROM product
    WHERE LOWER(product_catalog) = LOWER(catalog_name)
);
$$;


-- 3. Thêm mới sản phẩm
CREATE OR REPLACE PROCEDURE add_product(
    p_name VARCHAR,
    p_price FLOAT,
    p_title VARCHAR,
    p_created DATE,
    p_catalog VARCHAR,
    p_status BOOLEAN
)
    LANGUAGE plpgsql
AS $$
BEGIN
    INSERT INTO product (
        product_name,
        product_price,
        product_title,
        product_created,
        product_catalog,
        product_status
    )
    VALUES (
               p_name,
               p_price,
               p_title,
               p_created,
               p_catalog,
               p_status
           );
END;
$$;


-- 4. Cập nhật sản phẩm theo mã
CREATE OR REPLACE PROCEDURE update_product(
    p_id INT,
    p_name VARCHAR,
    p_price FLOAT,
    p_title VARCHAR,
    p_created DATE,
    p_catalog VARCHAR,
    p_status BOOLEAN
)
    LANGUAGE plpgsql
AS $$
BEGIN
    UPDATE product
    SET product_name = p_name,
        product_price = p_price,
        product_title = p_title,
        product_created = p_created,
        product_catalog = p_catalog,
        product_status = p_status
    WHERE product_id = p_id;
END;
$$;


-- 5. Xóa sản phẩm theo mã
CREATE OR REPLACE PROCEDURE delete_product(p_id INT)
    LANGUAGE plpgsql
AS $$
BEGIN
    DELETE FROM product
    WHERE product_id = p_id;
END;
$$;


-- 6. Lấy sản phẩm theo mã
CREATE OR REPLACE FUNCTION get_product_by_id(p_id INT)
    RETURNS SETOF product
    LANGUAGE sql
AS $$
SELECT *
FROM product
WHERE product_id = p_id;
$$;


-- 7. Tìm kiếm sản phẩm theo tên tương đối
CREATE OR REPLACE FUNCTION search_product_by_name(keyword VARCHAR)
    RETURNS SETOF product
    LANGUAGE sql
AS $$
SELECT *
FROM product
WHERE LOWER(product_name) LIKE LOWER('%' || keyword || '%')
ORDER BY product_id;
$$;


-- 8. Thống kê số lượng sản phẩm theo danh mục
CREATE OR REPLACE FUNCTION count_product_by_catalog()
    RETURNS TABLE (
                      catalog VARCHAR,
                      total BIGINT
                  )
    LANGUAGE sql
AS $$
SELECT product_catalog, COUNT(*)
FROM product
GROUP BY product_catalog
ORDER BY product_catalog;
$$;


-- 9. Sắp xếp sản phẩm theo giá tăng dần
CREATE OR REPLACE FUNCTION sort_products_by_price_asc()
    RETURNS SETOF product
    LANGUAGE sql
AS $$
SELECT *
FROM product
ORDER BY product_price ASC;
$$;


-- Data test
INSERT INTO product (
    product_name,
    product_price,
    product_title,
    product_created,
    product_catalog,
    product_status
)
VALUES
    ('Laptop Dell Inspiron', 15000000, 'Laptop văn phòng Dell', CURRENT_DATE, 'Laptop', TRUE),
    ('iPhone 15', 20000000, 'Điện thoại Apple iPhone 15', CURRENT_DATE, 'Phone', TRUE),
    ('Samsung Galaxy A55', 9500000, 'Điện thoại Samsung tầm trung', CURRENT_DATE, 'Phone', TRUE),
    ('Chuột Logitech M331', 350000, 'Chuột không dây Logitech', CURRENT_DATE, 'Accessory', TRUE),
    ('Bàn phím cơ Akko', 1200000, 'Bàn phím cơ gaming', CURRENT_DATE, 'Accessory', TRUE);

