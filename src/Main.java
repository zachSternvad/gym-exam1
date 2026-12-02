public class Main {
    // Tar emot alla sorter av Medlemskap så vi slipper if-satser och instanceof
    public static void skrivUt(Medlemskap m) {
        m.visaFormaner();
    }

    public static void main(String[] args) {
        Medlemskap bas = new Bas("Johan", 5);
        Medlemskap premium = new Premium("Seth", 12);
        Medlemskap student = new Student("Frank", 8);

        skrivUt(bas);
        skrivUt(premium);
        skrivUt(student);

        // Kör 3 pass för Johan och räknar ner
        for (int i = 1; i <= 3; i++) {
            bas.setPassKvar(bas.getPassKvar() -1);
            System.out.println("Pass " + i + " genomfört för " + bas.getNamn() + ". Pass kvar: " + bas.getPassKvar());
        }

        // Testar att regeln stoppar ett ogiltigt värde
        bas.setPassKvar(-1);

        System.out.println("Antal medlemmar: " + Medlemskap.getAntalMedlemmar());
    }
}
