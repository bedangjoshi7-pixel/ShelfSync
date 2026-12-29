
package view;

import java.util.ArrayList;
import javax.swing.*;

import model.Book;
import model.BorrowRequest;

import java.awt.*;
import java.util.Queue;
import java.util.LinkedList;

public class LibrarianDashboard extends JFrame {

    // Main colors
    private Color darkColor = new Color(28, 27, 41);
    private Color goldColor = new Color(217, 181, 109);
    private Color backgroundColor = new Color(18, 18, 24);

    // Additional colors
    private Color headingColor = new Color(187, 134, 252);
    private Color titleColor = new Color(100, 255, 218);
    private Color welcomeColor = new Color(160, 160, 178);
    private Color logoutColor = new Color(235, 235, 245);

    private JPanel contentPanel;
    private CardLayout cardLayout;

    // Dashboard statistics
    private JLabel totalBooksValue;
    private JLabel availableBooksValue;
    private JLabel borrowedBooksValue;
    private JLabel registeredMembersValue;
    private JLabel pendingRequestsValue;
    private JLabel overdueBooksValue;

    // Book data
    private ArrayList<Book> books = new ArrayList<>();

    private Queue<BorrowRequest> approvedRequests = new LinkedList<>();

    public LibrarianDashboard() {

        setTitle("ShelfSync - Admin Dashboard");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Sample books
        books.add(new Book("B001", "Java Programming", "James Gosling", "Programming", "Available"));
        books.add(new Book("B002", "Python Basics", "Eric Matthes", "Programming", "Borrowed"));
        books.add(new Book("B003", "Database Systems", "Thomas Connolly", "Database", "Available"));
        books.add(new Book("B004", "Artificial Intelligence", "Stuart Russell", "AI", "Borrowed"));
        books.add(new Book("B005", "Computer Networks", "Andrew Tanenbaum", "Networking", "Available"));

        // Main container
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(230, 750));
        sidebar.setBackground(darkColor);

        // Content panel
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(backgroundColor);

        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        add(mainPanel);

        // Sidebar layout
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(
            BorderFactory.createEmptyBorder(45, 45, 40, 15)
        );

        // Sidebar heading
        JLabel heading = new JLabel("Shelf~Sync");
        heading.setForeground(headingColor);
        heading.setFont(new Font("Arial", Font.BOLD, 24));

        sidebar.add(heading);
        sidebar.add(Box.createVerticalStrut(100));

        // Navigation options
        String[] options = {
            "Dashboard",
            "Manage Books",
            "Manage Members",
            "Borrow Requests",
            "Issue / Return",
            "Shelf Locations",
            "Recent Activity"
        };

        // Navigation buttons
        for (String option : options) {

            JButton button = new JButton(option);

            button.setForeground(Color.WHITE);
            button.setBackground(darkColor);
            button.setFont(new Font("Arial", Font.PLAIN, 15));

            button.setAlignmentX(Component.LEFT_ALIGNMENT);
            button.setMaximumSize(new Dimension(200, 45));

            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setContentAreaFilled(false);

            button.addActionListener(e -> {
                cardLayout.show(contentPanel, option);
            });

            sidebar.add(button);
            sidebar.add(Box.createVerticalStrut(10));
        }

        // Logout button
        sidebar.add(Box.createVerticalGlue());

        JButton logoutButton = new JButton("<- Logout ->");

        logoutButton.setForeground(logoutColor);
        logoutButton.setBackground(darkColor);
        logoutButton.setFont(new Font("Arial", Font.PLAIN, 15));

        logoutButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        logoutButton.setMaximumSize(new Dimension(200, 45));
        logoutButton.setFocusPainted(false);

        logoutButton.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        sidebar.add(logoutButton);

        // Dashboard page
        JPanel dashboardPanel = new JPanel(new BorderLayout(0, 30));
        dashboardPanel.setBackground(backgroundColor);

        dashboardPanel.setBorder(
            BorderFactory.createEmptyBorder(30, 35, 30, 35)
        );

        // Header panel
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(backgroundColor);

        JLabel dashboardTitle = new JLabel("Dashboard");
        dashboardTitle.setFont(new Font("Arial", Font.BOLD, 40));
        dashboardTitle.setForeground(titleColor);

        JLabel welcomeLabel = new JLabel("Welcome back, Librarian!");
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 28));
        welcomeLabel.setForeground(welcomeColor);

        headerPanel.add(dashboardTitle);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(welcomeLabel);

        dashboardPanel.add(headerPanel, BorderLayout.NORTH);

        // Statistics panel
        JPanel statisticsPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        statisticsPanel.setBackground(backgroundColor);

        totalBooksValue = new JLabel("0");
        availableBooksValue = new JLabel("0");
        borrowedBooksValue = new JLabel("0");

        registeredMembersValue = new JLabel("340");
        pendingRequestsValue = new JLabel("0");
        overdueBooksValue = new JLabel("0");

        updateBookStatistics();

        statisticsPanel.add(createStatCard("Total Books", totalBooksValue));
        statisticsPanel.add(createStatCard("Available Books", availableBooksValue));
        statisticsPanel.add(createStatCard("Borrowed Books", borrowedBooksValue));
        statisticsPanel.add(createStatCard("Registered Members", registeredMembersValue));
        statisticsPanel.add(createStatCard("Pending Requests", pendingRequestsValue));
        statisticsPanel.add(createStatCard("Overdue Books", overdueBooksValue));

        dashboardPanel.add(statisticsPanel, BorderLayout.CENTER);

        contentPanel.add(dashboardPanel, "Dashboard");

        // Manage Books page
        ManageBooks manageBooksPanel = new ManageBooks(books, this);
        contentPanel.add(manageBooksPanel, "Manage Books");

        // Manage Members page
        ManageMembers manageMembersPanel = new ManageMembers();
        contentPanel.add(manageMembersPanel, "Manage Members");

        // Borrow Requests page
        BorrowRequests borrowRequestsPanel = new BorrowRequests();
        contentPanel.add(borrowRequestsPanel, "Borrow Requests");

        // Issue / Return page
        Issue_Return issueReturnPanel = new Issue_Return(approvedRequests);
        contentPanel.add(issueReturnPanel, "Issue / Return");
        
        //Shelf Location page 
        ShelfLocations shelfLocations = new ShelfLocations(books,this);
        contentPanel.add(shelfLocations,"Shelf Locations");

     
        //Recent Activities page 
        RecentActivity recentActivity = new RecentActivity();
        contentPanel.add(recentActivity,"Recent Activity");

        cardLayout.show(contentPanel, "Dashboard");

        setVisible(true);
    }

    // Statistics card
    private JPanel createStatCard(String title, JLabel valueLabel) {

        JPanel card = new JPanel();

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(darkColor);

        card.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        titleLabel.setForeground(welcomeColor);

        valueLabel.setFont(new Font("Arial", Font.BOLD, 32));
        valueLabel.setForeground(goldColor);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(15));
        card.add(valueLabel);

        return card;
    }

    // Update book statistics
    private void updateBookStatistics() {

        int available = 0;

        for (Book book : books) {

            if (book.getStatus().equals("Available")) {
                available++;
            }
        }

        int total = books.size();
        int borrowed = total - available;

        totalBooksValue.setText(String.valueOf(total));
        availableBooksValue.setText(String.valueOf(available));
        borrowedBooksValue.setText(String.valueOf(borrowed));
    }

    // Refresh statistics after book changes
    public void booksChanged() {
        updateBookStatistics();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            LibrarianDashboard dashboard = new LibrarianDashboard();
            dashboard.setVisible(true);
        });
    }
}
