package baitaplon_shopthoitrang;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerPanel extends JPanel {
    private JTable customerTable;
    private DefaultTableModel tableModel;
    private List<Customer> customers;
    private JTextField idField, nameField, phoneField, emailField, addressField, genderField, ageField;
    
    public CustomerPanel() {
        customers = new ArrayList<>();
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        loadSampleData();
    }
    
    private void initializeComponents() {
        // Khởi tạo bảng khách hàng
        String[] columns = {"ID", "Tên", "Số điện thoại", "Email", "Địa chỉ", "Giới tính", "Tuổi"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        customerTable = new JTable(tableModel);
        customerTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Khởi tạo các trường nhập liệu
        idField = new JTextField(15);
        nameField = new JTextField(15);
        phoneField = new JTextField(15);
        emailField = new JTextField(15);
        addressField = new JTextField(15);
        genderField = new JTextField(15);
        ageField = new JTextField(15);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Panel bảng
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Danh sách khách hàng"));
        tablePanel.add(new JScrollPane(customerTable), BorderLayout.CENTER);
        
        // Panel form nhập liệu
        JPanel formPanel = new JPanel(new BorderLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Thông tin khách hàng"));
        
        // Panel các trường nhập liệu
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.add(new JLabel("ID khách hàng:"));
        inputPanel.add(idField);
        inputPanel.add(new JLabel("Tên khách hàng:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Số điện thoại:"));
        inputPanel.add(phoneField);
        inputPanel.add(new JLabel("Email:"));
        inputPanel.add(emailField);
        inputPanel.add(new JLabel("Địa chỉ:"));
        inputPanel.add(addressField);
        inputPanel.add(new JLabel("Giới tính:"));
        inputPanel.add(genderField);
        inputPanel.add(new JLabel("Tuổi:"));
        inputPanel.add(ageField);
        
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
        addButton.addActionListener(e -> addCustomer());
        updateButton.addActionListener(e -> updateCustomer());
        deleteButton.addActionListener(e -> deleteCustomer());
        deleteAllButton.addActionListener(e -> deleteAllCustomers());
        clearButton.addActionListener(e -> clearForm());
        
        formPanel.add(inputPanel, BorderLayout.CENTER);
        formPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Layout chính
        add(tablePanel, BorderLayout.CENTER);
        add(formPanel, BorderLayout.SOUTH);
    }
    
    
    private void setupEventHandlers() {
        customerTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedCustomer();
            }
        });
    }
    
    private void loadSampleData() {
        // Thêm dữ liệu mẫu
        addCustomerToList(new Customer("KH001", "Nguyễn Văn A", "0123456789", "nguyenvana@email.com", "Hà Nội", "Nam", 25));
        addCustomerToList(new Customer("KH002", "Trần Thị B", "0987654321", "tranthib@email.com", "TP.HCM", "Nữ", 30));
        addCustomerToList(new Customer("KH003", "Lê Văn C", "0369258147", "levanc@email.com", "Đà Nẵng", "Nam", 28));
        addCustomerToList(new Customer("KH004", "Phạm Thị D", "0741852963", "phamthid@email.com", "Cần Thơ", "Nữ", 35));
    }
    
    private void addCustomerToList(Customer customer) {
        customers.add(customer);
        Object[] row = {
            customer.getId(),
            customer.getName(),
            customer.getPhone(),
            customer.getEmail(),
            customer.getAddress(),
            customer.getGender(),
            customer.getAge()
        };
        tableModel.addRow(row);
    }
    
    private void addCustomer() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            String address = addressField.getText().trim();
            String gender = genderField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            
            if (id.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập ID và tên khách hàng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Kiểm tra ID trùng lặp
            for (Customer c : customers) {
                if (c.getId().equals(id)) {
                    JOptionPane.showMessageDialog(this, "ID khách hàng đã tồn tại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            Customer customer = new Customer(id, name, phone, email, address, gender, age);
            addCustomerToList(customer);
            clearForm();
            JOptionPane.showMessageDialog(this, "Thêm khách hàng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng số cho tuổi!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateCustomer() {
        int selectedRow = customerTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn khách hàng cần cập nhật!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            String address = addressField.getText().trim();
            String gender = genderField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            
            if (id.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập ID và tên khách hàng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Customer customer = customers.get(selectedRow);
            customer.setId(id);
            customer.setName(name);
            customer.setPhone(phone);
            customer.setEmail(email);
            customer.setAddress(address);
            customer.setGender(gender);
            customer.setAge(age);
            
            // Cập nhật bảng
            tableModel.setValueAt(id, selectedRow, 0);
            tableModel.setValueAt(name, selectedRow, 1);
            tableModel.setValueAt(phone, selectedRow, 2);
            tableModel.setValueAt(email, selectedRow, 3);
            tableModel.setValueAt(address, selectedRow, 4);
            tableModel.setValueAt(gender, selectedRow, 5);
            tableModel.setValueAt(age, selectedRow, 6);
            
            JOptionPane.showMessageDialog(this, "Cập nhật khách hàng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng số cho tuổi!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteCustomer() {
        int selectedRow = customerTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn khách hàng cần xóa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn có chắc chắn muốn xóa khách hàng này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            customers.remove(selectedRow);
            tableModel.removeRow(selectedRow);
            clearForm();
            JOptionPane.showMessageDialog(this, "Xóa khách hàng thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void deleteAllCustomers() {
        if (customers.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không có khách hàng nào để xóa!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc chắn muốn xóa TẤT CẢ khách hàng?\nHành động này không thể hoàn tác!", 
            "Xác nhận xóa tất cả", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            customers.clear();
            tableModel.setRowCount(0);
            clearForm();
            JOptionPane.showMessageDialog(this, "Đã xóa tất cả khách hàng!", "Thành công", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        addressField.setText("");
        genderField.setText("");
        ageField.setText("");
        customerTable.clearSelection();
    }
    
    private void loadSelectedCustomer() {
        int selectedRow = customerTable.getSelectedRow();
        if (selectedRow != -1) {
            Customer customer = customers.get(selectedRow);
            idField.setText(customer.getId());
            nameField.setText(customer.getName());
            phoneField.setText(customer.getPhone());
            emailField.setText(customer.getEmail());
            addressField.setText(customer.getAddress());
            genderField.setText(customer.getGender());
            ageField.setText(String.valueOf(customer.getAge()));
        }
    }
    
    public List<Customer> getCustomers() {
        return customers;
    }
}
