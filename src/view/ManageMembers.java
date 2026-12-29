
package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ManageMembers extends JPanel {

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

    // Buttons
    private JButton searchButton;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;

    // Search field
    private JTextField searchField;

    // Table
    private JTable membersTable;
    private DefaultTableModel tableModel;

    // Store members using ArrayList
    private ArrayList<Member> members = new ArrayList<>();

    public ManageMembers() {

        setLayout(new BorderLayout(0, 25));
        setBackground(backgroundColor);

        setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));

        // Sample members
        members.add(new Member("S001", "Asha Sharma",
                "asha.sharma", "asha@example.com", "Active"));

        members.add(new Member("S002", "Rohan Thapa",
                "rohan.thapa", "rohan@example.com", "Active"));

        members.add(new Member("S003", "Mina Gurung",
                "mina.gurung", "mina@example.com", "Inactive"));

        members.add(new Member("S004", "Kiran Rai",
                "kiran.rai", "kiran@example.com", "Active"));

        members.add(new Member("S005", "Sita Lama",
                "sita.lama", "sita@example.com", "Inactive"));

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
        searchButton.addActionListener(e -> searchMember());
        addButton.addActionListener(e -> addMember());
        editButton.addActionListener(e -> editMember());
        deleteButton.addActionListener(e -> deleteMember());
    }

    // Create header panel
    private void createHeaderPanel() {

        headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(backgroundColor);

        heading = new JLabel("Manage Members");
        heading.setFont(new Font("Arial", Font.BOLD, 40));
        heading.setForeground(titleColor);

        description = new JLabel("View and manage library members");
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

        buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(backgroundColor);

        addButton = createButton("+ Add Member", goldColor, darkColor);

        editButton = createButton(
                "Edit", new Color(80, 100, 140), Color.WHITE);

        deleteButton = createButton(
                "Delete", new Color(170, 65, 65), Color.WHITE);

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
    }

    // Create table panel
    private void createTablePanel() {

        tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(backgroundColor);

        String[] columns = {
            "Student ID",
            "Full Name",
            "Username",
            "Email",
            "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        membersTable = new JTable(tableModel);

        membersTable.setRowHeight(45);
        membersTable.setFont(new Font("Arial", Font.PLAIN, 14));
        membersTable.setBackground(darkColor);
        membersTable.setForeground(Color.WHITE);
        membersTable.setGridColor(new Color(55, 55, 70));
        membersTable.setSelectionBackground(new Color(65, 60, 85));
        membersTable.setSelectionForeground(Color.WHITE);
        membersTable.setShowVerticalLines(false);
        membersTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Table heading style
        membersTable.getTableHeader().setBackground(new Color(40, 39, 55));
        membersTable.getTableHeader().setForeground(goldColor);
        membersTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        membersTable.getTableHeader().setPreferredSize(new Dimension(0, 45));

        refreshTable();

        JScrollPane scrollPane = new JScrollPane(membersTable);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(new Color(55, 55, 70)));

        scrollPane.getViewport().setBackground(darkColor);

        tablePanel.add(scrollPane, BorderLayout.CENTER);
    }

    // Create buttons
    private JButton createButton(String text, Color background, Color foreground) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(125, 42));

        return button;
    }

    // Display ArrayList data in JTable
    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Member member : members) {

            tableModel.addRow(new Object[]{
                member.getStudentId(),
                member.getFullName(),
                member.getUsername(),
                member.getEmail(),
                member.getStatus()
            });
        }
    }

    // Linear Search
    private void searchMember() {

        String searchId = searchField.getText().trim();

        boolean found = false;

        for (int i = 0; i < members.size(); i++) {

            if (members.get(i).getStudentId().equals(searchId)) {

                Member member = members.get(i);

                JOptionPane.showMessageDialog(this,
                        "Member Found!\n"
                        + "Student ID: " + member.getStudentId() + "\n"
                        + "Name: " + member.getFullName() + "\n"
                        + "Email: " + member.getEmail());

                found = true;
                break;
            }
        }

        if (found == false) {
            JOptionPane.showMessageDialog(this, "Member not found!");
        }
    }

    // Add member
    private void addMember() {

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField usernameField = new JTextField();
        JTextField emailField = new JTextField();

        JComboBox<String> statusBox = createStatusBox("Active");

        JPanel formPanel = createMemberForm(
                idField, nameField, usernameField, emailField, statusBox);

        int result = JOptionPane.showConfirmDialog(
                this,
                formPanel,
                "Add New Member",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String username = usernameField.getText().trim();
            String email = emailField.getText().trim();
            String status = statusBox.getSelectedItem().toString();

            if (hasEmptyFields(id, name, username, email)) {

                JOptionPane.showMessageDialog(this, "Please fill in all fields.");
                return;
            }

            if (studentIdExists(id)) {

                JOptionPane.showMessageDialog(this, "Student ID already exists.");
                return;
            }

            Member member = new Member(id, name, username, email, status);

            members.add(member);

            refreshTable();

            JOptionPane.showMessageDialog(this, "Member added successfully!");
        }
    }

    // Edit member
    private void editMember() {

        int selectedRow = membersTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(this, "Please select a member to edit.");
            return;
        }

        Member member = members.get(selectedRow);

        JTextField idField = new JTextField(member.getStudentId());
        JTextField nameField = new JTextField(member.getFullName());
        JTextField usernameField = new JTextField(member.getUsername());
        JTextField emailField = new JTextField(member.getEmail());

        JComboBox<String> statusBox = createStatusBox(member.getStatus());

        JPanel formPanel = createMemberForm(
                idField, nameField, usernameField, emailField, statusBox);

        int result = JOptionPane.showConfirmDialog(
                this,
                formPanel,
                "Edit Member",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String username = usernameField.getText().trim();
            String email = emailField.getText().trim();
            String status = statusBox.getSelectedItem().toString();

            if (hasEmptyFields(id, name, username, email)) {

                JOptionPane.showMessageDialog(this, "Please fill in all fields.");
                return;
            }

            // Check duplicate ID
            for (int i = 0; i < members.size(); i++) {

                if (i != selectedRow &&
                        members.get(i).getStudentId().equals(id)) {

                    JOptionPane.showMessageDialog(this, "Student ID already exists.");
                    return;
                }
            }

            // Update member details
            member.setStudentId(id);
            member.setFullName(name);
            member.setUsername(username);
            member.setEmail(email);
            member.setStatus(status);

            refreshTable();

            JOptionPane.showMessageDialog(this, "Member updated successfully!");
        }
    }

    // Delete member
    private void deleteMember() {

        int selectedRow = membersTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(this, "Please select a member to delete.");
            return;
        }

        int result = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this member?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {

            members.remove(selectedRow);

            refreshTable();

            JOptionPane.showMessageDialog(this, "Member deleted successfully!");
        }
    }

    // Create member form
    private JPanel createMemberForm(
            JTextField idField,
            JTextField nameField,
            JTextField usernameField,
            JTextField emailField,
            JComboBox<String> statusBox) {

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        formPanel.add(new JLabel("Student ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Full Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Username:"));
        formPanel.add(usernameField);

        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);

        formPanel.add(new JLabel("Status:"));
        formPanel.add(statusBox);

        return formPanel;
    }

    // Create status options
    private JComboBox<String> createStatusBox(String selectedStatus) {

        String[] statuses = {"Active", "Inactive"};

        JComboBox<String> statusBox = new JComboBox<>(statuses);

        statusBox.setSelectedItem(selectedStatus);

        return statusBox;
    }

    // Check empty fields
    private boolean hasEmptyFields(String id, String name,
                                   String username, String email) {

        return id.isEmpty() || name.isEmpty() ||
                username.isEmpty() || email.isEmpty();
    }

    // Check duplicate student IDs
    private boolean studentIdExists(String id) {

        for (Member member : members) {

            if (member.getStudentId().equals(id)) {
                return true;
            }
        }

        return false;
    }
}
