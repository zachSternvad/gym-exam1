public class Student extends Medlemskap {
    public Student(String namn, int passKvar) {
        super(namn, passKvar);
    }

    @Override
    public void visaFormaner() {
        System.out.println(getNamn() + " (Student) - 199kr/mån: Studentpris på gym och gruppträning. Pass kvar: " + getPassKvar());
    }
}
