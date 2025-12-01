import javax.swing.SwingUtilities;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("Đang kiểm tra dữ liệu...");
        //DataGenerator.generateData(); 
        // Bật giao diện lên
        SwingUtilities.invokeLater(() -> {
            new StudentManagementUI().setVisible(true);
        });
    }
}