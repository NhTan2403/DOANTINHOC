// File: Student.java
public class Student {
    // 9 Thuộc tính thô (Dữ liệu nhập/lưu file)
    private String maSV;
    private String tenSV;
    private String khoa;
    private String gioiTinh;
    private int tinChi;
    private float diemTL; // GPA (Thang 4)
    private int ctxh;     // Số ngày công tác xã hội
    private String tiengAnh; // "Đạt" hoặc "Chưa Đạt"
    private int renLuyen; // Điểm rèn luyện (Thang 100)

    // --- CONSTRUCTOR 9 THAM SỐ (Dùng cho DataGenerator & DAO) ---
    public Student(String maSV, String tenSV, String khoa, String gioiTinh, 
                   int tinChi, float diemTL, int ctxh, String tiengAnh, int renLuyen) {
        this.maSV = maSV;
        this.tenSV = tenSV;
        this.khoa = khoa;
        this.gioiTinh = gioiTinh;
        this.tinChi = tinChi;
        this.diemTL = diemTL;
        this.ctxh = ctxh;
        this.tiengAnh = tiengAnh;
        this.renLuyen = renLuyen;
    }

    // Constructor mặc định
    public Student() {}

    // --- GETTER / SETTER CHO 9 THUỘC TÍNH GỐC ---
    public String getMaSV() { return maSV; }
    public void setMaSV(String maSV) { this.maSV = maSV; }
    
    public String getTenSV() { return tenSV; }
    public void setTenSV(String tenSV) { this.tenSV = tenSV; }
    
    public String getKhoa() { return khoa; }
    public void setKhoa(String khoa) { this.khoa = khoa; }
    
    public String getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }
    
    public int getTinChi() { return tinChi; }
    public void setTinChi(int tinChi) { this.tinChi = tinChi; }
    
    public float getDiemTL() { return diemTL; }
    public void setDiemTL(float diemTL) { this.diemTL = diemTL; }
    
    public int getCtxh() { return ctxh; }
    public void setCtxh(int ctxh) { this.ctxh = ctxh; }
    
    public String getTiengAnh() { return tiengAnh; }
    public void setTiengAnh(String tiengAnh) { this.tiengAnh = tiengAnh; }
    
    public int getRenLuyen() { return renLuyen; }
    public void setRenLuyen(int renLuyen) { this.renLuyen = renLuyen; }

    // --- LOGIC TÍNH TOÁN KẾT QUẢ (STU - ĐH Công Nghệ Sài Gòn) ---
    // Không cần biến lưu trữ, tính trực tiếp khi gọi hàm

    /**
     * Kiểm tra điều kiện tốt nghiệp
     * Quy chế tham khảo: 
     * 1. Tín chỉ >= 130 (Khối kỹ thuật/công nghệ)
     * 2. GPA >= 2.0 (Thang 4)
     * 3. Tiếng Anh: Phải "Đạt" (Chuẩn đầu ra TOEIC)
     * 4. CTXH: >= 5 ngày (Quy định phong trào)
     * 5. ĐRL: >= 50 (Không bị cảnh cáo mức buộc thôi học)
     */
    public boolean isDuDieuKienTotNghiep() {
        return this.tinChi >= 130 
            && this.diemTL >= 2.0f 
            && "Đạt".equalsIgnoreCase(this.tiengAnh) 
            && this.ctxh >= 5
            && this.renLuyen >= 50;
    }

    // Hàm Getter thông minh cho Kết Quả TN
    public String getKetQuaTN() {
        if (isDuDieuKienTotNghiep()) {
            return "ĐỦ ĐIỀU KIỆN";
        } else {
            return "CHƯA ĐỦ ĐK";
        }
    }

    // Hàm Getter thông minh cho Xếp Loại TN
    public String getXepLoaiTN() {
        // Nếu chưa đủ điều kiện tốt nghiệp thì không xếp loại
        if (!isDuDieuKienTotNghiep()) {
            return "N/A"; 
        }

        // Quy chế xếp loại theo GPA (Thang 4)
        // 3.60 - 4.00: Xuất Sắc
        // 3.20 - 3.59: Giỏi
        // 2.50 - 3.19: Khá
        // 2.00 - 2.49: Trung Bình
        
        if (this.diemTL >= 3.6f) return "Xuất Sắc";
        if (this.diemTL >= 3.2f) return "Giỏi";
        if (this.diemTL >= 2.5f) return "Khá";
        return "Trung Bình";
    }
    
    // --- HELPER METHODS ---

    // Lấy năm nhập học từ Mã SV (VD: DH519... -> 2019)
    public String getNamNhapHoc() {
        if (maSV == null || maSV.length() < 5) return "N/A";
        try {
            // Giả sử format STU: DH5 + 2 số năm + ... (VD: DH519001 -> K19 -> Năm 2019)
            // Cắt chuỗi vị trí 3 lấy 2 ký tự
            int y = Integer.parseInt(maSV.substring(3, 5));
            return "20" + y;
        } catch (NumberFormatException e) {
            return "N/A";
        }
    }

    // --- XUẤT CSV (Chỉ xuất 9 cột thô, không xuất cột tính toán) ---
    public String toCSV() {
        return maSV + "," + tenSV + "," + khoa + "," + gioiTinh + "," +
               tinChi + "," + diemTL + "," + ctxh + "," + tiengAnh + "," + renLuyen;
    }
}