public class Premium extends Medlemskap {
    public Premium(String namn, int passKvar) {
        super(namn, passKvar);
    }

    @Override
    public void visaFormaner() {
        System.out.println(getNamn() + " (Premium) - 549kr/mån: Gym, gruppträning och spa. Pass kvar: " + getPassKvar());
    }
}