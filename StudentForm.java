// File: StudentForm.java
// Form nhập liệu (Thêm/Sửa)

import javax.swing.*;
import java.awt.*;

public class StudentForm extends JDialog {
    private Student student;
    private boolean isSaved = false;

    // Các ô nhập
    private JTextField txtMa, txtTen, txtTinChi, txtDiem, txtCtxh;
    private JComboBox<String> cbKhoa, cbGt, cbAv, cbDrl;

    // Các danh sách chọn sẵn
    private String[] KHOAS = {"CNTT", "Kinh Tế", "Ngôn Ngữ Anh", "Điện Tử", "Xây Dựng"};
    private String[] DRLS = {"Xuất Sắc", "Tốt", "Khá", "Trung bình", "Yếu"};

    public StudentForm(JFrame parent, Student s, String title) {
        super(parent, title, true); // true = khóa cửa sổ cha lại
        this.student = s;
        
        setLayout(new GridLayout(10, 2, 10, 10)); // Lưới 10 dòng, 2 cột
        setSize(400, 500);
        setLocationRelativeTo(parent);

        // --- Tạo các ô nhập ---
        add(new JLabel("  Mã Sinh Viên (DH5xx0...):"));
        txtMa = new JTextField(s.getMaSV());
        add(txtMa);

        add(new JLabel("  Họ Tên:"));
        txtTen = new JTextField(s.getTenSV());
        add(txtTen);

        add(new JLabel("  Khoa:"));
        cbKhoa = new JComboBox<>(KHOAS);
        cbKhoa.setSelectedItem(s.getKhoa());
        add(cbKhoa);

        add(new JLabel("  Giới Tính:"));
        cbGt = new JComboBox<>(new String[]{"Nam", "Nữ"});
        cbGt.setSelectedItem(s.getGioiTinh());
        add(cbGt);

        add(new JLabel("  Số Tín Chỉ:"));
        txtTinChi = new JTextField(String.valueOf(s.getTinChi()));
        add(txtTinChi);

        add(new JLabel("  Điểm Tích Lũy (GPA):"));
        txtDiem = new JTextField(String.valueOf(s.getDiemTL()));
        add(txtDiem);

        add(new JLabel("  Ngày CTXH:"));
        txtCtxh = new JTextField(String.valueOf(s.getCtxh()));
        add(txtCtxh);

        add(new JLabel("  Tiếng Anh:"));
        cbAv = new JComboBox<>(new String[]{"Đạt", "Chưa Đạt"});
        cbAv.setSelectedItem(s.getTiengAnh());
        add(cbAv);

        add(new JLabel("  Điểm Rèn Luyện:"));
        cbDrl = new JComboBox<>(DRLS);
        cbDrl.setSelectedItem(s.getRenLuyen());
        add(cbDrl);

        // --- Nút bấm ---
        JButton btnHuy = new JButton("Hủy");
        btnHuy.addActionListener(e -> dispose());
        add(btnHuy);

        JButton btnLuu = new JButton("Lưu Thông Tin");
        btnLuu.addActionListener(e -> save());
        add(btnLuu);
    }

    private void save() {
        try {
            // Lấy dữ liệu từ form gán vào đối tượng student
            student.setMaSV(txtMa.getText());
            student.setTenSV(txtTen.getText());
            student.setKhoa(cbKhoa.getSelectedItem().toString());
            student.setGioiTinh(cbGt.getSelectedItem().toString());
            student.setTinChi(Integer.parseInt(txtTinChi.getText()));
            student.setDiemTL(Float.parseFloat(txtDiem.getText()));
            student.setCtxh(Integer.parseInt(txtCtxh.getText()));
            student.setTiengAnh(cbAv.getSelectedItem().toString());
            student.setRenLuyen(Integer.parseInt(cbDrl.getSelectedItem().toString()));  //cbDrl.getSelectedItem().toString()
            
            isSaved = true; // Đánh dấu đã lưu
            dispose();      // Đóng form
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi nhập liệu! Hãy kiểm tra số.");
        }
    }

    public boolean isConfirmed() { return isSaved; }
    public Student getStudent() { return student; }
}