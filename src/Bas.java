public class Bas extends Medlemskap {
    public Bas(String namn, int passKvar) {
        //Skickar upp värderna till medlemskap eftersom fälten är privata där
        super(namn, passKvar);
    }

    @Override
    public void visaFormaner() {
        System.out.println(getNamn() + " (Bas) - 299kr/mån: Tillgång till gymmet. Pass kvar: " + getPassKvar());
    }
}
