import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class JD4TextFeildArea {
    public static void main(String[] args) {
       JFrame frame = new JFrame("Main Frame");
    
       // set width and hight of the frame 
       frame.setSize(400, 400);
       frame.setLayout(null);//java had different different layouts
       frame.setVisible(true);// setting the visibility of frame 

       JLabel l = new JLabel("click the button below!");
       l.setBounds(110, 65, 150, 30); // location and size
       frame.add(l);

       JButton b = new JButton("clck me");
    // JButton b = new JButton("new ImageIcon("path of the image")"); use to add image in button 
       b.setBounds(120, 100, 100, 50); // location and size
       frame.add(b);

       // text inpute
       JTextField t1 = new JTextField("User Name");
       t1.setBounds(120, 180, 100, 30);
       frame.add(t1);

       //password field
       JPasswordField p1 = new JPasswordField();
       p1.setBounds(120,220,100,30);
       frame.add(p1);

       //Text area
       JTextArea t2 = new JTextArea("tell me about yourself");
       t2.setBounds(120, 260, 150, 60);
       frame.add(t2);
}
}
