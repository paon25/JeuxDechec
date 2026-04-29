
public class Main {
    public static void main(String[] args) {

        Reine reine = new Reine(0, 0);

        System.out.println(reine.isValidMove(0, 5)); // true
        System.out.println(reine.isValidMove(5, 0)); // true
        System.out.println(reine.isValidMove(3, 3)); // true
        System.out.println(reine.isValidMove(2, 3)); // false

        reine.move(3, 3);
        reine.move(2, 5);
    }
}