/*Java JOptionPane
    The JOptionPane class is used to provide standard dialog boxes such as message didalog box, 
    comfirm dialog box and input dialog box.
*/

import javax.swing.*;

public class JD7JOptionPane {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        // JOptionPane.showMessageDialog(frame, "Wellcome to Java Development.");

        // for message with warning alert
        // JOptionPane.showMessageDialog(frame, "Wellcome to Java Development.",
        // "Alert", JOptionPane.WARNING_MESSAGE);

        // inpute dialog
        String name = JOptionPane.showInputDialog(frame, "Enter your Name");
        System.out.println(name);
    }
}
