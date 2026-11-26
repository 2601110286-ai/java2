package book_management.controller;

import book_management.domain.Book;
import book_management.repository.BookRepository;
import book_management.view.BookInsertPan;
import book_management.view.BookSearchPan;
import book_management.view.BookUpdatePan;
import center.SetFrame;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class BookController extends JFrame {

    JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
    BookRepository repository;
    ArrayList<Book> bookList;
    JComboBox<String> combo;

    BookSearchPan searchPan;
    BookInsertPan insertPan;
    BookUpdatePan updatePan;

    JTable updateTable;

    public BookController() {

        // 도서 검색
        searchPan = new BookSearchPan();
        combo = searchPan.getCombo();

        repository = new BookRepository();

        bookList = repository.select(
                searchPan.getSearchWord(),
                combo.getSelectedIndex()
        );

        searchPan.setBookList(bookList);
        searchPan.initView();

        // 도서 삽입
        insertPan = new BookInsertPan();
        insertPan.setBookList(bookList);
        insertPan.initView();

        JButton btnSearch = searchPan.getBtnSearch();
        btnSearch.addActionListener(btnSearchListener);

        JButton btnInsert = insertPan.getBtnInsert();
        btnInsert.addActionListener(btnInsertListener);

        // 도서 수정 및 삭제
        updatePan = new BookUpdatePan();
        updatePan.setBookList(repository.select("", 0));
        updatePan.initView();

        updateTable = updatePan.getTable();
        updateTable.addMouseListener(updateTableListener);

        JButton btnUpdate = updatePan.getBtnUpdate();
        btnUpdate.addActionListener(btnUpdateListner);

        // JTabbedPane에 JPanel들을 추가
        tabbedPane.add("도서 검색", searchPan);
        tabbedPane.add("도서 추가", insertPan);
        tabbedPane.add("수정 및 삭제", updatePan);

        add(tabbedPane);

        SetFrame.setFrame(this, "도서관리 시스템", 700, 600);
    }

    // 도서 검색 이벤트
    ActionListener btnSearchListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {

            bookList = repository.select(
                    searchPan.getSearchWord(),
                    combo.getSelectedIndex()
            );

            searchPan.setBookList(bookList);
            searchPan.putSearchResult();
        }
    };

    // 도서 추가 이벤트
    ActionListener btnInsertListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {

            Book book = insertPan.getBook();
            repository.insert(book);

            ArrayList<Book> insertBookList = repository.select("", 0);

            // 도서 추가 테이블 갱신
            insertPan.setBookList(insertBookList);
            insertPan.putSearchResult();

            // 도서 수정 테이블 갱신
            updatePan.setBookList(insertBookList);
            updatePan.putSearchResult();

            // 도서 검색 테이블 갱신
            bookList = repository.select(
                    searchPan.getSearchWord(),
                    combo.getSelectedIndex()
            );

            searchPan.setBookList(bookList);
            searchPan.putSearchResult();
        }
    };

    // 수정 테이블 마우스 클릭 이벤트
    MouseAdapter updateTableListener = new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {

            int rowIndex = updateTable.rowAtPoint(e.getPoint());

            if (rowIndex < 0) {
                return;
            }

            rowIndex = updateTable.convertRowIndexToModel(rowIndex);

            // 싱글 클릭
            if (e.getClickCount() == 1) {

                updatePan.setTextField(rowIndex);

                // 더블 클릭
            } else if (e.getClickCount() == 2) {

                DefaultTableModel model = updatePan.getModel();

                String isbn = model.getValueAt(rowIndex, 0) + "";

                // 삭제 확인창
                int result = JOptionPane.showConfirmDialog(
                        updatePan,
                        "정말 삭제하겠습니까?",
                        "도서 삭제",
                        JOptionPane.YES_NO_OPTION
                );

                // 예 버튼을 눌렀을 경우
                if (result == JOptionPane.YES_OPTION) {

                    repository.delete(isbn);

                    ArrayList<Book> deleteBookList = new ArrayList<>();
                    deleteBookList = repository.select("", 0);

                    // 도서 수정 및 삭제 테이블 갱신
                    updatePan.setBookList(deleteBookList);
                    updatePan.putSearchResult();

                    // 도서 추가 테이블 갱신
                    insertPan.setBookList(deleteBookList);
                    insertPan.putSearchResult();

                    // 도서 검색 테이블 갱신
                    bookList = repository.select(
                            searchPan.getSearchWord(),
                            combo.getSelectedIndex()
                    );

                    searchPan.setBookList(bookList);
                    searchPan.putSearchResult();
                }
            }
        }
    };

    // 도서 수정 이벤트
    ActionListener btnUpdateListner = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {

            Book book = updatePan.getBook();
            repository.update(book);

            ArrayList<Book> updateBookList = new ArrayList<>();
            updateBookList = repository.select("", 0);

            updatePan.setBookList(updateBookList);
            updatePan.putSearchResult();
        }
    };

    public static void main(String[] args) {
        new BookController();
    }
}