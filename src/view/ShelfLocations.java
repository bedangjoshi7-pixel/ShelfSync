
package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import model.Book;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ShelfLocations extends JPanel {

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
    private JTable locationTable;
    private DefaultTableModel tableModel;

    // Shared book collection
    private ArrayList<Book> books;
    private LibrarianDashboard dashboard;

    // Map for storing shelf locations
    private Map<String, String> shelfLocations = new HashMap<>();


    public ShelfLocations(ArrayList<Book> books, LibrarianDashboard dashboard) {

        this.books = books;
        this.dashboard = dashboard;

        setLayout(new BorderLayout(0, 25));
        setBackground(backgroundColor);

        setBorder(
            BorderFactory.createEmptyBorder(30, 35, 30, 35)
        );

        // Add sample shelf locations
        shelfLocations.put("B001", "A-01");
        shelfLocations.put("B002", "A-02");
        shelfLocations.put("B003", "B-01");
        shelfLocations.put("B004", "B-02");
        shelfLocations.put("B005", "C-01");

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

        // Display existing locations
        refreshTable();

        // Button actions
        searchButton.addActionListener(e -> searchLocation());
        addButton.addActionListener(e -> addLocation());
        editButton.addActionListener(e -> editLocation());
        deleteButton.addActionListener(e -> deleteLocation());
    }


    // Create header panel
    private void createHeaderPanel() {

        headerPanel = new JPanel();

        headerPanel.setLayout(
            new BoxLayout(headerPanel, BoxLayout.Y_AXIS)
        );

        headerPanel.setBackground(backgroundColor);

        heading = new JLabel("Shelf Locations");
        heading.setFont(new Font("Arial", Font.BOLD, 40));
        heading.setForeground(titleColor);

        description = new JLabel(
            "View and manage book shelf locations"
        );

        description.setFont(new Font("Arial", Font.PLAIN, 18));
        description.setForeground(welcomeColor);

        headerPanel.add(heading);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(description);
    }


    // Create search panel
    private void createSearchPanel() {

        searchPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 10, 0)
        );

        searchPanel.setBackground(backgroundColor);

        searchField = new JTextField(15);
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));

        searchButton = createButton(
            "Search", goldColor, darkColor
        );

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
            "+ Add Location", goldColor, darkColor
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
            "Category",
            "Shelf Location"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        locationTable = new JTable(tableModel);

        locationTable.setRowHeight(45);
        locationTable.setFont(new Font("Arial", Font.PLAIN, 14));

        locationTable.setBackground(darkColor);
        locationTable.setForeground(Color.WHITE);

        locationTable.setGridColor(new Color(55, 55, 70));
        locationTable.setSelectionBackground(new Color(65, 60, 85));
        locationTable.setSelectionForeground(Color.WHITE);

        locationTable.setShowVerticalLines(false);

        locationTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        // Table header
        locationTable.getTableHeader().setBackground(
            new Color(40, 39, 55)
        );

        locationTable.getTableHeader().setForeground(goldColor);

        locationTable.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        locationTable.getTableHeader().setPreferredSize(
            new Dimension(0, 45)
        );

        // Scroll pane
        JScrollPane scrollPane = new JScrollPane(locationTable);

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

        button.setPreferredSize(new Dimension(125, 42));

        return button;
    }


    // Find book using its ID
    private Book findBookById(String id) {

        for (Book book : books) {

            if (book.getId().equals(id)) {
                return book;
            }
        }

        return null;
    }


    // Display Map data in JTable
    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Map.Entry<String, String> entry : shelfLocations.entrySet()) {

            Book book = findBookById(entry.getKey());

            if (book != null) {

                tableModel.addRow(new Object[]{
                    book.getId(),
                    book.getTitle(),
                    book.getCategory(),
                    entry.getValue()
                });

            } else {

                tableModel.addRow(new Object[]{
                    entry.getKey(),
                    "Book not found",
                    "-",
                    entry.getValue()
                });
            }
        }
    }


    // Search shelf location
    private void searchLocation() {

        String searchId = searchField.getText().trim();

        if (searchId.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please enter a Book ID."
            );

            return;
        }

        // Get shelf location using Map
        String location = shelfLocations.get(searchId);

        if (location != null) {

            Book book = findBookById(searchId);

            String bookTitle = "Unknown";

            if (book != null) {
                bookTitle = book.getTitle();
            }

            JOptionPane.showMessageDialog(
                this,
                "Book Found!\n"
                + "Book ID: " + searchId + "\n"
                + "Book Title: " + bookTitle + "\n"
                + "Shelf Location: " + location
            );

            for (int i = 0; i < tableModel.getRowCount(); i++) {

                if (tableModel.getValueAt(i, 0).toString().equals(searchId)) {

                    locationTable.setRowSelectionInterval(i, i);
                    break;
                }
            }

        } else {

            locationTable.clearSelection();

            JOptionPane.showMessageDialog(
                this, "Shelf location not found!"
            );
        }
    }


    // Add shelf location
    private void addLocation() {

        JTextField idField = new JTextField();
        JTextField locationField = new JTextField();

        JPanel formPanel = new JPanel(
            new GridLayout(2, 2, 10, 10)
        );

        formPanel.add(new JLabel("Book ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Shelf Location:"));
        formPanel.add(locationField);

        int result = JOptionPane.showConfirmDialog(
            this,
            formPanel,
            "Add Shelf Location",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {

            String id = idField.getText().trim();
            String location = locationField.getText().trim();

            if (id.isEmpty() || location.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this, "Please fill in all fields."
                );

                return;
            }

            // Check whether book exists
            if (findBookById(id) == null) {

                JOptionPane.showMessageDialog(
                    this, "Book ID does not exist."
                );

                return;
            }

            // Check duplicate location entry
            if (shelfLocations.containsKey(id)) {

                JOptionPane.showMessageDialog(
                    this,
                    "This book already has a shelf location."
                );

                return;
            }

            // Add book ID and location to Map
            shelfLocations.put(id, location);

            refreshTable();

            JOptionPane.showMessageDialog(
                this, "Shelf location added successfully!"
            );
        }
    }


    // Edit shelf location
    private void editLocation() {

        int selectedRow = locationTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                this, "Please select a book first."
            );

            return;
        }

        String id = tableModel.getValueAt(
            selectedRow, 0
        ).toString();

        String currentLocation = shelfLocations.get(id);

        String newLocation = JOptionPane.showInputDialog(
            this,
            "Enter New Shelf Location:",
            currentLocation
        );

        if (newLocation == null || newLocation.trim().isEmpty()) {
            return;
        }

        // Update location in Map
        shelfLocations.put(id, newLocation.trim());

        refreshTable();

        JOptionPane.showMessageDialog(
            this, "Shelf location updated successfully!"
        );
    }


    // Delete shelf location
    private void deleteLocation() {

        int selectedRow = locationTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                this, "Please select a book first."
            );

            return;
        }

        String id = tableModel.getValueAt(
            selectedRow, 0
        ).toString();

        int result = JOptionPane.showConfirmDialog(
            this,
            "Remove shelf location for " + id + "?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {

            // Remove location from Map
            shelfLocations.remove(id);

            refreshTable();

            JOptionPane.showMessageDialog(
                this, "Shelf location removed successfully!"
            );
        }
    }

}
