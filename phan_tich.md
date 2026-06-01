| Tiêu chí | @RestControllerAdvice | @AfterThrowing |
| --- | --- | --- |
| **Phạm vi hoạt động** | Áp dụng cho toàn bộ tầng Web (Controller), chuyên xử lý Exception khi trả về HTTP Response. | Áp dụng cho tầng Service/DAO, bắt Exception khi phương thức ném ra. |
| **Khả năng can thiệp đổi cấu trúc JSON trả về** | ✅ Rất mạnh: Có thể tùy chỉnh ResponseEntity, định nghĩa JSON chuẩn cho client. | ❌ Không phù hợp: Chỉ bắt lỗi, không can thiệp vào HTTP Response. |
| **Khả năng ghi Log ngầm (Audit, Debug)** | ⚠️ Có thể log, nhưng không tối ưu vì mục tiêu chính là trả về Response. | ✅ Tối ưu: Dùng để log chi tiết nội bộ (stacktrace, dữ liệu) mà không ảnh hưởng đến client. |
| **Nguy cơ lộ stacktrace ra ngoài** | Nếu không cẩn thận, có thể lộ. Nhưng dễ kiểm soát bằng cách chỉ trả JSON chuẩn. | Không liên quan đến client, nên an toàn. |