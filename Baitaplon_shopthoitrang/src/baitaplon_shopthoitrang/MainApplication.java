package baitaplon_shopthoitrang;

import javax.swing.*;
import java.awt.*;

public class MainApplication extends JFrame {
    private JPanel mainPanel;
    private CardLayout cardLayout;
    
    // Các panel chính
    private ProductPanel productPanel;
    private CustomerPanel customerPanel;
    private OrderPanel orderPanel;
    private ReportPanel reportPanel;
    
    public MainApplication() {
        initializeComponents();
        setupLayout();
        setupMenu();
    }
    
    private void initializeComponents() {
        setTitle("Quản Lý Cửa Hàng Thời Trang");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // Khởi tạo các panel
        productPanel = new ProductPanel();
        customerPanel = new CustomerPanel();
        orderPanel = new OrderPanel();
        reportPanel = new ReportPanel();
        
        // Kết nối dữ liệu giữa các panel
        connectPanels();
        
        // Thêm các panel vào mainPanel
        mainPanel.add(productPanel, "PRODUCT");
        mainPanel.add(customerPanel, "CUSTOMER");
        mainPanel.add(orderPanel, "ORDER");
        mainPanel.add(reportPanel, "REPORT");
    }
    
    private void connectPanels() {
        // Cập nhật dữ liệu cho report panel khi chuyển sang tab báo cáo
        reportPanel.setData(productPanel.getProducts(), customerPanel.getCustomers(), orderPanel.getOrders());
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private void setupMenu() {
        // Tạo panel nút bấm đơn giản thay vì menu
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Chức năng"));
        
        JButton productBtn = new JButton("Sản phẩm");
        JButton customerBtn = new JButton("Khách hàng");
        JButton orderBtn = new JButton("Đơn hàng");
        JButton reportBtn = new JButton("Báo cáo");
        
        productBtn.addActionListener(e -> {
            cardLayout.show(mainPanel, "PRODUCT");
            connectPanels();
        });
        
        customerBtn.addActionListener(e -> {
            cardLayout.show(mainPanel, "CUSTOMER");
            connectPanels();
        });
        
        orderBtn.addActionListener(e -> {
            cardLayout.show(mainPanel, "ORDER");
            connectPanels();
        });
        
        reportBtn.addActionListener(e -> {
            cardLayout.show(mainPanel, "REPORT");
            connectPanels();
        });
        
        buttonPanel.add(productBtn);
        buttonPanel.add(customerBtn);
        buttonPanel.add(orderBtn);
        buttonPanel.add(reportBtn);
        
        add(buttonPanel, BorderLayout.NORTH);
    }
}
