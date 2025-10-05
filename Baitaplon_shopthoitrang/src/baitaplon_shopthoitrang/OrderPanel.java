package baitaplon_shopthoitrang;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class OrderPanel extends JPanel {
    private JTable orderTable;
    private DefaultTableModel orderTableModel;
    private JTable itemTable;
    private DefaultTableModel itemTableModel;
    private List<Order> orders;
    private List<Product> products;
    private List<Customer> customers;
    
    private JTextField orderIdField, customerIdField, customerNameField, statusField;
    private JComboBox<String> productCombo;
    private JTextField quantityField, priceField;
    private JButton addItemButton, removeItemButton, createOrderButton, updateOrderButton, deleteOrderButton, deleteAllOrdersButton, clearButton;
    
    public OrderPanel() {
        orders = new ArrayList<>();
        products = new ArrayList<>();
        customers = new ArrayList<>();
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadSampleData();
    }
    
    private void initializeComponents() {
        // Khởi tạo bảng đơn hàng
        String[] orderColumns = {"Mã đơn hàng", "Tên khách hàng", "Ngày đặt", "Tổng tiền", "Trạng thái"};
        orderTableModel = new DefaultTableModel(orderColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        orderTable = new JTable(orderTableModel);
        orderTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Khởi tạo bảng chi tiết đơn hàng
        String[] itemColumns = {"Sản phẩm", "Số lượng", "Đơn giá", "Thành tiền"};
        itemTableModel = new DefaultTableModel(itemColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        itemTable = new JTable(itemTableModel);
        itemTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Khởi tạo các trường nhập liệu
        orderIdField = new JTextField(15);
        customerIdField = new JTextField(15);
        customerNameField = new JTextField(15);
        statusField = new JTextField(15);
        productCombo = new JComboBox<>();
        quantityField = new JTextField(10);
        priceField = new JTextField(10);
        
        // Khởi tạo các nút bấm
        addItemButton = new JButton("Thêm sản phẩm");
        removeItemButton = new JButton("Xóa sản phẩm");
        createOrderButton = new JButton("Tạo đơn hàng");
        updateOrderButton = new JButton("Cập nhật");
        deleteOrderButton = new JButton("Xóa đơn hàng");
        deleteAllOrdersButton = new JButton("Xóa tất cả");
        clearButton = new JButton("Làm mới");
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Panel chính
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Panel bảng đơn hàng
        JPanel orderTablePanel = new JPanel(new BorderLayout());
        orderTablePanel.setBorder(BorderFactory.createTitledBorder("Danh sách đơn hàng"));
        orderTablePanel.add(new JScrollPane(orderTable), BorderLayout.CENTER);
        
        // Panel bảng chi tiết đơn hàng
        JPanel itemTablePanel = new JPanel(new BorderLayout());
        itemTablePanel.setBorder(BorderFactory.createTitledBorder("Chi tiết đơn hàng"));
        itemTablePanel.add(new JScrollPane(itemTable), BorderLayout.CENTER);
        
        // Panel form nhập liệu
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Thông tin đơn hàng"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Thông tin đơn hàng
        addFormField(formPanel, gbc, "Mã đơn hàng:", orderIdField, 0);
        addFormField(formPanel, gbc, "ID khách hàng:", customerIdField, 1);
        addFormField(formPanel, gbc, "Tên khách hàng:", customerNameField, 2);
        addFormField(formPanel, gbc, "Trạng thái:", statusField, 3);
        
        // Thông tin sản phẩm
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Sản phẩm:"), gbc);
        
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(productCombo, gbc);
        
        addFormField(formPanel, gbc, "Số lượng:", quantityField, 5);
        addFormField(formPanel, gbc, "Đơn giá:", priceField, 6);
        
        // Panel nút bấm - làm nổi bật hơn
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Thao tác"));
        
        // Làm nút bấm nổi bật hơn
        addItemButton.setText("➕ Thêm SP");
        removeItemButton.setText("🗑️ Xóa SP");
        createOrderButton.setText("✅ Tạo đơn");
        updateOrderButton.setText("✏️ Sửa");
        deleteOrderButton.setText("🗑️ Xóa đơn");
        deleteAllOrdersButton.setText("💥 Xóa tất cả");
        clearButton.setText("🔄 Làm mới");
        
        addItemButton.setBackground(Color.GREEN);
        removeItemButton.setBackground(Color.RED);
        removeItemButton.setForeground(Color.WHITE);
        createOrderButton.setBackground(Color.BLUE);
        createOrderButton.setForeground(Color.WHITE);
        updateOrderButton.setBackground(Color.CYAN);
        deleteOrderButton.setBackground(Color.RED);
        deleteOrderButton.setForeground(Color.WHITE);
        deleteAllOrdersButton.setBackground(Color.ORANGE);
        deleteAllOrdersButton.setForeground(Color.WHITE);
        clearButton.setBackground(Color.GRAY);
        clearButton.setForeground(Color.WHITE);
        
        buttonPanel.add(addItemButton);
        buttonPanel.add(removeItemButton);
        buttonPanel.add(createOrderButton);
        buttonPanel.add(updateOrderButton);
        buttonPanel.add(deleteOrderButton);
        buttonPanel.add(deleteAllOrdersButton);
        buttonPanel.add(clearButton);
        
        formPanel.add(buttonPanel, gbc);
        
        // Layout chính
        JPanel topPanel = new JPanel(new GridLayout(1, 2));
        topPanel.add(orderTablePanel);
        topPanel.add(itemTablePanel);
        
        mainPanel.add(topPanel, BorderLayout.CENTER);
        mainPanel.add(formPanel, BorderLayout.SOUTH);
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private void addFormField(JPanel panel, GridBagConstraints gbc, String label, JTextField field, int row) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(new JLabel(label), gbc);
        
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(field, gbc);
    }
    
    private void setupEventHandlers() {
        orderTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedOrder();
            }
        });
        
        itemTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedItem();
            }
        });
        
        productCombo.addActionListener(e -> updatePriceField());
        
        addItemButton.addActionListener(e -> addItem());
        removeItemButton.addActionListener(e -> removeItem());
        createOrderButton.addActionListener(e -> createOrder());
        updateOrderButton.addActionListener(e -> updateOrder());
        deleteOrderButton.addActionListener(e -> deleteOrder());
        deleteAllOrdersButton.addActionListener(e -> deleteAllOrders());
        clearButton.addActionListener(e -> clearForm());
    }
    
    private void loadSampleData() {
        // Thêm dữ liệu mẫu sản phẩm
        products.add(new Product("SP001", "Áo thun nam", "Áo", 150000, 50, "M", "Trắng", "Áo thun cotton 100%"));
        products.add(new Product("SP002", "Quần jean nữ", "Quần", 300000, 30, "L", "Xanh", "Quần jean slim fit"));
        products.add(new Product("SP003", "Váy dài", "Váy", 250000, 25, "M", "Đen", "Váy dài công sở"));
        products.add(new Product("SP004", "Áo khoác", "Áo", 500000, 20, "XL", "Xám", "Áo khoác dạ"));
        
        // Thêm dữ liệu mẫu khách hàng
        customers.add(new Customer("KH001", "Nguyễn Văn A", "0123456789", "nguyenvana@email.com", "Hà Nội", "Nam", 25));
        customers.add(new Customer("KH002", "Trần Thị B", "0987654321", "tranthib@email.com", "TP.HCM", "Nữ", 30));
        customers.add(new Customer("KH003", "Lê Văn C", "0369258147", "levanc@email.com", "Đà Nẵng", "Nam", 28));
        
        // Cập nhật combo box sản phẩm
        updateProductCombo();
        
        // Thêm dữ liệu mẫu đơn hàng
        Order order1 = new Order("DH001", "KH001", "Nguyễn Văn A");
        order1.addItem(new Order.OrderItem("SP001", "Áo thun nam", 2, 150000));
        order1.addItem(new Order.OrderItem("SP002", "Quần jean nữ", 1, 300000));
        addOrderToList(order1);
        
        Order order2 = new Order("DH002", "KH002", "Trần Thị B");
        order2.addItem(new Order.OrderItem("SP003", "Váy dài", 1, 250000));
        addOrderToList(order2);
    }
    
    private void updateProductCombo() {
        productCombo.removeAllItems();
        for (Product product : products) {
            productCombo.addItem(product.getId() + " - " + product.getName());
        }
    }
    
    private void updatePriceField() {
        String selected = (String) productCombo.getSelectedItem();
        if (selected != null) {
            String productId = selected.split(" - ")[0];
            for (Product product : products) {
                if (product.getId().equals(productId)) {
                    priceField.setText(String.valueOf(product.getPrice()));
                    break;
                }
            }
        }
    }
    
    private void addOrderToList(Order order) {
        orders.add(order);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Object[] row = {
            order.getOrderId(),
            order.getCustomerName(),
            sdf.format(order.getOrderDate()),
            order.getTotalAmount(),
            order.getStatus()
        };
        orderTableModel.addRow(row);
    }
    
    private void addItem() {
        try {
            String selected = (String) productCombo.getSelectedItem();
            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String productId = selected.split(" - ")[0];
            String productName = selected.split(" - ")[1];
            int quantity = Integer.parseInt(quantityField.getText().trim());
            double price = Double.parseDouble(priceField.getText().trim());
            
            if (quantity <= 0) {
                JOptionPane.showMessageDialog(this, "Số lượng phải lớn hơn 0!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Order.OrderItem item = new Order.OrderItem(productId, productName, quantity, price);
            Object[] row = {
                productName,
                quantity,
                price,
                item.getSubtotal()
            };
            itemTableModel.addRow(row);
            
            // Xóa trường nhập liệu
            quantityField.setText("");
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng số!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void removeItem() {
        int selectedRow = itemTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm cần xóa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        itemTableModel.removeRow(selectedRow);
    }
    
    private void createOrder() {
        try {
            String orderId = orderIdField.getText().trim();
            String customerId = customerIdField.getText().trim();
            String customerName = customerNameField.getText().trim();
            String status = statusField.getText().trim();
            
            if (orderId.isEmpty() || customerId.isEmpty() || customerName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin đơn hàng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (itemTableModel.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "Vui lòng thêm ít nhất một sản phẩm!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Kiểm tra ID đơn hàng trùng lặp
            for (Order o : orders) {
                if (o.getOrderId().equals(orderId)) {
                    JOptionPane.showMessageDialog(this, "Mã đơn hàng đã tồn tại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            Order order = new Order(orderId, customerId, customerName);
            if (!status.isEmpty()) {
                order.setStatus(status);
            }
            
            // Thêm các sản phẩm vào đơn hàng
            for (int i = 0; i < itemTableModel.getRowCount(); i++) {
                String productName = (String) itemTableModel.getValueAt(i, 0);
                int quantity = (Integer) itemTableModel.getValueAt(i, 1);
                double price = (Double) itemTableModel.getValueAt(i, 2);
                
                // Tìm productId từ tên sản phẩm
                String productId = "";
                for (Product product : products) {
                    if (product.getName().equals(productName)) {
                        productId = product.getId();
                        break;
                    }
                }
                
                order.addItem(new Order.OrderItem(productId, productName, quantity, price));
            }
            
            addOrderToList(order);
            clearForm();
            JOptionPane.showMessageDialog(this, "Tạo đơn hàng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi khi tạo đơn hàng: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateOrder() {
        int selectedRow = orderTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn đơn hàng cần cập nhật!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Cập nhật trạng thái đơn hàng
        String status = statusField.getText().trim();
        if (!status.isEmpty()) {
            Order order = orders.get(selectedRow);
            order.setStatus(status);
            
            // Cập nhật bảng
            orderTableModel.setValueAt(status, selectedRow, 4);
            JOptionPane.showMessageDialog(this, "Cập nhật đơn hàng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void deleteOrder() {
        int selectedRow = orderTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn đơn hàng cần xóa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa đơn hàng này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            orders.remove(selectedRow);
            orderTableModel.removeRow(selectedRow);
            clearForm();
            JOptionPane.showMessageDialog(this, "Xóa đơn hàng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void deleteAllOrders() {
        if (orders.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không có đơn hàng nào để xóa!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc chắn muốn xóa TẤT CẢ đơn hàng?\nHành động này không thể hoàn tác!", 
            "Xác nhận xóa tất cả", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            orders.clear();
            orderTableModel.setRowCount(0);
            clearForm();
            JOptionPane.showMessageDialog(this, "Đã xóa tất cả đơn hàng!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void clearForm() {
        orderIdField.setText("");
        customerIdField.setText("");
        customerNameField.setText("");
        statusField.setText("");
        quantityField.setText("");
        priceField.setText("");
        itemTableModel.setRowCount(0);
        orderTable.clearSelection();
        itemTable.clearSelection();
    }
    
    private void loadSelectedOrder() {
        int selectedRow = orderTable.getSelectedRow();
        if (selectedRow != -1) {
            Order order = orders.get(selectedRow);
            orderIdField.setText(order.getOrderId());
            customerIdField.setText(order.getCustomerId());
            customerNameField.setText(order.getCustomerName());
            statusField.setText(order.getStatus());
            
            // Load chi tiết đơn hàng
            itemTableModel.setRowCount(0);
            for (Order.OrderItem item : order.getItems()) {
                Object[] row = {
                    item.getProductName(),
                    item.getQuantity(),
                    item.getPrice(),
                    item.getSubtotal()
                };
                itemTableModel.addRow(row);
            }
        }
    }
    
    private void loadSelectedItem() {
        // Có thể thêm logic xử lý khi chọn item
    }
    
    public List<Order> getOrders() {
        return orders;
    }
}
