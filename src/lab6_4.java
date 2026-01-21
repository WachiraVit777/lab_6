import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class lab6_4 {

    public static void main(String[] args) {

        // สร้างหน้าต่างหลัก
        JFrame f = new JFrame("Button with Image");
        f.setSize(300, 250);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        // โหลดรูปภาพ
        ImageIcon pic1 = new ImageIcon("E:\\IMG_2344.jpg");

        // ปรับขนาดรูปภาพสำหรับปุ่ม
        Image img = pic1.getImage();
        Image scaledImg = img.getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImg);

        // สร้างปุ่มพร้อมรูปภาพ
        JButton b1 = new JButton(scaledIcon);
        b1.setPreferredSize(new Dimension(150, 150));

        // เหตุการณ์เมื่อคลิกปุ่ม
        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // สร้างหน้าต่างใหม่สำหรับแสดงรูปใหญ่
                JOptionPane.showMessageDialog(f , "Buffed image");
                JFrame imgFrame = new JFrame("Big Image");
                imgFrame.setSize(600, 600);
                imgFrame.setLocationRelativeTo(f);

                // ใส่รูปต้นฉบับ (ไม่ย่อ)
                JLabel imgLabel = new JLabel(pic1);
                imgFrame.add(imgLabel);

                imgFrame.setVisible(true);
            }
        });

        // จัด layout และเพิ่มปุ่ม
        f.setLayout(new FlowLayout());
        f.add(b1);

        // แสดงหน้าต่างหลัก
        f.setVisible(true);
    }
}