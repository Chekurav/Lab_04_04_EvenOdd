public class Main {
    public static void main(String[] args) {
        int numberToExamine = 4;
        int remainder = numberToExamine % 2;

        System.out.println("Is the number odd?" + (remainder != 0));
        System.out.println("Is the number even?" + (remainder == 0));
    }
}