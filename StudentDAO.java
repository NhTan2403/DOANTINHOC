// File: StudentDAO.java
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private static final String FILE_NAME = "students.csv";

    public static List<Student> load() {
        List<Student> list = new ArrayList<>();
        File f = new File(FILE_NAME);
        if (!f.exists()) return list; 

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            br.readLine(); // Bỏ qua tiêu đề
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                // Chỉ cần 9 cột dữ liệu thô
                if (d.length >= 9) { 
                    Student s = new Student(
                        d[0], d[1], d[2], d[3], 
                        Integer.parseInt(d[4]), 
                        Float.parseFloat(d[5]), 
                        Integer.parseInt(d[6]), 
                        d[7], 
                        Integer.parseInt(d[8])
                    );
                    // Không setKetQuaTN/XepLoaiTN ở đây, để GraduationChecker lo
                    list.add(s);
                }
            }
        } catch (Exception e) {
            System.err.println("Lỗi đọc file: " + e.getMessage());
        }
        return list;
    }

    public static void save(List<Student> list) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            // Header chỉ 9 cột
            pw.println("MaSV,TenSV,Khoa,GioiTinh,TinChi,DiemTL,CTXH,TiengAnh,RenLuyen");
            for (Student s : list) {
                pw.println(s.toCSV()); // Hàm này đã sửa chỉ trả về 9 cột
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}