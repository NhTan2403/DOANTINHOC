// File: DataGenerator.java
// Code tạo dữ liệu KHỚP CHÍNH XÁC với Student Constructor mới (9 tham số)

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DataGenerator {
    
    public static void generateData() {
        List<Student> list = new ArrayList<>();
        Random rand = new Random();
        
        // Dữ liệu mẫu để random
        String[] hos = {"Nguyễn", "Trần", "Lê", "Phạm", "Hoàng", "Huỳnh", "Phan", "Vũ", "Võ", "Đặng", "Bùi", "Đỗ", "Hồ", "Ngô", "Dương", "Lý"};
        String[] tens = {"An", "Bình", "Châu", "Dũng", "Em", "Giang", "Hùng", "Hương", "Khánh", "Lan", "Minh", "Nhi", "Phát", "Quân", "Tuấn", "Vy", "Yến", "Sơn", "Tùng"};
        String[] khoas = {"CNTT", "Kinh Tế", "Ngôn Ngữ Anh", "Điện Tử", "Xây Dựng", "Luật", "Du Lịch"};
        String[] avs = {"Đạt", "Chưa Đạt"};
        String[] gioiTinhs = {"Nam", "Nữ"};

        System.out.println("Đang khởi tạo dữ liệu cho 500 sinh viên từ 2015...");

        // Vòng lặp tạo 500 người
        for (int i = 1; i <= 500; i++) {
            
            // 1. maSV (String)
            int yearShort = 15 + rand.nextInt(10); 
            String maSV = String.format("DH5%d0%03d", yearShort, i);
            
            // 2. tenSV (String)
            String ho = hos[rand.nextInt(hos.length)];
            String ten = tens[rand.nextInt(tens.length)];
            String tenDem = (rand.nextBoolean()) ? "Văn" : "Thị";
            if (rand.nextInt(10) > 6) tenDem = ""; 
            String fullTen = (ho + " " + tenDem + " " + ten).replace("  ", " ");
            
            // 3. khoa (String)
            String khoa = khoas[rand.nextInt(khoas.length)];
            
            // 4. gioiTinh (String)
            String gt = gioiTinhs[rand.nextInt(gioiTinhs.length)];
            
            // 5. tinChi (int)
            int tinChi;
            if (yearShort <= 19) { 
                tinChi = 100 + rand.nextInt(51); 
            } else { 
                tinChi = 30 + rand.nextInt(100); 
            }

            // 6. diemTL (float)
            float gpa = 1.5f + rand.nextFloat() * 2.5f; // GPA (1.5 -> 4.0)
            
            // 7. ctxh (int 0-30)
            int ctxh = rand.nextInt(31); 
            
            // 8. tiengAnh (String)
            String av = avs[rand.nextInt(avs.length)]; 

            // 9. renLuyen (int 50-100)
            int drl = generateRenLuyenScore(rand, gpa); 
            
            // GỌI CONSTRUCTOR:
            // Student(String maSV, String tenSV, String khoa, String gioiTinh, 
            //         int tinChi, float diemTL, int ctxh, String tiengAnh, int renLuyen)
            list.add(new Student(maSV, fullTen, khoa, gt, tinChi, gpa, ctxh, av, drl));
        }
        
        // Lưu xuống file students.csv
        StudentDAO.save(list);
        System.out.println("--> Đã tạo xong file students.csv với 500 sinh viên!");
    }

    // Hàm tạo điểm ĐRL (50-100) dựa trên GPA
    private static int generateRenLuyenScore(Random rand, float diemGPA) {
        int score;
        if (diemGPA >= 3.2) {
            score = 85 + rand.nextInt(16); 
        } else if (diemGPA >= 2.5) {
            score = 70 + rand.nextInt(26); 
        } else {
            score = 50 + rand.nextInt(31); 
        }
        return score;
    }
}