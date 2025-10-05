package baitaplon_shopthoitrang;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ProductPanel extends JPanel {
    private JTable productTable;
    private DefaultTableModel tableModel;
    private List<Product> products;
    private JTextField idField, nameField, categoryField, priceField, quantityField, sizeField, colorField, descriptionField;
    
    public ProductPanel() {
        products = new ArrayList<>();
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadSampleData();
    }
    
    private void initializeComponents() {
        // Khởi tạo bảng sản phẩm
        String[] columns = {"ID", "Tên sản phẩm", "Danh mục", "Giá", "Số lượng", "Size", "Màu sắc", "Mô tả"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        productTable = new JTable(tableModel);
        productTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Khởi tạo các trường nhập liệu
        idField = new JTextField(15);
        nameField = new JTextField(15);
        categoryField = new JTextField(15);
        priceField = new JTextField(15);
        quantityField = new JTextField(15);
        sizeField = new JTextField(15);
        colorField = new JTextField(15);
        descriptionField = new JTextField(15);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Panel bảng (chiếm 60% không gian)
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Danh sách sản phẩm"));
        tablePanel.add(new JScrollPane(productTable), BorderLayout.CENTER);
        
        // Panel form nhập liệu (chiếm 40% không gian)
        JPanel formPanel = new JPanel(new BorderLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Thông tin sản phẩm"));
        
        // Panel các trường nhập liệu
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.add(new JLabel("ID sản phẩm:"));
        inputPanel.add(idField);
        inputPanel.add(new JLabel("Tên sản phẩm:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Danh mục:"));
        inputPanel.add(categoryField);
        inputPanel.add(new JLabel("Giá (VNĐ):"));
        inputPanel.add(priceField);
        inputPanel.add(new JLabel("Số lượng:"));
        inputPanel.add(quantityField);
        inputPanel.add(new JLabel("Size:"));
        inputPanel.add(sizeField);
        inputPanel.add(new JLabel("Màu sắc:"));
        inputPanel.add(colorField);
        inputPanel.add(new JLabel("Mô tả:"));
        inputPanel.add(descriptionField);
        
        // Panel nút bấm - làm nổi bật hơn
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBorder(BorderFactory.createTitledBorder("Thao tác"));
        
        JButton addButton = new JButton("➕ Thêm");
        JButton updateButton = new JButton("✏️ Sửa");
        JButton deleteButton = new JButton("🗑️ Xóa");
        JButton deleteAllButton = new JButton("💥 Xóa tất cả");
        JButton clearButton = new JButton("🔄 Làm mới");
        
        // Làm nút bấm nổi bật hơn
        addButton.setBackground(Color.GREEN);
        updateButton.setBackground(Color.BLUE);
        updateButton.setForeground(Color.WHITE);
        deleteButton.setBackground(Color.RED);
        deleteButton.setForeground(Color.WHITE);
        deleteAllButton.setBackground(Color.ORANGE);
        deleteAllButton.setForeground(Color.WHITE);
        clearButton.setBackground(Color.GRAY);
        clearButton.setForeground(Color.WHITE);
        
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(deleteAllButton);
        buttonPanel.add(clearButton);
        
        // Thêm event listeners
        addButton.addActionListener(e -> addProduct());
        updateButton.addActionListener(e -> updateProduct());
        deleteButton.addActionListener(e -> deleteProduct());
        deleteAllButton.addActionListener(e -> deleteAllProducts());
        clearButton.addActionListener(e -> clearForm());
        
        formPanel.add(inputPanel, BorderLayout.CENTER);
        formPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Layout chính
        add(tablePanel, BorderLayout.CENTER);
        add(formPanel, BorderLayout.SOUTH);
    }
    
    
    private void setupEventHandlers() {
        productTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedProduct();
            }
        });
    }
    
    private void loadSampleData() {
        // Thêm dữ liệu mẫu
        addProductToList(new Product("SP001", "Áo thun nam", "Áo", 150000, 50, "M", "Trắng", "Áo thun cotton 100%"));
        addProductToList(new Product("SP002", "Quần jean nữ", "Quần", 300000, 30, "L", "Xanh", "Quần jean slim fit"));
        addProductToList(new Product("SP003", "Váy dài", "Váy", 250000, 25, "M", "Đen", "Váy dài công sở"));
        addProductToList(new Product("SP004", "Áo khoác", "Áo", 500000, 20, "XL", "Xám", "Áo khoác dạ"));
    }
    
    private void addProductToList(Product product) {
        products.add(product);
        Object[] row = {
            product.getId(),
            product.getName(),
            product.getCategory(),
            product.getPrice(),
            product.getQuantity(),
            product.getSize(),
            product.getColor(),
            product.getDescription()
        };
        tableModel.addRow(row);
    }
    
    private void addProduct() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String category = categoryField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            int quantity = Integer.parseInt(quantityField.getText().trim());
            String size = sizeField.getText().trim();
            String color = colorField.getText().trim();
            String description = descriptionField.getText().trim();
            
            if (id.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập ID và tên sản phẩm!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Kiểm tra ID trùng lặp
            for (Product p : products) {
                if (p.getId().equals(id)) {
                    JOptionPane.showMessageDialog(this, "ID sản phẩm đã tồn tại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            Product product = new Product(id, name, category, price, quantity, size, color, description);
            addProductToList(product);
            clearForm();
            JOptionPane.showMessageDialog(this, "Thêm sản phẩm thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng số cho giá và số lượng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateProduct() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm cần cập nhật!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String category = categoryField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            int quantity = Integer.parseInt(quantityField.getText().trim());
            String size = sizeField.getText().trim();
            String color = colorField.getText().trim();
            String description = descriptionField.getText().trim();
            
            if (id.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập ID và tên sản phẩm!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Product product = products.get(selectedRow);
            product.setId(id);
            product.setName(name);
            product.setCategory(category);
            product.setPrice(price);
            product.setQuantity(quantity);
            product.setSize(size);
            product.setColor(color);
            product.setDescription(description);
            
            // Cập nhật bảng
            tableModel.setValueAt(id, selectedRow, 0);
            tableModel.setValueAt(name, selectedRow, 1);
            tableModel.setValueAt(category, selectedRow, 2);
            tableModel.setValueAt(price, selectedRow, 3);
            tableModel.setValueAt(quantity, selectedRow, 4);
            tableModel.setValueAt(size, selectedRow, 5);
            tableModel.setValueAt(color, selectedRow, 6);
            tableModel.setValueAt(description, selectedRow, 7);
            
            JOptionPane.showMessageDialog(this, "Cập nhật sản phẩm thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng số cho giá và số lượng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteProduct() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm cần xóa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa sản phẩm này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            products.remove(selectedRow);
            tableModel.removeRow(selectedRow);
            clearForm();
            JOptionPane.showMessageDialog(this, "Xóa sản phẩm thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void deleteAllProducts() {
        if (products.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không có sản phẩm nào để xóa!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc chắn muốn xóa TẤT CẢ sản phẩm?\nHành động này không thể hoàn tác!", 
            "Xác nhận xóa tất cả", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            products.clear();
            tableModel.setRowCount(0);
            clearForm();
            JOptionPane.showMessageDialog(this, "Đã xóa tất cả sản phẩm!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        categoryField.setText("");
        priceField.setText("");
        quantityField.setText("");
        sizeField.setText("");
        colorField.setText("");
        descriptionField.setText("");
        productTable.clearSelection();
    }
    
    private void loadSelectedProduct() {
        int selectedRow = productTable.getSelectedRow();
        if (selectedRow != -1) {
            Product product = products.get(selectedRow);
            idField.setText(product.getId());
            nameField.setText(product.getName());
            categoryField.setText(product.getCategory());
            priceField.setText(String.valueOf(product.getPrice()));
            quantityField.setText(String.valueOf(product.getQuantity()));
            sizeField.setText(product.getSize());
            colorField.setText(product.getColor());
            descriptionField.setText(product.getDescription());
        }
    }
    
    public List<Product> getProducts() {
        return products;
    }
}
