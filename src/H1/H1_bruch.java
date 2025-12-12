package H1;

public class H1_bruch {

    int zaehler;
    int nenner;

    public H1_bruch(int zaehler, int nenner) {
        this.zaehler = zaehler;
        this.nenner = nenner;
    }

    private int ggT(int x, int y) {
        while (y != 0) {
            int rest = x % y;
            x = y;
            y = rest;
        }
        return x;
    }

    public void shorten() {
        int g = ggT(zaehler, nenner);
        zaehler /= g;
        nenner /= g;
    }

    public boolean hasSameValueAs(H1_bruch b) {
        H1_bruch aK = new H1_bruch(this.zaehler, this.nenner);
        H1_bruch bK = new H1_bruch(b.zaehler, b.nenner);

        aK.shorten();
        bK.shorten();

        return aK.zaehler == bK.zaehler &&
               aK.nenner == bK.nenner;
    }
}

