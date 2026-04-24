rủi ro:
Đang thanh toán thì mất kết nối database =>>>>Có thể trừ tiền nhưng chưa tạo đơn hoặc ngược lại → dữ liệu không nhất quán
Hai người mua cùng lúc khi stock = 1 =>>>Nếu không lock → overselling (bán lố)
Sản phẩm bị xóa hoặc hết hàng ngay lúc người dùng bấm mua =>>>order tạo nhưng product không tồn tại hoặc stock sai



các Module (Entity + quan hệ):
Order: chứa thông tin đơn hàng (id, status, total, userId)
OrderDetail: chi tiết từng sản phẩm trong đơn (quantity, price) → quan hệ ManyToOne với Order, ManyToOne với Product
Product: thông tin sản phẩm (id, name, stock, price)
Wallet: ví người dùng (balance) → liên kết với user
Vendor: nhà cung cấp → OneToMany với Product

Quan hệ chính:

Order 1 - N OrderDetail
Product 1 - N OrderDetail
Vendor 1 - N Product

Luồng dữ liệu

Người dùng thao tác từ UI (menu) → gửi request lên Controller
Controller gọi Service xử lý logic
Service mở transaction (@Transactional)
Service gọi Repository (DAO) để truy cập database
Thực hiện các bước: kiểm tra tồn kho → trừ kho → tạo Order + OrderDetail → trừ tiền Wallet
Nếu tất cả thành công → commit
Nếu có lỗi → rollback
Trả kết quả về Controller → trả về UI