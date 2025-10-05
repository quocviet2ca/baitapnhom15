# Ứng Dụng Quản Lý Cửa Hàng Thời Trang

## Mô tả
Ứng dụng quản lý cửa hàng thời trang đơn giản được viết bằng Java Swing với giao diện panel.

## Tính năng chính

### 1. Quản lý sản phẩm
- Thêm, sửa, xóa sản phẩm
- Quản lý thông tin: ID, tên, danh mục, giá, số lượng, size, màu sắc, mô tả
- Hiển thị danh sách sản phẩm trong bảng

### 2. Quản lý khách hàng
- Thêm, sửa, xóa thông tin khách hàng
- Quản lý thông tin: ID, tên, số điện thoại, email, địa chỉ, giới tính, tuổi
- Hiển thị danh sách khách hàng trong bảng

### 3. Quản lý đơn hàng
- Tạo đơn hàng mới
- Thêm sản phẩm vào đơn hàng
- Quản lý trạng thái đơn hàng
- Tính toán tổng tiền tự động
- Hiển thị chi tiết đơn hàng

### 4. Báo cáo thống kê
- Thống kê tổng quan: số sản phẩm, khách hàng, đơn hàng, doanh thu
- Báo cáo sản phẩm bán chạy
- Báo cáo khách hàng VIP
- Báo cáo doanh thu theo tháng
- Báo cáo tồn kho

## Cách sử dụng

1. Chạy file `Baitaplon_shopthoitrang.java`
2. Sử dụng menu để chuyển đổi giữa các chức năng:
   - **Sản phẩm** → Quản lý sản phẩm
   - **Khách hàng** → Quản lý khách hàng  
   - **Đơn hàng** → Quản lý đơn hàng
   - **Báo cáo** → Xem thống kê báo cáo

## Cấu trúc dự án

```
src/baitaplon_shopthoitrang/
├── Baitaplon_shopthoitrang.java    # Class chính
├── Product.java                    # Class sản phẩm
├── Customer.java                   # Class khách hàng
├── Order.java                      # Class đơn hàng
├── ProductPanel.java               # Panel quản lý sản phẩm
├── CustomerPanel.java              # Panel quản lý khách hàng
├── OrderPanel.java                 # Panel quản lý đơn hàng
└── ReportPanel.java                # Panel báo cáo thống kê
```

## Yêu cầu hệ thống
- Java 8 trở lên
- IDE hỗ trợ Java (NetBeans, Eclipse, IntelliJ IDEA)

## Hướng dẫn chạy
1. Mở project trong IDE
2. Chạy file `Baitaplon_shopthoitrang.java`
3. Ứng dụng sẽ mở với giao diện chính

## Lưu ý
- Ứng dụng sử dụng dữ liệu mẫu để demo
- Dữ liệu sẽ mất khi đóng ứng dụng (chưa có lưu trữ database)
- Giao diện đơn giản, dễ sử dụng
