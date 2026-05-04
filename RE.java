/*regular expressions
public class RE { 
    public static void main(String[] args) {
        String x="f";       //true only from 0-9 and a-z
        System.out.println(x.matches("."));
    }

    
}
*/

/* 
public class RE { 
    public static void main(String[] args) {
        String x="abc";       //true only for exactly given letters
        System.out.println(x.matches("abc"));
    }
}
    */

public class RE { 
    public static void main(String[] args) {
        String x="h";       //true only for letters other than abc
        System.out.println(x.matches("[^abc]"));    
    }
}