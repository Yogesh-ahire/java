
import javax.swing.*;
public class JD8Menubar {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Main Frame");
        frame.setSize(400,400);
        frame.setLayout(null);
        frame.setVisible(true);

        JMenuBar bar = new JMenuBar();

        //declaring required items
        JMenu menu, submenu;
        JMenuItem i1, i2, i3, i4, i5;

        //initializing declared items
        menu = new JMenu("Menu");
        submenu = new JMenu("Sub Menu");
        i1 = new JMenuItem("Item 1");
        i2 = new JMenuItem("Item 2");
        i3 = new JMenuItem("Item 3");
        i4 = new JMenuItem("Item 4");
        i5 = new JMenuItem("Item 5");

        menu.add(i1);
        menu.add(i2);
        menu.add(i3);

        submenu.add(i4);
        submenu.add(i5);

        menu.add(submenu);

        bar.add(menu);

        frame.setJMenuBar(bar);
    }
}
