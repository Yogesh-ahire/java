import javax.swing.*;

public class JD3ButtonLables {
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

    }
}
