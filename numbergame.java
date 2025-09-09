import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class NumberGame extends JFrame implements ActionListener{
    JLabel label1,label2,result;
    JTextField tField;
    JButton Guess_button;
    Random rand = new Random();
    int target,attempt=5;
    numbergame(){
        target = rand.nextInt(100);
        this.setSize(500,500);
        this.setTitle("Number Game");
        this.setLayout(null);


        label1 = new JLabel("Number Game");
        label1.setFont(new Font("MV Boli",Font.PLAIN,50));
        label1.setForeground(Color.red);
        label1.setBounds(90,0, 400, 50);
       
        
        label2 = new JLabel("Enter any Number : ");
        label2.setFont(new Font("Timew New Roman",Font.PLAIN,20));
        label2.setForeground(Color.BLUE);
        label2.setBounds(140, 100, 400, 100);
       

        tField = new JTextField();
        tField.setBounds(140, 180, 150, 20);
        

        Guess_button = new JButton("Guess");
        Guess_button.setBounds(140, 210, 70, 30);
        Guess_button.setFont(new Font("roboto",Font.BOLD,12));
        Guess_button.setForeground(Color.cyan);
        Guess_button.setBackground(Color.BLACK);
        Guess_button.setFocusable(false);
        Guess_button.addActionListener(this);


        result = new JLabel("Your result will appear here");
        result.setBounds(140, 250, 200, 50);
        result.setFont(new Font("Verdana",Font.PLAIN,20));
        result.setForeground(Color.GREEN);

       

        this.add(label1);
        this.add(label2);
        this.add(tField);
        this.add(Guess_button);
        this.add(result);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }




    public static void main(String[] args) {
        numbergame ng= new numbergame();
    }





    @Override
    public void actionPerformed(ActionEvent e) {
       

        if(e.getSource()==Guess_button){

            if(attempt>0){
                  int input = Integer.parseInt(tField.getText());
                  if(input==target)
            {
                int score = attempt*20;
                Guess_button.setEnabled(false);
                result.setText("Congratulations! you won / your score : "+score);
            }
            else if(input<target)
            result.setText("Too Low! try again ");
            else result.setText("Too High! try again");

            attempt--;
            }
          
            else{
                result.setText("Sorry, you Lose the game ");
            }
        }
    } 
}
