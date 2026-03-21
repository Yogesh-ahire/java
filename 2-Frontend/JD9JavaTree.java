import javax.swing.JFrame;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;

public class JD9JavaTree {
    public static void main(String args[]){
        JFrame frame  = new JFrame("Main");
        frame.setSize(400,400);
        frame.setVisible(true);

        DefaultMutableTreeNode style = new DefaultMutableTreeNode("Style");
        DefaultMutableTreeNode color = new DefaultMutableTreeNode("Color");
        DefaultMutableTreeNode font = new DefaultMutableTreeNode("Font");

        style.add(color);
        style.add(font);

        DefaultMutableTreeNode red = new DefaultMutableTreeNode("red");
        DefaultMutableTreeNode blue = new DefaultMutableTreeNode("blue");
        DefaultMutableTreeNode white = new DefaultMutableTreeNode("white");
        DefaultMutableTreeNode green = new DefaultMutableTreeNode("green");

        color.add(red);
        color.add(blue);
        color.add(white);
        color.add(green);

        JTree jt = new JTree(style);
        frame.add(jt);
    }
}
