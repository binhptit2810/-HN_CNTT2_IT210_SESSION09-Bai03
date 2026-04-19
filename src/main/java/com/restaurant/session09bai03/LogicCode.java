package com.restaurant.session09bai03;

public class LogicCode {
}
/*
Phần 1 báo cáo phân tích (i/o) và thiết kế giải pháp
Chọn công cụ
Dùng Cookie
Lưu ở phía client
Có thể set thời gian sống (30 ngày)
Tắt trình duyệt mở lại vẫn giữ được


Không dùng Session
Lưu ở server
Mất khi tắt trình duyệt
Không đáp ứng yêu cầu ghi nhớ lâu

Cách chống XSS
HttpOnly
cookie.setHttpOnly(true)
JavaScript không thể đọc cookie
Validate dữ liệu đầu vào
Chỉ chấp nhận: light hoặc dark
Loại bỏ giá trị bất thường
Validate lại khi đọc cookie
Không tin dữ liệu từ client
Render an toàn
Dùng th:text
Không dùng th:utext


 */