package zaměstnanci;
import java.util.Map;
import java.util.HashMap;

public abstract class Zaměstnanci {private int ID; private String Jmeno; private String Prijmeni; private int rokNarozeni; 	private Map<Integer, urovenSpoluprace> seznamSpolupracovniku;

protected Zaměstnanci (int ID, String Jmeno, String Prijmeni, int rokNarozeni)  {

	this.ID=ID;
	this.Jmeno=Jmeno;
	this.Prijmeni=Prijmeni;
	this.rokNarozeni=rokNarozeni;
	this.seznamSpolupracovniku = new HashMap<>();
}
public void pridejSpolupracovnika(int IDKolegy, urovenSpoluprace uroven) {
    this.seznamSpolupracovniku.put(IDKolegy, uroven);
}

public int getID()
{
	return ID;
}
public String getJmeno()
{
	return Jmeno;
}
public String getPrijmeni()
{
	return Prijmeni;
}
public int getrokNarozeni()
{
	return rokNarozeni;
}
public Map<Integer, urovenSpoluprace> getSeznamSpolupracovniku() {
    return this.seznamSpolupracovniku;
}public abstract void spustDovednost(Map<Integer, Zaměstnanci> celofiremniDatabaze);

public void odeberSpolupracovnika(int idKolegy) {
    this.seznamSpolupracovniku.remove(idKolegy);
}
public void vypisInformaceAStatistiky() {
    System.out.println("\n=== DETAIL ZAMĚSTNANCE ===");
    System.out.println("ID: " + this.ID);
    System.out.println("Jméno a příjmení: " + this.Jmeno + " " + this.Prijmeni);
    System.out.println("Rok narození: " + this.rokNarozeni);
    
    System.out.println("Zařazení: " + this.getClass().getSimpleName());

    System.out.println("\n--- Statistiky spolupráce ---");
    
    int pocetDobrych = 0;
    int pocetPrumernych = 0;
    int pocetSpatnych = 0;

    for (urovenSpoluprace uroven : this.seznamSpolupracovniku.values()) {
        if (uroven == urovenSpoluprace.DOBRA) pocetDobrych++;
        else if (uroven == urovenSpoluprace.PRUMERNA) pocetPrumernych++;
        else if (uroven == urovenSpoluprace.SPATNA) pocetSpatnych++;
    }

    System.out.println("Celkový počet kolegů v seznamu: " + this.seznamSpolupracovniku.size());
    System.out.println("- Dobrá spolupráce: " + pocetDobrych + "x");
    System.out.println("- Průměrná spolupráce: " + pocetPrumernych + "x");
    System.out.println("- Špatná spolupráce: " + pocetSpatnych + "x");
    System.out.println("==========================\n");
}
}
