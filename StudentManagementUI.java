import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class StudentManagementUI extends JFrame {

    private List<Student> fullList; // Danh sách gốc (500 người)
    private DefaultTableModel model;
    private JTable table;
    
    // --- Các thành phần Lọc ---
    private final JComboBox<String> filterKhoa;
    private JComboBox<String> filterNam;
    private JComboBox<String> filterKetQua;
    private JComboBox<String> filterXepLoai;
    private JLabel lblCount; // Hiển thị số lượng tìm thấy

    public StudentManagementUI() {
        setTitle("Hệ Thống Quản Lý Sinh Viên (Đồ Án Java)");
        setSize(1400, 750); 
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Load dữ liệu ban đầu
        fullList = StudentDAO.load();
        
        // Vòng lặp gọi GraduationChecker.check(s) đã BỊ LOẠI BỎ!
        /*
        for(Student s : fullList) {
            GraduationChecker.check(s); // DƯ THỪA - BỊ XÓA
        }
        */

        // --- GIAO DIỆN ---
        setLayout(new BorderLayout());

        // 1. Phần ĐẦU: Bộ Lọc (Filter)
        JPanel topPanel = new JPanel(new GridLayout(2, 1)); 
        
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filterPanel.setBorder(BorderFactory.createTitledBorder("Bộ Lọc Tìm Kiếm Nâng Cao"));

        // Lọc Khoa
        filterPanel.add(new JLabel("Khoa:"));
        filterKhoa = new JComboBox<>(new String[]{"Tất cả", "CNTT", "Kinh Tế", "Ngôn Ngữ Anh", "Điện Tử", "Xây Dựng", "Luật", "Du Lịch"});
        filterPanel.add(filterKhoa);

        // Lọc Năm Nhập Học (Lấy từ mã SV)
        filterPanel.add(new JLabel("  Năm Nhập Học:"));
        String[] years = {"Tất cả", "2015", "2016", "2017", "2018", "2019", "2020", "2021", "2022", "2023", "2024"};
        filterNam = new JComboBox<>(years);
        filterPanel.add(filterNam);

        // Lọc Kết Quả Tốt Nghiệp
        filterPanel.add(new JLabel("  Trạng Thái TN:"));
        filterKetQua = new JComboBox<>(new String[]{"Tất cả", "ĐỦ ĐIỀU KIỆN", "CHƯA ĐỦ ĐK", "Chưa xét"});
        filterPanel.add(filterKetQua);

        // Lọc Xếp Loại
        filterPanel.add(new JLabel("  Xếp Loại:"));
        filterXepLoai = new JComboBox<>(new String[]{"Tất cả", "Xuất Sắc", "Giỏi", "Khá", "Trung Bình", "Yếu", "N/A"});
        filterPanel.add(filterXepLoai);

        // Nút Lọc
        JButton btnLoc = new JButton("LỌC DỮ LIỆU");
        btnLoc.setBackground(Color.WHITE); 
        btnLoc.setForeground(Color.BLACK);        
        btnLoc.setOpaque(true);                  
        btnLoc.setBorderPainted(false);           
        btnLoc.addActionListener(e -> filterData());
        filterPanel.add(btnLoc);

        // Nút Reset
        JButton btnReset = new JButton("Hủy Lọc");
        btnReset.addActionListener(e -> resetFilter());
        filterPanel.add(btnReset);

        topPanel.add(filterPanel);
        
        // Dòng hiển thị số lượng
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        lblCount = new JLabel("Tổng số sinh viên: " + fullList.size());
        lblCount.setFont(new Font("Arial", Font.BOLD, 14));
        infoPanel.add(lblCount);
        topPanel.add(infoPanel);

        add(topPanel, BorderLayout.NORTH);

        // 2. Phần GIỮA: Bảng dữ liệu
        String[] columns = {"Mã SV", "Họ Tên", "Khoa", "Giới Tính", "Năm NH", "Tín Chỉ", "GPA", "CTXH", "T.Anh", "ĐRL", "KẾT QUẢ", "XẾP LOẠI"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        
        // Căn lề cột GPA và ĐRL (Tùy chọn)
        table.getColumnModel().getColumn(6).setPreferredWidth(50); // Cột GPA (index 6)
        table.getColumnModel().getColumn(9).setPreferredWidth(50); // Cột ĐRL (index 9)
        
        add(new JScrollPane(table), BorderLayout.CENTER);

        // 3. Phần CUỐI: Các nút chức năng (Thêm, Xóa, Sửa)
        JPanel botPanel = new JPanel();
        JButton btnAdd = new JButton("Thêm Mới");
        JButton btnEdit = new JButton("Sửa");
        JButton btnDel = new JButton("Xóa");
        JButton btnSave = new JButton("Lưu Dữ Liệu");

        btnAdd.addActionListener(e -> addStudent());
        btnEdit.addActionListener(e -> editStudent());
        btnDel.addActionListener(e -> deleteStudent());
        btnSave.addActionListener(e -> {
            StudentDAO.save(fullList);
            JOptionPane.showMessageDialog(this, "Đã lưu thành công!");
        });

        botPanel.add(btnAdd);
        botPanel.add(btnEdit);
        botPanel.add(btnDel);
        botPanel.add(new JSeparator(SwingConstants.VERTICAL)); 
        botPanel.add(btnSave);

        add(botPanel, BorderLayout.SOUTH);

        // Hiển thị dữ liệu ban đầu
        loadTable(fullList);
    }

    // --- CÁC HÀM XỬ LÝ LOGIC ---

    // Hàm load dữ liệu lên bảng (Không thay đổi)
    private void loadTable(List<Student> list) {
        model.setRowCount(0); // Xóa bảng cũ
        for (Student s : list) {
            // Các Getter s.getKetQuaTN() và s.getXepLoaiTN() TỰ ĐỘNG TÍNH TOÁN
            model.addRow(new Object[]{
                s.getMaSV(), s.getTenSV(), s.getKhoa(), s.getGioiTinh(), s.getNamNhapHoc(),
                s.getTinChi(), String.format("%.2f", s.getDiemTL()), s.getCtxh(),
                s.getTiengAnh(), s.getRenLuyen(), s.getKetQuaTN(), s.getXepLoaiTN()
            });
        }
        lblCount.setText("Hiển thị: " + list.size() + " sinh viên");
    }

    // Hàm Lọc (Không thay đổi)
    private void filterData() {
        String kKhoa = filterKhoa.getSelectedItem().toString();
        String kNam = filterNam.getSelectedItem().toString();
        // Các biến kKQ và kXL vẫn dùng được vì Getter tự tính
        String kKQ = filterKetQua.getSelectedItem().toString(); 
        String kXL = filterXepLoai.getSelectedItem().toString();

        List<Student> result = new ArrayList<>();

        for (Student s : fullList) {
            boolean matchKhoa = kKhoa.equals("Tất cả") || s.getKhoa().equals(kKhoa);
            boolean matchNam = kNam.equals("Tất cả") || s.getNamNhapHoc().equals(kNam);
            boolean matchKQ = kKQ.equals("Tất cả") || s.getKetQuaTN().equals(kKQ);
            boolean matchXL = kXL.equals("Tất cả") || s.getXepLoaiTN().equals(kXL);

            if (matchKhoa && matchNam && matchKQ && matchXL) {
                result.add(s);
            }
        }
        loadTable(result);
    }

    private void resetFilter() {
        filterKhoa.setSelectedIndex(0);
        filterNam.setSelectedIndex(0);
        filterKetQua.setSelectedIndex(0);
        filterXepLoai.setSelectedIndex(0);
        loadTable(fullList);
    }
    
    // Hàm Thêm
    private void addStudent() {
        Student s = new Student();
        s.setMaSV("DH5230..."); 
        StudentForm f = new StudentForm(this, s, "Thêm Sinh Viên");
        f.setVisible(true);
        if (f.isConfirmed()) {
            // GradChecker.check(s); -> BỊ LOẠI BỎ
            fullList.add(s);
            loadTable(fullList); 
        }
    }

    // Hàm Sửa
    private void editStudent() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Chọn sinh viên cần sửa!");
            return;
        }
        String ma = table.getValueAt(row, 0).toString(); 
        
        for (Student s : fullList) {
            if (s.getMaSV().equals(ma)) {
                StudentForm f = new StudentForm(this, s, "Sửa Sinh Viên");
                f.setVisible(true);
                if (f.isConfirmed()) {
                    // GradChecker.check(s); -> BỊ LOẠI BỎ
                    filterData(); 
                }
                break;
            }
        }
    }

    // Hàm Xóa (Không thay đổi)
    private void deleteStudent() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        String ma = table.getValueAt(row, 0).toString();
        
        int opt = JOptionPane.showConfirmDialog(this, "Xóa sinh viên " + ma + "?");
        if (opt == JOptionPane.YES_OPTION) {
            fullList.removeIf(s -> s.getMaSV().equals(ma));
            filterData();
        }
    }
}