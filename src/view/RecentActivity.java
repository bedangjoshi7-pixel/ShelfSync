
package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Stack;

public class RecentActivity extends JPanel {

    // Colors
    private Color darkColor = new Color(28, 27, 41);
    private Color goldColor = new Color(217, 181, 109);
    private Color backgroundColor = new Color(18, 18, 24);
    private Color titleColor = new Color(100, 255, 218);
    private Color welcomeColor = new Color(160, 160, 178);

    // Stack for storing activities
    private Stack<String> activities = new Stack<>();

    private DefaultTableModel tableModel;
    private JTable activityTable;

    public RecentActivity() {

        setLayout(new BorderLayout(0, 25));
        setBackground(backgroundColor);
        setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));

        // Sample activities
        activities.push("Book B001 - Database Systems added");
        activities.push("Book B002 - Java Programming updated");
        activities.push("Book B003 - Python Basics deleted");
        activities.push("Book B004 - Computer Networks added");
        activities.push("Book B005 - AI Fundamentals updated");

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(backgroundColor);

        JLabel heading = new JLabel("Recent Activity");
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(titleColor);

        JLabel subtitle = new JLabel("View the latest activities in your library.");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(welcomeColor);

        headerPanel.add(heading);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(subtitle);

        // Table
        String[] columns = {"Activity", "Details"};

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        activityTable = new JTable(tableModel);
        activityTable.setRowHeight(45);
        activityTable.setFont(new Font("Arial", Font.PLAIN, 14));
        activityTable.setBackground(darkColor);
        activityTable.setForeground(Color.WHITE);
        activityTable.setGridColor(new Color(55, 55, 65));
        activityTable.setSelectionBackground(new Color(70, 65, 90));
        activityTable.setSelectionForeground(Color.WHITE);

        activityTable.getTableHeader().setBackground(goldColor);
        activityTable.getTableHeader().setForeground(Color.BLACK);
        activityTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        activityTable.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(activityTable);
        scrollPane.getViewport().setBackground(darkColor);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        // Buttons
        JButton addButton = createButton("+ Add Activity");
        JButton removeButton = createButton("Remove Latest");

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(backgroundColor);

        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);

        // Top panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(backgroundColor);
        topPanel.add(headerPanel, BorderLayout.WEST);
        topPanel.add(buttonPanel, BorderLayout.EAST);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(backgroundColor);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);

        // Button actions
        addButton.addActionListener(e -> addActivity());
        removeButton.addActionListener(e -> removeLatest());

        refreshTable();
    }

    // Create buttons
    private JButton createButton(String text) {

        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(145, 38));
        button.setBackground(goldColor);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        return button;
    }

    // Refresh table
    private void refreshTable() {

        tableModel.setRowCount(0);

        // Display newest activity first
        for (int i = activities.size() - 1; i >= 0; i--) {

            tableModel.addRow(new Object[]{
                "Library Activity",
                activities.get(i)
            });
        }
    }

    // Add new activity
    private void addActivity() {

        String activity = JOptionPane.showInputDialog(
            this,
            "Enter activity details:"
        );

        if (activity != null && !activity.trim().isEmpty()) {

            activities.push(activity);

            refreshTable();

            JOptionPane.showMessageDialog(
                this,
                "Activity added successfully!"
            );
        }
    }

    // Remove latest activity
    private void removeLatest() {

        if (activities.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "There are no activities to remove."
            );

            return;
        }

        activities.pop();

        refreshTable();

        JOptionPane.showMessageDialog(
            this,
            "Latest activity removed!"
        );
    }
}
