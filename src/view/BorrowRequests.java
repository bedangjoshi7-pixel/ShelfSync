
package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Queue;
import java.util.LinkedList;

public class BorrowRequests extends JPanel{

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
    private JPanel buttonPanel;
    private JPanel tablePanel;
    private JPanel topPanel;

    // Labels
    private JLabel heading;
    private JLabel description;
    private JLabel summaryLabel;

    // Buttons
    private JButton searchButton;
    private JButton approveButton;
    private JButton rejectButton;

    // Search field
    private JTextField searchField;

    // Table
    private JTable requestsTable;
    private DefaultTableModel tableModel;

    // Queue for waiting requests
    private Queue<String> waitingQueue = new LinkedList<>();


    public BorrowRequests() {

        setLayout(new BorderLayout(0, 25));
        setBackground(backgroundColor);

        setBorder(
            BorderFactory.createEmptyBorder(30, 35, 30, 35)
        );

        // Add sample requests to the Queue
        waitingQueue.add("R001");
        waitingQueue.add("R002");
        waitingQueue.add("R004");
        waitingQueue.add("R006");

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

        // Button actions
        searchButton.addActionListener(e -> searchRequest());

        approveButton.addActionListener(
            e -> updateRequestStatus("Approved")
        );

        rejectButton.addActionListener(
            e -> updateRequestStatus("Rejected")
        );

        updateSummary();
        updateActionButtons();
    }


