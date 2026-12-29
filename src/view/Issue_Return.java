
package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import model.BorrowRequest;

import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Queue;

public class Issue_Return extends JPanel {

    // Colors
    private Color darkColor = new Color(28, 27, 41);
    private Color goldColor = new Color(217, 181, 109);
    private Color backgroundColor = new Color(18, 18, 24);
    private Color titleColor = new Color(100, 255, 218);
    private Color welcomeColor = new Color(160, 160, 178);

    // Panels
    private JPanel headerPanel;
    private JPanel mainPanel;
    private JPanel searchPanel;
    private JPanel actionButtonsPanel;
    private JPanel actionsPanel;
    private JPanel topPanel;

    // Components
    private JTable loansTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;

    private DefaultComboBoxModel<String> availableBooksModel;

    private JButton searchButton;
    private JButton issueButton;
    private JButton issueApprovedButton;
    private JButton returnButton;

    private JLabel summaryLabel;

    private int nextLoanNumber = 4;

    // Shared queue from LibrarianDashboard
    private Queue<BorrowRequest> approvedRequests;


    public Issue_Return(Queue<BorrowRequest> approvedRequests) {

        this.approvedRequests = approvedRequests;

        setLayout(new BorderLayout(0, 25));
        setBackground(backgroundColor);

        setBorder(
            BorderFactory.createEmptyBorder(30, 35, 30, 35)
        );

        // Create panels
        createHeaderPanel();
        createSearchPanel();
        createActionPanel();
        // createTablePanel();

        // Combine search and action buttons
        topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(backgroundColor);

        topPanel.add(searchPanel, BorderLayout.WEST);
        topPanel.add(actionsPanel, BorderLayout.EAST);

        // Main panel
        mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setBackground(backgroundColor);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Table
        JScrollPane scrollPane = createLoanTable();

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(headerPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);

        // Available books
        availableBooksModel = new DefaultComboBoxModel<>(new String[]{
            "B001 - Java Programming",
            "B003 - Database Systems",
            "B005 - Computer Networks"
        });

        // Button actions
        searchButton.addActionListener(e -> searchLoan());
        issueButton.addActionListener(e -> issueBook());
        issueApprovedButton.addActionListener(e -> issueApprovedRequest());
        returnButton.addActionListener(e -> returnBook());

        loansTable.getSelectionModel().addListSelectionListener(
            e -> updateReturnButton()
        );

        updateSummary();
    }


    // Create header panel
    private void createHeaderPanel() {

        headerPanel = new JPanel();

        headerPanel.setLayout(
            new BoxLayout(headerPanel, BoxLayout.Y_AXIS)
        );

        headerPanel.setBackground(backgroundColor);

        JLabel heading = new JLabel("Issue / Return");
        heading.setFont(new Font("Arial", Font.BOLD, 40));
        heading.setForeground(titleColor);

        JLabel description = new JLabel(
            "Issue available books and record returned loans"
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
            "Search", goldColor, darkColor, 145
        );

        searchPanel.add(searchField);
        searchPanel.add(searchButton);
    }


    // Create action panel
    private void createActionPanel() {

        actionsPanel = new JPanel(new BorderLayout());
        actionsPanel.setBackground(backgroundColor);

        summaryLabel = new JLabel();
        summaryLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        summaryLabel.setForeground(welcomeColor);

        actionButtonsPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );

        actionButtonsPanel.setBackground(backgroundColor);

        issueButton = createButton(
            "Issue Book", goldColor, darkColor, 115
        );

        issueApprovedButton = createButton(
            "Issue Approved Next",
            new Color(80, 100, 140),
            Color.WHITE,
            175
        );

        returnButton = createButton(
            "Return Selected",
            new Color(65, 125, 110),
            Color.WHITE,
            145
        );

        returnButton.setEnabled(false);

        actionButtonsPanel.add(issueButton);
        actionButtonsPanel.add(issueApprovedButton);
        actionButtonsPanel.add(returnButton);

