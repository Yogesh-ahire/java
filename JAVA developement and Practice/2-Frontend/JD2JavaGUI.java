import javax.swing.*;
public class JD2JavaGUI {
    public static void main(String[] args) {
       JFrame frame = new JFrame("Main Frame");
    
       // set width and hight of the frame 
       frame.setSize(400, 400);
       frame.setLayout(null);//java had different different layouts
       frame.setVisible(true);// setting the visibility of frame 
    }
}

/*Java Swing 
    Swing is use to create a graphical user interface for a java based application. 
    an interface is a dashboard that allows a user to interact with the system.
    the java applications created using swing are compatible with the windows operating system.

    the javax.Swing package provides classes for java swing API such as JButton, JtextField, etc.

    before swing java uses AWT for GUI 

Java AWT
-> AWT components are platform-dependent.
-> AWT components are heavyweight.
-> AWT provides less components than Swing

Java Swing 
-> Java Swing components are platform-independent.
-> Java Swing components are lightweight.
-> Swing provides more powerful component such as tables, lists, scrollpanes, etc.
*/