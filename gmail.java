public class gmail {
    public static void main(String[] args) {
        String email="smg@yahoo.com";
        String domain;
        String username=email.substring(0,2);
        domain=email.substring(email.indexOf("@")+1);
        int length=email.length();
        System.out.println(domain);
    }
    
}
