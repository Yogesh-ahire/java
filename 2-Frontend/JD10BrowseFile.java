//import javax.swing.JFileChooser;
import java.awt.*; 
import javax.swing.JFrame;

public class JD10BrowseFile {

    public static void main(String[] args) {

        //this are use to create file chooser in avax.swing.JFileChooser
        // JFileChooser fc = new JFileChooser("c:");
        // fc.showSaveDialog(null);

        JFrame frame = new JFrame("Main");
        frame.setSize(400,400);
        frame.setVisible(true);

        Image icon = Toolkit.getDefaultToolkit().getImage("E:\\Syllabus\\icon.png");
        frame.setIconImage(icon);
    }
}