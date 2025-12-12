package H1;

public class H1_main {
    public static void main(String[] args) {

        H1_bruch b1 = new H1_bruch(25, 5);
        b1.shorten();
        System.out.println("25/5 gekürzt = " + b1.zaehler + "/" + b1.nenner);

        H1_bruch b2 = new H1_bruch(8, 12);
        b2.shorten();
        System.out.println("8/12 gekürzt = " + b2.zaehler + "/" + b2.nenner);

        H1_bruch b3 = new H1_bruch(4, 3);
        b3.shorten();
        System.out.println("4/3 gekürzt = " + b3.zaehler + "/" + b3.nenner);

        H1_bruch b4 = new H1_bruch(5, 3);
        H1_bruch b5 = new H1_bruch(15, 9);
        System.out.println("5/3 und 15/9 gleich? " + b4.hasSameValueAs(b5));
    }
}

