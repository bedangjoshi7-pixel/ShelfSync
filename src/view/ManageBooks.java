
package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import model.Book;

import java.awt.*;
import java.util.ArrayList;

public class ManageBooks extends JPanel {

    // Main colors
    private Color darkColor = new Color(28, 27, 41);
    private Color goldColor = new Color(217, 181, 109);
    private Color backgroundColor = new Color(18, 18, 24);

    // Additional colors
    private Color titleColor = new Color(100, 255, 218);
    private Color welcomeColor = new Color(160, 160, 178);

    // Panels
    private JPanel headerPanel;
    private JPanel mainPanel;
    private JPanel searchPanel;
    private JPanel topPanel;
    private JPanel buttonPanel;
    private JPanel tablePanel;

    // Labels
    private JLabel heading;
    private JLabel description;

    // Buttons
    private JButton searchButton;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;

    // Search and table components
    private JTextField searchField;
    private JTable booksTable;
    private DefaultTableModel tableModel;

    // Shared book collection
    private ArrayList<Book> books;
    private LibrarianDashboard dashboard;


    public ManageBooks(ArrayList<Book> books, LibrarianDashboard dashboard) {

        this.books = books;
        this.dashboard = dashboard;

        setLayout(new BorderLayout(0, 25));
        setBackground(backgroundColor);

        setBorder(
            BorderFactory.createEmptyBorder(30, 35, 30, 35)
        );

        // Create all panels
        createHeaderPanel();
        createSearchPanel();
        createButtonPanel();
        createTablePanel();

        // Combine search and buttons
        topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(backgroundColor);

        topPanel.add(searchPanel, BorderLayout.WEST);
        topPanel.add(buttonPanel, BorderLayout.EAST);

        // Main panel
        mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setBackground(backgroundColor);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(tablePanel, BorderLayout.CENTER);

        add(headerPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);

        // Display existing books
        refreshTable();

        // Button actions
        searchButton.addActionListener(e -> searchBook());
        addButton.addActionListener(e -> addBook());
        editButton.addActionListener(e -> editBook());
        deleteButton.addActionListener(e -> deleteBook());
    }


    // Create header panel
    private void createHeaderPanel() {

        headerPanel = new JPanel();
        headerPanel.setLayout(
            new BoxLayout(headerPanel, BoxLayout.Y_AXIS)
        );
        headerPanel.setBackground(backgroundColor);

        heading = new JLabel("Manage Books");
        heading.setFont(new Font("Arial", Font.BOLD, 40));
        heading.setForeground(titleColor);

        description = new JLabel("View and manage library books");
        description.setFont(new Font("Arial", Font.PLAIN, 18));
        description.setForeground(welcomeColor);

        headerPanel.add(heading);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(description);
    }


