import javax.swing.JFrame;
import javax.swing.JTable;

public class JD5Table {
    public static void main(String args[]){
        JFrame frame = new JFrame("Main Frame");
        frame.setSize(500, 500);
        frame.setLayout(null);
        frame.setVisible(true);

        //tabel
        String coulums[] = {"name", "ID", "salary"};
        String data[][] = {
            {"Yogesh", "102", "55000"},
            {"suresh", "308", "65000"},
            {"ahemad", "420", "35000"}
        };

        JTable table = new JTable(data, coulums);
        table.setBounds(1,1,300,300);
        frame.add(table);
    }
}
