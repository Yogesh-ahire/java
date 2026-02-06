import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;

public class JD6RadioBtnComboBoxetc {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Main Frame");
        frame.setSize(500, 500);
        frame.setLayout(null);
        frame.setVisible(true);

        JLabel l = new JLabel("Which is Your Favorite language?");
        l.setBounds(50,30, 300, 30);
        frame.add(l);

        //checkbox 
        JCheckBox ckBox1 = new JCheckBox("Java");
        ckBox1.setBounds(50, 60, 60, 30);
        frame.add(ckBox1);
        JCheckBox ckBox2 = new JCheckBox("C++");
        ckBox2.setBounds(50, 90, 60, 30);
        frame.add(ckBox2);

        //Radio Button
        JRadioButton RBtn1 = new JRadioButton("Python");
        RBtn1.setBounds(50, 120, 80, 30);
        frame.add(RBtn1);
        JRadioButton RBtn2 = new JRadioButton("JavaScript");
        RBtn2.setBounds(50, 150, 100, 30);
        frame.add(RBtn2);


        //BomboBox --> DropDown
        String data[] = {"Java", "Python", "C++", "JavaScript"}; 
        JComboBox cbBox = new JComboBox(data);
        cbBox.setBounds(50, 180, 100, 30);
        frame.add(cbBox);
    }
}
