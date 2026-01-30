public class regex2{
    public static void main(String args[]){
        System.out.println("s".matches("\\w{1}"));
        System.out.println("1234".matches("\\d{4}"));
        System.out.println("sakth12".matches("^\\w{5}\\d{2}$"));
        System.out.println("sakthi varshini86".matches("^\\w{6}\\s\\w{8}\\d{2}$"));
        System.out.println("sakthi12".matches("^\\w{5}[^\\s]\\d{2}$"));
        System.out.println("Sakthi12".matches("^[^A-Z].*\\d{2}$"));
        System.out.println("9443668298".matches("^[6-9]\\d{9}$"));
        System.out.println("Sakthi123".matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])\\w{8,}$"));


              
    }
}