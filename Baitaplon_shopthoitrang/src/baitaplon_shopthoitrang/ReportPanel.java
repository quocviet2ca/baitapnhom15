package baitaplon_shopthoitrang;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class ReportPanel extends JPanel {
    private JTable reportTable;
    private DefaultTableModel tableModel;
    private JLabel totalProductsLabel, totalCustomersLabel, totalOrdersLabel, totalRevenueLabel;
    private JComboBox<String> reportTypeCombo;
    private JButton generateReportButton, refreshButton, clearAllDataButton;
    
    // Dữ liệu mẫu để hiển thị báo cáo
    private List<Product> products;
    private List<Customer> customers;
    private List<Order> orders;
    
    public ReportPanel() {
        products = new ArrayList<>();
        customers = new ArrayList<>();
        orders = new ArrayList<>();
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadSampleData();
        updateStatistics();
    }
    
    private void initializeComponents() {
        // Khởi tạo bảng báo cáo
        String[] columns = {"Loại báo cáo", "Chi tiết", "Số lượng", "Giá trị"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        reportTable = new JTable(tableModel);
        reportTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Khởi tạo các label thống kê
        totalProductsLabel = new JLabel("0");
        totalCustomersLabel = new JLabel("0");
        totalOrdersLabel = new JLabel("0");
        totalRevenueLabel = new JLabel("0 VNĐ");
        
        // Khởi tạo combo box loại báo cáo
        reportTypeCombo = new JComboBox<>();
        reportTypeCombo.addItem("Tất cả");
        reportTypeCombo.addItem("Sản phẩm bán chạy");
        reportTypeCombo.addItem("Khách hàng VIP");
        reportTypeCombo.addItem("Doanh thu theo tháng");
        reportTypeCombo.addItem("Tồn kho");
        
        // Khởi tạo các nút bấm
        generateReportButton = new JButton("Tạo báo cáo");
        refreshButton = new JButton("Làm mới");
        clearAllDataButton = new JButton("Xóa tất cả dữ liệu");
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Panel chính
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Panel thống kê tổng quan
        JPanel statsPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        statsPanel.setBorder(BorderFactory.createTitledBorder("Thống kê tổng quan"));
        statsPanel.setPreferredSize(new Dimension(0, 100));
        
        statsPanel.add(createStatItem("Tổng sản phẩm:", totalProductsLabel));
        statsPanel.add(createStatItem("Tổng khách hàng:", totalCustomersLabel));
        statsPanel.add(createStatItem("Tổng đơn hàng:", totalOrdersLabel));
        statsPanel.add(createStatItem("Tổng doanh thu:", totalRevenueLabel));
        
        // Panel điều khiển báo cáo
        JPanel controlPanel = new JPanel(new FlowLayout());
        controlPanel.setBorder(BorderFactory.createTitledBorder("Điều khiển báo cáo"));
        controlPanel.add(new JLabel("Loại báo cáo:"));
        controlPanel.add(reportTypeCombo);
        
        // Làm nút bấm nổi bật hơn
        generateReportButton.setText("📊 Tạo báo cáo");
        refreshButton.setText("🔄 Làm mới");
        clearAllDataButton.setText("💥 Xóa tất cả");
        
        generateReportButton.setBackground(Color.BLUE);
        generateReportButton.setForeground(Color.WHITE);
        refreshButton.setBackground(Color.GREEN);
        clearAllDataButton.setBackground(Color.RED);
        clearAllDataButton.setForeground(Color.WHITE);
        
        controlPanel.add(generateReportButton);
        controlPanel.add(refreshButton);
        controlPanel.add(clearAllDataButton);
        
        // Panel bảng báo cáo
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Báo cáo chi tiết"));
        tablePanel.add(new JScrollPane(reportTable), BorderLayout.CENTER);
        
        // Layout chính
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(statsPanel, BorderLayout.CENTER);
        topPanel.add(controlPanel, BorderLayout.SOUTH);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private JPanel createStatItem(String label, JLabel valueLabel) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel(label), BorderLayout.WEST);
        panel.add(valueLabel, BorderLayout.EAST);
        valueLabel.setFont(valueLabel.getFont().deriveFont(Font.BOLD, 14f));
        valueLabel.setForeground(Color.BLUE);
        return panel;
    }
    
    private void setupEventHandlers() {
        generateReportButton.addActionListener(e -> generateReport());
        refreshButton.addActionListener(e -> refreshData());
        clearAllDataButton.addActionListener(e -> clearAllData());
    }
    
    private void loadSampleData() {
        // Thêm dữ liệu mẫu sản phẩm
        products.add(new Product("SP001", "Áo thun nam", "Áo", 150000, 50, "M", "Trắng", "Áo thun cotton 100%"));
        products.add(new Product("SP002", "Quần jean nữ", "Quần", 300000, 30, "L", "Xanh", "Quần jean slim fit"));
        products.add(new Product("SP003", "Váy dài", "Váy", 250000, 25, "M", "Đen", "Váy dài công sở"));
        products.add(new Product("SP004", "Áo khoác", "Áo", 500000, 20, "XL", "Xám", "Áo khoác dạ"));
        products.add(new Product("SP005", "Quần short", "Quần", 120000, 40, "S", "Xanh", "Quần short thể thao"));
        
        // Thêm dữ liệu mẫu khách hàng
        customers.add(new Customer("KH001", "Nguyễn Văn A", "0123456789", "nguyenvana@email.com", "Hà Nội", "Nam", 25));
        customers.add(new Customer("KH002", "Trần Thị B", "0987654321", "tranthib@email.com", "TP.HCM", "Nữ", 30));
        customers.add(new Customer("KH003", "Lê Văn C", "0369258147", "levanc@email.com", "Đà Nẵng", "Nam", 28));
        customers.add(new Customer("KH004", "Phạm Thị D", "0741852963", "phamthid@email.com", "Cần Thơ", "Nữ", 35));
        customers.add(new Customer("KH005", "Hoàng Văn E", "0529637418", "hoangvane@email.com", "Hải Phòng", "Nam", 32));
        
        // Thêm dữ liệu mẫu đơn hàng
        Order order1 = new Order("DH001", "KH001", "Nguyễn Văn A");
        order1.addItem(new Order.OrderItem("SP001", "Áo thun nam", 2, 150000));
        order1.addItem(new Order.OrderItem("SP002", "Quần jean nữ", 1, 300000));
        orders.add(order1);
        
        Order order2 = new Order("DH002", "KH002", "Trần Thị B");
        order2.addItem(new Order.OrderItem("SP003", "Váy dài", 1, 250000));
        order2.setStatus("Đã giao");
        orders.add(order2);
        
        Order order3 = new Order("DH003", "KH003", "Lê Văn C");
        order3.addItem(new Order.OrderItem("SP004", "Áo khoác", 1, 500000));
        order3.addItem(new Order.OrderItem("SP005", "Quần short", 2, 120000));
        order3.setStatus("Đang giao");
        orders.add(order3);
        
        Order order4 = new Order("DH004", "KH004", "Phạm Thị D");
        order4.addItem(new Order.OrderItem("SP001", "Áo thun nam", 3, 150000));
        order4.addItem(new Order.OrderItem("SP003", "Váy dài", 2, 250000));
        order4.setStatus("Đã giao");
        orders.add(order4);
        
        Order order5 = new Order("DH005", "KH005", "Hoàng Văn E");
        order5.addItem(new Order.OrderItem("SP002", "Quần jean nữ", 2, 300000));
        order5.setStatus("Chờ xử lý");
        orders.add(order5);
    }
    
    private void updateStatistics() {
        totalProductsLabel.setText(String.valueOf(products.size()));
        totalCustomersLabel.setText(String.valueOf(customers.size()));
        totalOrdersLabel.setText(String.valueOf(orders.size()));
        
        double totalRevenue = 0;
        for (Order order : orders) {
            totalRevenue += order.getTotalAmount();
        }
        totalRevenueLabel.setText(String.format("%.0f VNĐ", totalRevenue));
    }
    
    private void generateReport() {
        String reportType = (String) reportTypeCombo.getSelectedItem();
        tableModel.setRowCount(0);
        
        switch (reportType) {
            case "Tất cả":
                generateAllReport();
                break;
            case "Sản phẩm bán chạy":
                generateBestSellingProductsReport();
                break;
            case "Khách hàng VIP":
                generateVIPCustomersReport();
                break;
            case "Doanh thu theo tháng":
                generateMonthlyRevenueReport();
                break;
            case "Tồn kho":
                generateInventoryReport();
                break;
        }
    }
    
    private void generateAllReport() {
        // Báo cáo tổng quan
        tableModel.addRow(new Object[]{"Tổng quan", "Tổng sản phẩm", products.size(), ""});
        tableModel.addRow(new Object[]{"Tổng quan", "Tổng khách hàng", customers.size(), ""});
        tableModel.addRow(new Object[]{"Tổng quan", "Tổng đơn hàng", orders.size(), ""});
        
        double totalRevenue = 0;
        for (Order order : orders) {
            totalRevenue += order.getTotalAmount();
        }
        tableModel.addRow(new Object[]{"Tổng quan", "Tổng doanh thu", "", String.format("%.0f VNĐ", totalRevenue)});
    }
    
    private void generateBestSellingProductsReport() {
        Map<String, Integer> productSales = new HashMap<>();
        Map<String, Double> productRevenue = new HashMap<>();
        
        for (Order order : orders) {
            for (Order.OrderItem item : order.getItems()) {
                String productName = item.getProductName();
                productSales.put(productName, productSales.getOrDefault(productName, 0) + item.getQuantity());
                productRevenue.put(productName, productRevenue.getOrDefault(productName, 0.0) + item.getSubtotal());
            }
        }
        
        // Sắp xếp theo số lượng bán
        productSales.entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            .forEach(entry -> {
                String productName = entry.getKey();
                int quantity = entry.getValue();
                double revenue = productRevenue.get(productName);
                tableModel.addRow(new Object[]{"Sản phẩm bán chạy", productName, quantity, String.format("%.0f VNĐ", revenue)});
            });
    }
    
    private void generateVIPCustomersReport() {
        Map<String, Double> customerSpending = new HashMap<>();
        Map<String, String> customerNames = new HashMap<>();
        
        for (Customer customer : customers) {
            customerSpending.put(customer.getId(), 0.0);
            customerNames.put(customer.getId(), customer.getName());
        }
        
        for (Order order : orders) {
            String customerId = order.getCustomerId();
            customerSpending.put(customerId, customerSpending.get(customerId) + order.getTotalAmount());
        }
        
        // Sắp xếp theo tổng chi tiêu
        customerSpending.entrySet().stream()
            .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
            .forEach(entry -> {
                String customerId = entry.getKey();
                String customerName = customerNames.get(customerId);
                double spending = entry.getValue();
                tableModel.addRow(new Object[]{"Khách hàng VIP", customerName, "", String.format("%.0f VNĐ", spending)});
            });
    }
    
    private void generateMonthlyRevenueReport() {
        Map<String, Double> monthlyRevenue = new HashMap<>();
        SimpleDateFormat monthFormat = new SimpleDateFormat("MM/yyyy");
        
        for (Order order : orders) {
            String month = monthFormat.format(order.getOrderDate());
            monthlyRevenue.put(month, monthlyRevenue.getOrDefault(month, 0.0) + order.getTotalAmount());
        }
        
        // Sắp xếp theo tháng
        monthlyRevenue.entrySet().stream()
            .sorted(Map.Entry.comparingByKey())
            .forEach(entry -> {
                String month = entry.getKey();
                double revenue = entry.getValue();
                tableModel.addRow(new Object[]{"Doanh thu tháng", month, "", String.format("%.0f VNĐ", revenue)});
            });
    }
    
    private void generateInventoryReport() {
        for (Product product : products) {
            String status = product.getQuantity() > 20 ? "Đủ hàng" : 
                           product.getQuantity() > 10 ? "Sắp hết" : "Hết hàng";
            tableModel.addRow(new Object[]{"Tồn kho", product.getName(), product.getQuantity(), status});
        }
    }
    
    private void refreshData() {
        updateStatistics();
        generateReport();
        JOptionPane.showMessageDialog(this, "Dữ liệu đã được làm mới!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void clearAllData() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc chắn muốn xóa TẤT CẢ dữ liệu?\nHành động này không thể hoàn tác!", 
            "Xác nhận xóa tất cả", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            products.clear();
            customers.clear();
            orders.clear();
            tableModel.setRowCount(0);
            updateStatistics();
            JOptionPane.showMessageDialog(this, "Đã xóa tất cả dữ liệu!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    public void setData(List<Product> products, List<Customer> customers, List<Order> orders) {
        this.products = products;
        this.customers = customers;
        this.orders = orders;
        updateStatistics();
    }
}
