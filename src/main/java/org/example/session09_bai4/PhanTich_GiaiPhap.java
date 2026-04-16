package org.example.session09_bai4;

import org.springframework.web.bind.annotation.SessionAttributes;

public class PhanTich_GiaiPhap {
}
//Giải pháp 1: Hidden input (Client)
//
//Lưu dữ liệu bước 1 vào <input type="hidden"> ở bước 2, rồi tiếp tục truyền sang bước 3.
//Dữ liệu “chạy” qua lại giữa client ↔ server qua form submit.
//Giải pháp 2: @SessionAttributes(Server)
//
//Dữ liệu form được giữ trên server trong session xuyên suốt 3 bước.
//Khi hoàn tất bước 3, gọi SessionStatus.setComplete() để xóa dữ liệu session.

// so sánh hidden input và @SessionAttributes:
// - Hidden input:
//   - Dữ liệu được lưu trên client, dễ bị sửa đổi (bảo mật
//     kém).
//   - Phù hợp với dữ liệu không nhạy cảm, nhỏ gọn.
// - @SessionAttributes:
//   - Dữ liệu được lưu trên server, an toàn hơn.
//   - Phù hợp với dữ liệu nhạy cảm, lớn hơn.

