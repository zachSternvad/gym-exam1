// Abstract för att ett allmänt medlemskap inte finns på riktigt, hindrar new Medlemskap()
public abstract class Medlemskap {
    private final String namn;
    private int passKvar;
    private static int antalMedlemmar = 0;

    public Medlemskap(String namn, int passKvar) {
        this.namn = namn;
        this.passKvar = passKvar;
        antalMedlemmar++;
    }

    public String getNamn() {
        return namn;
    }
}