    // Create header panel
    private void createHeaderPanel() {

        headerPanel = new JPanel();

        headerPanel.setLayout(
            new BoxLayout(headerPanel, BoxLayout.Y_AXIS)
        );

        headerPanel.setBackground(backgroundColor);

        heading = new JLabel("Borrow Requests");
        heading.setFont(new Font("Arial", Font.BOLD, 40));
        heading.setForeground(titleColor);

        description = new JLabel(
            "Review and respond to member book requests"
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

        approveButton = createButton(
            "Approve Next", goldColor, darkColor
        );

        rejectButton = createButton(
            "Reject Next", new Color(170, 65, 65), Color.WHITE
        );

        buttonPanel.add(approveButton);
        buttonPanel.add(rejectButton);

        summaryLabel = new JLabel();
        summaryLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        summaryLabel.setForeground(welcomeColor);
    }


    // Create table panel
    private void createTablePanel() {

        tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(backgroundColor);

        String[] columns = {
            "Request ID",
            "Student ID",
            "Student Name",
            "Book ID",
            "Book Title",
            "Request Date",
            "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // Sample requests
        tableModel.addRow(new Object[]{
            "R001", "S001", "Asha Sharma",
            "B002", "Python Basics", "2026-12-18", "Pending"
        });

        tableModel.addRow(new Object[]{
            "R002", "S002", "Rohan Thapa",
            "B004", "Artificial Intelligence", "2026-12-18", "Pending"
        });

        tableModel.addRow(new Object[]{
            "R003", "S003", "Mina Gurung",
            "B001", "Java Programming", "2026-12-17", "Approved"
        });

        tableModel.addRow(new Object[]{
            "R004", "S004", "Kiran Rai",
            "B005", "Computer Networks", "2026-12-16", "Pending"
        });

        tableModel.addRow(new Object[]{
            "R005", "S005", "Sita Lama",
            "B003", "Database Systems", "2026-12-15", "Rejected"
        });

        tableModel.addRow(new Object[]{
            "R006", "S002", "Rohan Thapa",
            "B003", "Database Systems", "2026-12-14", "Pending"
        });

        requestsTable = new JTable(tableModel);

        requestsTable.setRowHeight(45);
        requestsTable.setFont(new Font("Arial", Font.PLAIN, 14));

        requestsTable.setBackground(darkColor);
        requestsTable.setForeground(Color.WHITE);

        requestsTable.setGridColor(new Color(55, 55, 70));
        requestsTable.setSelectionBackground(new Color(65, 60, 85));
        requestsTable.setSelectionForeground(Color.WHITE);

        requestsTable.setShowVerticalLines(false);

        requestsTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        // Table heading style
        requestsTable.getTableHeader().setBackground(
            new Color(40, 39, 55)
        );

        requestsTable.getTableHeader().setForeground(goldColor);

        requestsTable.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        requestsTable.getTableHeader().setPreferredSize(
            new Dimension(0, 45)
        );

        // Scroll pane
        JScrollPane scrollPane = new JScrollPane(requestsTable);

        scrollPane.setBorder(
            BorderFactory.createLineBorder(new Color(55, 55, 70))
        );

        scrollPane.getViewport().setBackground(darkColor);

        tablePanel.add(summaryLabel, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
    }


    // Create buttons
    private JButton createButton(
            String text, Color background, Color foreground) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(background);
        button.setForeground(foreground);

        button.setFocusPainted(false);
        button.setBorderPainted(false);

        button.setPreferredSize(new Dimension(145, 42));

        return button;
    }


    // Linear Search
    private void searchRequest() {

        String searchId = searchField.getText().trim();

        boolean found = false;

        for (int i = 0; i < tableModel.getRowCount(); i++) {

            if (tableModel.getValueAt(i, 0).toString().equals(searchId)) {

                JOptionPane.showMessageDialog(this,
                    "Request Found!\n"
                    + "Request ID: " + tableModel.getValueAt(i, 0) + "\n"
                    + "Student ID: " + tableModel.getValueAt(i, 1) + "\n"
                    + "Student Name: " + tableModel.getValueAt(i, 2) + "\n"
                    + "Book ID: " + tableModel.getValueAt(i, 3) + "\n"
                    + "Book Title: " + tableModel.getValueAt(i, 4) + "\n"
                    + "Request Date: " + tableModel.getValueAt(i, 5) + "\n"
                    + "Status: " + tableModel.getValueAt(i, 6)
                );

                found = true;
                break;
            }
        }

        if (found == false) {
            JOptionPane.showMessageDialog(this, "Request not found!");
        }
    }


    // Update request status using Queue
    private void updateRequestStatus(String newStatus) {

        // Get the first waiting request
        String requestId = waitingQueue.peek();

        if (requestId == null) {

            JOptionPane.showMessageDialog(
                this,
                "There are no pending requests."
            );

            return;
        }

        int requestRow = -1;

        // Find the request in the table
        for (int i = 0; i < tableModel.getRowCount(); i++) {

            if (tableModel.getValueAt(i, 0).toString().equals(requestId)) {

                requestRow = i;
                break;
            }
        }

        if (requestRow == -1) {
            return;
        }

        String studentName = tableModel.getValueAt(requestRow, 2).toString();
        String bookTitle = tableModel.getValueAt(requestRow, 4).toString();

        int result = JOptionPane.showConfirmDialog(
            this,
            newStatus + " " + studentName
            + "'s request for " + bookTitle + "?",
            newStatus + " Borrow Request",
            JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {

            // Update the request status
            tableModel.setValueAt(newStatus, requestRow, 6);

            // Remove the processed request from the Queue
            waitingQueue.poll();

            updateSummary();
            updateActionButtons();

            JOptionPane.showMessageDialog(
                this,
                "Request " + newStatus.toLowerCase() + " successfully!"
            );
        }
    }


    // Update the summary
    private void updateSummary() {

        int pendingCount = 0;

        for (int i = 0; i < tableModel.getRowCount(); i++) {

            if (tableModel.getValueAt(i, 6).toString().equals("Pending")) {
                pendingCount++;
            }
        }

        summaryLabel.setText(
            "Pending Requests: " + pendingCount
            + "     Total Requests: " + tableModel.getRowCount()
        );
    }


    // Enable or disable buttons
    private void updateActionButtons() {

        if (waitingQueue.isEmpty()) {

            approveButton.setEnabled(false);
            rejectButton.setEnabled(false);

        } else {

            approveButton.setEnabled(true);
            rejectButton.setEnabled(true);
        }
    }

}
