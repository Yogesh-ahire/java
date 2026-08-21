

class LC8 {
  static int getans(String s){
         s = s.strip().toLowerCase();
        boolean leadZero = true;
        boolean minus = false;
        String news = "";
        for(int i = 0; i<s.length(); i++){
            // first char is not any number or is a .
            if((s.charAt(i) >= 'a' && s.charAt(i) <= 'z') && news.length() == 0 || (s.charAt(i) == '.' && news.length() == 0))
                return 0;
            
            //deal with leading zeros
            if(s.charAt(i) == '0' && leadZero == true)
                continue;

            // handle the mid - or .
            if((s.charAt(i) == '-' && minus == true) || (s.charAt(i) == '.' && news.length() != 0)|| (s.charAt(i) == '+' && news.length() != 0)){
                if(minus == true){
                    return ((-1 * Integer.parseInt(news)) < Integer.MIN_VALUE)? Integer.MIN_VALUE: (-1 * Integer.parseInt(news));
                }else{
                    return (Integer.parseInt(news)>Integer.MAX_VALUE)? Integer.MAX_VALUE: Integer.parseInt(news);
                }
            }
                
            // - sign incounter for first time for in mid 
            if(s.charAt(i) == '-' && minus == false){
                minus = true;
                continue;
            }

            // char in betweeen any . +  
            if((s.charAt(i) >= 'a' && s.charAt(i) <= 'z' && news.length() != 0) || (s.charAt(i) == '.' && news.length() != 0) || s.charAt(i) == '+' && news.length() != 0){
                if(minus == true){
                    return ((-1 * Integer.parseInt(news)) < Integer.MIN_VALUE)? Integer.MIN_VALUE: (-1 * Integer.parseInt(news));
                }else{
                     return (Integer.parseInt(news)>Integer.MAX_VALUE)? Integer.MAX_VALUE: Integer.parseInt(news);
                }
            }

            if(s.charAt(i)>= '0' && s.charAt(i)<='9'){
                news += s.charAt(i); 
                leadZero = false;
            }
        }

        if(news.length() == 0)
            return 0;

        if(minus == true){
            return ((-1 * Integer.parseInt(news)) < Integer.MIN_VALUE)? Integer.MIN_VALUE: (-1 * Integer.parseInt(news)) ;
        }else{
            return (Integer.parseInt(news)>Integer.MAX_VALUE)? Integer.MAX_VALUE: Integer.parseInt(news);
        }
    }
    
    public static void main(String args[]){
       String s = "0-1";
      System.out.println(getans(s));
    }
}