- Việc chỉ in log trong @Before Advice không thể ngăn chặn phương thức gốc thực thi.

- Lý do là @Before chỉ là một đoạn code được chạy trước method chính. Nếu trong @Before 
    chỉ dùng System.out.println thì chương trình chỉ in ra thông báo cảnh báo, 
        sau đó luồng xử lý vẫn tiếp tục chạy xuống method gốc.

- Nói cách khác, System.out.println không làm dừng chương trình, không hủy request và 
    cũng không chặn logic nghiệp vụ phía sau.

- Vì vậy, dù màn hình có in ra "TRUY CẬP BỊ TỪ CHỐI", phương thức addProduct() 
    vẫn tiếp tục được gọi và sản phẩm vẫn được thêm thành công.

- Cách xử lý đúng là khi user không có quyền ADMIN thì phải ném ra exception, 
    ví dụ RuntimeException hoặc AccessDeniedException.

- Khi exception được ném ra trong @Before Advice, luồng thực thi bị ngắt ngay lập tức. 
    Do đó phương thức gốc addProduct() sẽ không được chạy nữa.

- Điều này giúp đảm bảo quy tắc nghiệp vụ: chỉ ADMIN mới được phép gọi 
    các hàm thêm dữ liệu bắt đầu bằng add*.