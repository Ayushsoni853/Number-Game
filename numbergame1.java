import java.awt.Color;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
public class numbergame1 {
    public static void main(String[] args) {

        JFrame frame = new JFrame();
        frame.setTitle("GUSSING NUMBER GAME");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);
        frame.setSize(700,700);
        frame.setVisible(true);

        ImageIcon image = new ImageIcon("images.png");
        frame.setIconImage(image.getImage());


        JLabel label = new JLabel();
        label.setText("Number Gussing Game");
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.TOP);
        label.setForeground(Color.BLUE);
        label.setFont(new Font("MV Boli",Font.BOLD,70));
        frame.add(label);
        

    }
}