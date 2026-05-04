public class problmonRE{
    public static void main(String[] args) {
        String x="shashank@gmail.com";
        int i=x.indexOf("@");
        String uname=x.substring(0,i);
        String domain=x.substring(i,x.length());
        System.out.println("username: "+uname);
         System.out.println("domain name: "+domain);
        System.out.println(x.matches("\\w*@gmail.*"));
    }
}