        actionsPanel.add(actionButtonsPanel, BorderLayout.EAST);
    }


    // Create loan table
    private JScrollPane createLoanTable() {

        String[] columns = {
            "Loan ID", "Student ID", "Student Name",
            "Book ID", "Book Title", "Issue Date",
            "Due Date", "Return Date", "Status"
        };

        Object[][] data = {

            {"L001", "S002", "Rohan Thapa", "B002",
                "Python Basics", "2026-12-10", "2026-12-24", "-", "Borrowed"},

            {"L002", "S004", "Kiran Rai", "B004",
                "Artificial Intelligence", "2026-12-16", "2026-12-30", "-", "Borrowed"},

            {"L003", "S001", "Asha Sharma", "B005",
                "Computer Networks", "2026-11-01", "2026-11-15",
                "2026-11-13", "Returned"}
        };

        tableModel = new DefaultTableModel(data, columns) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        loansTable = new JTable(tableModel);

        loansTable.setRowHeight(45);
        loansTable.setFont(new Font("Arial", Font.PLAIN, 14));

        loansTable.setBackground(darkColor);
        loansTable.setForeground(Color.WHITE);

        loansTable.setGridColor(new Color(55, 55, 70));
        loansTable.setSelectionBackground(new Color(65, 60, 85));
        loansTable.setSelectionForeground(Color.WHITE);

        loansTable.setShowVerticalLines(false);

        loansTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        // Table heading style
        loansTable.getTableHeader().setBackground(
            new Color(40, 39, 55)
        );

        loansTable.getTableHeader().setForeground(goldColor);

        loansTable.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        loansTable.getTableHeader().setPreferredSize(
            new Dimension(0, 45)
        );

        // Scroll pane
        JScrollPane scrollPane = new JScrollPane(loansTable);

        scrollPane.setBorder(
            BorderFactory.createLineBorder(new Color(55, 55, 70))
        );

        scrollPane.getViewport().setBackground(darkColor);

        return scrollPane;
    }


    // Create buttons
    private JButton createButton(
            String text, Color background,
            Color foreground, int width) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(background);
        button.setForeground(foreground);

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setPreferredSize(new Dimension(width, 42));

        return button;
    }


    // Linear Search
    private void searchLoan() {

        String searchId = searchField.getText().trim();

        boolean found = false;

        for (int i = 0; i < tableModel.getRowCount(); i++) {

            if (tableModel.getValueAt(i, 0).toString().equals(searchId)) {

                loansTable.setRowSelectionInterval(i, i);

                JOptionPane.showMessageDialog(
                    this,
                    "Loan Found!\n"
                    + "Loan ID: " + tableModel.getValueAt(i, 0) + "\n"
                    + "Student ID: " + tableModel.getValueAt(i, 1) + "\n"
                    + "Student Name: " + tableModel.getValueAt(i, 2) + "\n"
                    + "Book ID: " + tableModel.getValueAt(i, 3) + "\n"
                    + "Book Title: " + tableModel.getValueAt(i, 4) + "\n"
                    + "Issue Date: " + tableModel.getValueAt(i, 5) + "\n"
                    + "Due Date: " + tableModel.getValueAt(i, 6) + "\n"
                    + "Return Date: " + tableModel.getValueAt(i, 7) + "\n"
                    + "Status: " + tableModel.getValueAt(i, 8)
                );

                found = true;
                break;
            }
        }

        if (found == false) {

            loansTable.clearSelection();

            JOptionPane.showMessageDialog(
                this, "Loan not found!"
            );
        }
    }


    // Update Return button
    private void updateReturnButton() {

        int selectedRow = loansTable.getSelectedRow();

        boolean isBorrowed = false;

        if (selectedRow != -1) {

            String status = tableModel.getValueAt(selectedRow, 8).toString();

            if (status.equals("Borrowed")) {
                isBorrowed = true;
            }
        }

        returnButton.setEnabled(isBorrowed);
    }


    // Issue next approved request using Queue
    private void issueApprovedRequest() {

        if (approvedRequests.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "There are no approved requests waiting to be issued."
            );

            return;
        }

        // Get the first approved request
        BorrowRequest request = approvedRequests.peek();

        String bookChoice = request.getBookId()
            + " - " + request.getBookTitle();

        // Check book availability
        if (availableBooksModel.getIndexOf(bookChoice) == -1) {

            JOptionPane.showMessageDialog(
                this,
                request.getBookTitle()
                    + " is currently unavailable.\n"
                    + "The approved request will remain in the queue."
            );

            return;
        }

        int result = JOptionPane.showConfirmDialog(
            this,
            "Issue \"" + request.getBookTitle() + "\" to "
                + request.getStudentName() + "?",
            "Confirm Book Issue",
            JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {

            LocalDate issueDate = LocalDate.now();
            LocalDate dueDate = issueDate.plusDays(14);

            addLoan(
                request.getStudentId(),
                request.getStudentName(),
                request.getBookId(),
                request.getBookTitle(),
                issueDate,
                dueDate
            );

            // Remove book from available books
            availableBooksModel.removeElement(bookChoice);

            // Remove request from Queue
            approvedRequests.poll();

            JOptionPane.showMessageDialog(
                this,
                "Approved request issued successfully!"
            );
        }
    }


    // Manually issue a book
    private void issueBook() {

        if (availableBooksModel.getSize() == 0) {

            JOptionPane.showMessageDialog(
                this,
                "There are no available books to issue."
            );

            return;
        }

        String[] activeMembers = {
            "S001 - Asha Sharma",
            "S002 - Rohan Thapa",
            "S004 - Kiran Rai"
        };

        JComboBox<String> memberBox = new JComboBox<>(activeMembers);
        JComboBox<String> bookBox = new JComboBox<>(availableBooksModel);

        JTextField issueDateField = new JTextField(
            LocalDate.now().toString()
        );

        JTextField dueDateField = new JTextField(
            LocalDate.now().plusDays(14).toString()
        );

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        formPanel.add(new JLabel("Active Member:"));
        formPanel.add(memberBox);

        formPanel.add(new JLabel("Available Book:"));
        formPanel.add(bookBox);

        formPanel.add(new JLabel("Issue Date (yyyy-mm-dd):"));
        formPanel.add(issueDateField);

        formPanel.add(new JLabel("Due Date (yyyy-mm-dd):"));
        formPanel.add(dueDateField);

        int result = JOptionPane.showConfirmDialog(
            this,
            formPanel,
            "Issue a Book",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        LocalDate issueDate;
        LocalDate dueDate;

        try {

            issueDate = LocalDate.parse(issueDateField.getText().trim());
            dueDate = LocalDate.parse(dueDateField.getText().trim());

        } catch (DateTimeParseException e) {

            JOptionPane.showMessageDialog(
                this,
                "Enter both dates in yyyy-mm-dd format.",
                "Invalid Date",
                JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        if (dueDate.isBefore(issueDate)) {

            JOptionPane.showMessageDialog(
                this,
                "The due date cannot be before the issue date.",
                "Invalid Dates",
                JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        String memberChoice = memberBox.getSelectedItem().toString();
        String bookChoice = bookBox.getSelectedItem().toString();

        String studentId = getId(memberChoice);
        String studentName = getName(memberChoice);

        String bookId = getId(bookChoice);
        String bookTitle = getName(bookChoice);

        addLoan(
            studentId,
            studentName,
            bookId,
            bookTitle,
            issueDate,
            dueDate
        );

        availableBooksModel.removeElement(bookChoice);
    }


    // Add loan to table
    private void addLoan(
            String studentId, String studentName,
            String bookId, String bookTitle,
            LocalDate issueDate, LocalDate dueDate) {

        String loanId = String.format("L%03d", nextLoanNumber);

        tableModel.addRow(new Object[]{
            loanId,
            studentId,
            studentName,
            bookId,
            bookTitle,
            issueDate.toString(),
            dueDate.toString(),
            "-",
            "Borrowed"
        });

        nextLoanNumber++;

        updateSummary();
    }


    // Return selected book
    private void returnBook() {

        int selectedRow = loansTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Please select a borrowed loan to return."
            );

            return;
        }

        if (!tableModel.getValueAt(selectedRow, 8).toString().equals("Borrowed")) {

            JOptionPane.showMessageDialog(
                this,
                "This book has already been returned."
            );

            return;
        }

        String studentName = tableModel.getValueAt(selectedRow, 2).toString();
        String bookId = tableModel.getValueAt(selectedRow, 3).toString();
        String bookTitle = tableModel.getValueAt(selectedRow, 4).toString();

        String bookChoice = bookId + " - " + bookTitle;

        int result = JOptionPane.showConfirmDialog(
            this,
            "Record the return of \"" + bookTitle
                + "\" from " + studentName + "?",
            "Confirm Book Return",
            JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {

            tableModel.setValueAt(
                LocalDate.now().toString(), selectedRow, 7
            );

            tableModel.setValueAt(
                "Returned", selectedRow, 8
            );

            if (availableBooksModel.getIndexOf(bookChoice) == -1) {
                availableBooksModel.addElement(bookChoice);
            }

            updateSummary();
            updateReturnButton();
        }
    }


    // Get ID before separator
    private String getId(String choice) {

        return choice.substring(0, choice.indexOf(" - "));
    }


    // Get name after separator
    private String getName(String choice) {

        return choice.substring(choice.indexOf(" - ") + 3);
    }


    // Update loan summary
    private void updateSummary() {

        int borrowedCount = 0;
        int returnedCount = 0;

        for (int row = 0; row < tableModel.getRowCount(); row++) {

            String status = tableModel.getValueAt(row, 8).toString();

            if (status.equals("Borrowed")) {
                borrowedCount++;
            } else if (status.equals("Returned")) {
                returnedCount++;
            }
        }

        summaryLabel.setText(
            "Currently borrowed: " + borrowedCount
            + "     Returned: " + returnedCount
        );
    }

}
