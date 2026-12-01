// Abstract för att ett "allmänt" medlemskap inte finns på riktigt, går inte att göra new Medlemskap()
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

    public int getPassKvar() {
        return passKvar;
    }

    public static int getAntalMedlemmar() {
        return antalMedlemmar;
    }

    // Stoppar negativa tal så man inte kan ha mindre än 0 pass kvar
    public void setPassKvar(int nyttAntal) {
        if (nyttAntal < 0) {
            System.out.println("Kan inte sätta antal pass till " + nyttAntal + ". Pass kvar är fortfarande " + passKvar + ".");
            return;
        }
        this.passKvar = nyttAntal;
    }

    // Måste finnas i alla subklasser eftersom de skriver ut olika förmåner
    public abstract void visaFormaner();
}
