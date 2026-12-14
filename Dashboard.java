import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Dashboard extends JFrame {
    private String fullName;
    private String role;
    private JLabel totalProductsLabel;
    private JLabel totalSalesLabel;

    public Dashboard(String fullName, String role) {
        this.fullName = fullName;
        this.role = role;
        setTitle("Convenience Store POS - Dashboard");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel welcomeLabel = new JLabel("Welcome, " + fullName + " (" + role + ")", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(welcomeLabel, BorderLayout.NORTH);

        JPanel summaryPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        totalProductsLabel = new JLabel("Total Products: Loading...", SwingConstants.CENTER);
        totalSalesLabel = new JLabel("Total Sales: Loading...", SwingConstants.CENTER);
        totalProductsLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        totalSalesLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        summaryPanel.add(totalProductsLabel);
        summaryPanel.add(totalSalesLabel);
        add(summaryPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        JButton productsBtn = new JButton("Manage Products");
        JButton salesBtn = new JButton("View Sales");
        JButton paymentsBtn = new JButton("View Payments");
        JButton logoutBtn = new JButton("Logout");
        buttonPanel.add(productsBtn);
        buttonPanel.add(salesBtn);
        buttonPanel.add(paymentsBtn);
        buttonPanel.add(logoutBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        productsBtn.addActionListener(e -> { new ProductForm(fullName, role).setVisible(true); this.dispose(); });
        salesBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Sales Module - Paul James Laranjo"));
        paymentsBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Payments Module - Harlan Naranjo"));
        logoutBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout Confirmation", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) { new LoginForm().setVisible(true); this.dispose(); }
        });
        loadSummary();
    }

    private void loadSummary() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            PreparedStatement pst1 = conn.prepareStatement("SELECT COUNT(*) FROM products");
            ResultSet rs1 = pst1.executeQuery();
            if (rs1.next()) totalProductsLabel.setText("Total Products: " + rs1.getInt(1));
            PreparedStatement pst2 = conn.prepareStatement("SELECT IFNULL(SUM(total_amount), 0) FROM sales");
            ResultSet rs2 = pst2.executeQuery();
            if (rs2.next()) totalSalesLabel.setText("Total Sales: P" + rs2.getDouble(1));
        } catch (Exception ex) { totalProductsLabel.setText("Error: " + ex.getMessage()); }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Dashboard("Jerico Salac", "Admin").setVisible(true));
    }
}