    // Create search panel
    private void createSearchPanel() {

        searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchPanel.setBackground(backgroundColor);

        searchField = new JTextField(15);
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));

        searchButton = createButton("Search", goldColor, darkColor);

        searchPanel.add(searchField);
        searchPanel.add(searchButton);
    }


    // Create button panel
    private void createButtonPanel() {

        buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );

        buttonPanel.setBackground(backgroundColor);

        addButton = createButton(
            "+ Add Book", goldColor, darkColor
        );

        editButton = createButton(
            "Edit", new Color(80, 100, 140), Color.WHITE
        );

        deleteButton = createButton(
            "Delete", new Color(170, 65, 65), Color.WHITE
        );

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
    }


    // Create table panel
    private void createTablePanel() {

        tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(backgroundColor);

        String[] columns = {
            "Book ID",
            "Book Title",
            "Author",
            "Category",
            "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        booksTable = new JTable(tableModel);

        booksTable.setRowHeight(45);
        booksTable.setFont(new Font("Arial", Font.PLAIN, 14));

        booksTable.setBackground(darkColor);
        booksTable.setForeground(Color.WHITE);

        booksTable.setGridColor(new Color(55, 55, 70));
        booksTable.setSelectionBackground(new Color(65, 60, 85));
        booksTable.setSelectionForeground(Color.WHITE);

        booksTable.setShowVerticalLines(false);
        booksTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        // Table header
        booksTable.getTableHeader().setBackground(
            new Color(40, 39, 55)
        );

        booksTable.getTableHeader().setForeground(goldColor);

        booksTable.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        booksTable.getTableHeader().setPreferredSize(
            new Dimension(0, 45)
        );

        // Scroll pane
        JScrollPane scrollPane = new JScrollPane(booksTable);

        scrollPane.setBorder(
            BorderFactory.createLineBorder(new Color(55, 55, 70))
        );

        scrollPane.getViewport().setBackground(darkColor);

        tablePanel.add(scrollPane, BorderLayout.CENTER);
    }


    // Create styled buttons
    private JButton createButton(
            String text, Color background, Color foreground) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(background);
        button.setForeground(foreground);

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setPreferredSize(new Dimension(110, 42));

        return button;
    }


    // Display ArrayList data in JTable
    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Book book : books) {

            tableModel.addRow(new Object[]{
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getCategory(),
                book.getStatus()
            });
        }
    }


    // Linear Search
    private void searchBook() {

        String searchId = searchField.getText().trim();

        boolean found = false;

        for (int i = 0; i < books.size(); i++) {

            if (books.get(i).getId().equals(searchId)) {

                Book book = books.get(i);

                JOptionPane.showMessageDialog(this,
                    "Book Found!\n"
                    + "Book ID: " + book.getId() + "\n"
                    + "Title: " + book.getTitle() + "\n"
                    + "Author: " + book.getAuthor() + "\n"
                    + "Category: " + book.getCategory() + "\n"
                    + "Status: " + book.getStatus()
                );

                found = true;
                break;
            }
        }

        if (found == false) {
            JOptionPane.showMessageDialog(this, "Book not found!");
        }
    }


    // Find a book using its ID
    private Book findBookById(String id) {

        for (Book book : books) {

            if (book.getId().equals(id)) {
                return book;
            }
        }

        return null;
    }


    // Get selected book
    private Book getSelectedBook() {

        int selectedRow = booksTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Please select a book first."
            );

            return null;
        }

        String id = tableModel.getValueAt(selectedRow, 0).toString();

        return findBookById(id);
    }


    // Add book
    private void addBook() {

        JTextField idField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField authorField = new JTextField();
        JTextField categoryField = new JTextField();

        JPanel formPanel = new JPanel(
            new GridLayout(4, 2, 10, 10)
        );

        formPanel.add(new JLabel("Book ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Book Title:"));
        formPanel.add(titleField);

        formPanel.add(new JLabel("Author:"));
        formPanel.add(authorField);

        formPanel.add(new JLabel("Category:"));
        formPanel.add(categoryField);

        int result = JOptionPane.showConfirmDialog(
            this,
            formPanel,
            "Add New Book",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {

            String id = idField.getText().trim();
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();
            String category = categoryField.getText().trim();

            // Validate empty fields
            if (id.isEmpty() || title.isEmpty()
                    || author.isEmpty() || category.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields."
                );

                return;
            }

            // Check duplicate ID
            if (findBookById(id) != null) {

                JOptionPane.showMessageDialog(
                    this,
                    "This Book ID already exists."
                );

                return;
            }

            // Create and store new book
            Book newBook = new Book(
                id, title, author, category, "Available"
            );

            books.add(newBook);

            refreshTable();
            dashboard.booksChanged();

            JOptionPane.showMessageDialog(
                this,
                "Book added successfully!"
            );
        }
    }


    // Edit book
    private void editBook() {

        Book selectedBook = getSelectedBook();

        if (selectedBook == null) {
            return;
        }

        JTextField idField = new JTextField(selectedBook.getId());
        JTextField titleField = new JTextField(selectedBook.getTitle());
        JTextField authorField = new JTextField(selectedBook.getAuthor());
        JTextField categoryField = new JTextField(selectedBook.getCategory());

        String[] statuses = {"Available", "Borrowed"};

        JComboBox<String> statusBox = new JComboBox<>(statuses);

        statusBox.setSelectedItem(selectedBook.getStatus());

        JPanel formPanel = new JPanel(
            new GridLayout(5, 2, 10, 10)
        );

        formPanel.add(new JLabel("Book ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Book Title:"));
        formPanel.add(titleField);

        formPanel.add(new JLabel("Author:"));
        formPanel.add(authorField);

        formPanel.add(new JLabel("Category:"));
        formPanel.add(categoryField);

        formPanel.add(new JLabel("Status:"));
        formPanel.add(statusBox);

        int result = JOptionPane.showConfirmDialog(
            this,
            formPanel,
            "Edit Book",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {

            String id = idField.getText().trim();
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();
            String category = categoryField.getText().trim();
            String status = statusBox.getSelectedItem().toString();

            // Validate empty fields
            if (id.isEmpty() || title.isEmpty()
                    || author.isEmpty() || category.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields."
                );

                return;
            }

            // Check duplicate ID
            Book existingBook = findBookById(id);

            if (existingBook != null && existingBook != selectedBook) {

                JOptionPane.showMessageDialog(
                    this,
                    "This Book ID already exists."
                );

                return;
            }

            // Update book details
            selectedBook.setId(id);
            selectedBook.setTitle(title);
            selectedBook.setAuthor(author);
            selectedBook.setCategory(category);
            selectedBook.setStatus(status);

            refreshTable();
            dashboard.booksChanged();

            JOptionPane.showMessageDialog(
                this,
                "Book updated successfully!"
            );
        }
    }


    // Delete book
    private void deleteBook() {

        Book selectedBook = getSelectedBook();

        if (selectedBook == null) {
            return;
        }

        int result = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this book?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {

            books.remove(selectedBook);

            refreshTable();
            dashboard.booksChanged();

            JOptionPane.showMessageDialog(
                this,
                "Book deleted successfully!"
            );
        }
    }

}
