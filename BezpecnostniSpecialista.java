package bezpečnostniSpecialista;
import java.util.Map;

import zaměstnanci.Zaměstnanci;
import zaměstnanci.urovenSpoluprace;

public class BezpecnostniSpecialista extends Zaměstnanci{
	public BezpecnostniSpecialista(int id, String jmeno, String prijmeni, int rokNarozeni) {
        super(id, jmeno, prijmeni, rokNarozeni);
    }

	@Override
	public void spustDovednost(Map<Integer, Zaměstnanci> celofiremniDatabaze) {
	    System.out.println("Specialista " + getPrijmeni() + " počítá rizikové skóre...");
	    
	    int pocetVazeb = getSeznamSpolupracovniku().size();
	    if (pocetVazeb == 0) {
	        System.out.println("Rizikové skóre: 0 (Žádné vazby)");
	        return;
	    }

	    double soucetRizika = 0;
	    for (urovenSpoluprace uroven : getSeznamSpolupracovniku().values()) {
	       
	        if (uroven == urovenSpoluprace.SPATNA) soucetRizika += 3;
	        else if (uroven == urovenSpoluprace.PRUMERNA) soucetRizika += 2;
	        else if (uroven == urovenSpoluprace.DOBRA) soucetRizika += 1;
	    }
	    double rizikoveSkore = (soucetRizika / pocetVazeb) * pocetVazeb; 
	    
	    System.out.println("Vypočítané rizikové skóre: " + rizikoveSkore);
	}
}