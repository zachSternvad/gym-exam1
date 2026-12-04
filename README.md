# Examination 1 – Gymmedlemskap

## 1. Hur kör man programmet:
Programmet körs genom att starta `main`-metoden i filen `Main.java` (med den gröna kör-pilen i IntelliJ).

## 2. Felsökning:
Tycker hela intelliJ är ett fel jämfört med vs code med spell checking och autocomplete o sånt man måste stänga av. Annars har det inte vart så mycket dom flesta röda raderna försvann när hela den `.java` filen var färdigskriven.

## 3. Hjälpmedel:
Mycket Youtube och google, lite gemini när jag körde fast med själva java kod strukturen då jag är mer van vid python och för att formatera README. När jag väl använde den så skrev jag om koden lite simplare och tog bort kommentarer den la till då den hallucinerar litegrann.

## 4. Ny Sort:
### Vilka rader du lade till i `Main`:
Medlemskap student = new Student("Frank", 8);
skrivUt(student);

### Varför inget annat behövdes ändras:
`skrivUt(Medlemskap m)` tar emot superklassen `Medlemskap` och anropar bara `m.visaFormaner()`. Eftersom `Student` ärver från `Medlemskap` och har sin egen `@Override` på `visaFormaner()` väljer Java själv rätt version när programmet körs (polymorfism). Man slipper alltså både `if`-satser och `instanceof`, och nya sorter funkar direkt utan att man behöver röra `skrivUt`.

Utskrift från en körning:
```text
Johan (Bas) - 299kr/mån: Tillgång till gymmet. Pass kvar: 5
Seth (Premium) - 549kr/mån: Gym, gruppträning och spa. Pass kvar: 12
Frank (Student) - 199kr/mån: Studentpris på gym och gruppträning. Pass kvar: 8
Pass 1 genomfört för Johan. Pass kvar: 4
Pass 2 genomfört för Johan. Pass kvar: 3
Pass 3 genomfört för Johan. Pass kvar: 2
Kan inte sätta antal pass till -1. Pass kvar är fortfarande 2.
Antal medlemmar: 3
```