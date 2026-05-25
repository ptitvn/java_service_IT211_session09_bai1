# Vì sao không dùng System.out.println() trên Production

- Không phân loại mức độ log: chỉ in ra console, không có INFO/ERROR/WARN → khó lọc khi phân tích.
- Không lưu trữ tập trung: server restart là mất hết, không thể truy vết nguyên nhân.
- Không tích hợp giám sát: các hệ thống như ELK, Splunk, Grafana cần log chuẩn từ Logger framework.
