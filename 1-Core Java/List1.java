// import java.util.ArrayList;
// import java.util.Collections;
// import java.util.Comparator;
// import java.util.List;

// public class List1{
//     public static void main(String[] args) {

//         Comparator<String> com = new Comparator<String>() {
//             public int compare(String i, String j ){
                
//                 if(i.length()>j.length())
//                     return 1;
//                 else
//                     return -1;
//             }
//         };

//         List <String> ls = new ArrayList<>();
        
//         ls.add("yogesh");
//         ls.add("Prakash");
//         ls.add("Ahire");
//         ls.add("hi");
//         ls.add("helo");

//         Collections.sort(ls, com );

//         for(String s : ls){
//             System.out.println(s);
//         }

//     }
// }

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class List1 {
    public static void main(String[] args) {

        List<String> ls = new ArrayList<>();
        
        ls.add("yogesh");
        ls.add("Prakash");
        ls.add("Ahire");
        ls.add("hi");
        ls.add("helo");

        // Modern Java 8+ approach: Clean, readable, and handles the '0' equality case automatically.
        // Reversed ensures descending order based on length.
        ls.sort(Comparator.comparingInt(String::length).reversed());

        for (String s : ls) {
            System.out.println(s);
        }
    }
}