package book_management.repository;

import book_management.domain.Book;
import oracle.jdbc.proxy.annotation.Pre;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class BookRepository {

    ArrayList<Book> bookList;

    // 도서 검색
    public ArrayList<Book> select(String searchWord, int selectedIndex) {

        bookList = new ArrayList<>();

        Connection con = JDBCConnector.getConnection();

        String[] columnName = {"b.name", "p.publish_name", "b.author"};

        String sql = "select b.isbn, b.name, b.author, b.price, b.inventory, c.category_name, p.publish_name " +
                "from book b, category c, publish p " +
                "where b.category_id = c.category_id " +
                "and b.publish_id = p.publish_id " +
                "and " + columnName[selectedIndex] + " like ? " +
                "order by b.isbn asc";

        try {
            PreparedStatement pstmt = con.prepareStatement(sql);
            pstmt.setString(1, "%" + searchWord + "%");

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Book book = new Book();

                book.setIsbn(rs.getString("isbn"));
                book.setName(rs.getString("name"));
                book.setAuthor(rs.getString("author"));
                book.setPrice(rs.getInt("price"));
                book.setInventory(rs.getInt("inventory"));
                book.setCategory_name(rs.getString("category_name"));
                book.setPublish_name(rs.getString("publish_name"));

                bookList.add(book);
            }

            rs.close();
            pstmt.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        return bookList;
    }

    // 도서 추가
    public void insert(Book book) {

        // 출판사 ID 정수값으로 변경
        int publish_id = toPublishId(book.getPublish_name());

        // 카테고리 ID 정수값으로 변경
        int category_id = toCategoryId(book.getCategory_name());

        Connection con = JDBCConnector.getConnection();
        PreparedStatement pstmt = null;

        String sql = "insert into book " +
                "(isbn, name, author, price, inventory, category_id, publish_id) " +
                "values (?, ?, ?, ?, ?, ?, ?)";

        try {
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, book.getIsbn());
            pstmt.setString(2, book.getName());
            pstmt.setString(3, book.getAuthor());
            pstmt.setInt(4, book.getPrice());
            pstmt.setInt(5, book.getInventory());
            pstmt.setInt(6, category_id);
            pstmt.setInt(7, publish_id);

            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (pstmt != null) {
                    pstmt.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    // 도서 수정
    public void update(Book book) {

        // 출판사 ID 정수값으로 변경
        int publish_id = toPublishId(book.getPublish_name());

        // 카테고리 ID 정수값으로 변경
        int category_id = toCategoryId(book.getCategory_name());

        Connection con = JDBCConnector.getConnection();
        PreparedStatement pstmt = null;

        String sql = "update book set name=?, author=?, price=?, " +
                "inventory=?, category_id=?, publish_id=? where isbn=?";

        try {
            pstmt = con.prepareStatement(sql);

            pstmt.setString(1, book.getName());
            pstmt.setString(2, book.getAuthor());
            pstmt.setInt(3, book.getPrice());
            pstmt.setInt(4, book.getInventory());
            pstmt.setInt(5, category_id);
            pstmt.setInt(6, publish_id);
            pstmt.setString(7, book.getIsbn());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (pstmt != null) {
                    pstmt.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void delete(String isbn) {
        Connection con = JDBCConnector.getConnection();
        String sql = "delete from book where isbn=?";
        PreparedStatement pstmt = null;

        try {
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, isbn);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (pstmt != null) {
                    pstmt.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    // 출판사 ID 변환
    public int toPublishId(String publishName) {

        int publish_id = 0;

        switch (publishName) {
            case "한빛아카데미":
                publish_id = 1;
                break;
            case "생능출판사":
                publish_id = 2;
                break;
            case "민음사":
                publish_id = 3;
                break;
            case "해냄출판사":
                publish_id = 4;
                break;
            default:
                throw new IllegalArgumentException("등록되지 않은 출판사");
        }

        return publish_id;
    }

    // 카테고리 ID 변환
    public int toCategoryId(String categoryName) {

        int category_id = 0;

        switch (categoryName) {
            case "IT도서":
                category_id = 10;
                break;
            case "소설":
                category_id = 20;
                break;
            case "수필":
                category_id = 30;
                break;
            case "시":
                category_id = 40;
                break;
            default:
                throw new IllegalArgumentException("등록되지 않은 카테고리");
        }

        return category_id;
    }
}