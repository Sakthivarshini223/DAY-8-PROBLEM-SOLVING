public class regular{
    public static void main(String args[]){
        System.out.println("a".matches("a?"));
        System.out.println("".matches("a+"));
        System.out.println("a".matches("a*"));
        System.out.println("".matches("a{2}"));
        System.out.println("aaa".matches("a{3,6}"));
    }
}