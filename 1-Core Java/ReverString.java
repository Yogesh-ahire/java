public class ReverString{
    public static void main(String[]args){
        String str = "madam";
        String revstr = "";
        for(int i=0;i<str.length();i++){
            revstr = str.charAt(i) + revstr  ;
        }
       System.out.println(revstr);
        if(str.equals(revstr))
            System.out.println("str is palindrom");
        else
            System.out.println("Str is not palindrom");
    }
}