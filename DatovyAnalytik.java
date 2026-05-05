package datovyAnalytik;

import java.util.Map;

import zaměstnanci.Zaměstnanci;

public class DatovyAnalytik extends Zaměstnanci {
	public DatovyAnalytik(int ID, String Jmeno, String Prijmeni, int rokNarozeni) {
      
        super(ID, Jmeno, Prijmeni, rokNarozeni);
    }
	@Override
	public void spustDovednost(Map<Integer, Zaměstnanci> celofiremniDatabaze) {
	    System.out.println("Analytik " + getPrijmeni() + " spouští analýzu vazeb...");
	    
	    int maxSpolecnych = -1;
	    int idKolegySNejviceShodami = -1;

	
	    for (Integer IDKolegy : getSeznamSpolupracovniku().keySet()) {
	        Zaměstnanci kolega = celofiremniDatabaze.get(IDKolegy);
	        
	        if (kolega != null) {
	            int pocetSpolecnych = 0;
	            
	    
	            for (Integer jehoKolegaId : kolega.getSeznamSpolupracovniku().keySet()) {
	                if (this.getSeznamSpolupracovniku().containsKey(jehoKolegaId)) {
	                    pocetSpolecnych++;
	                }
	            }

	            if (pocetSpolecnych > maxSpolecnych) {
	                maxSpolecnych = pocetSpolecnych;
	                idKolegySNejviceShodami = IDKolegy;
	            }
	        }
	    }

	    if (idKolegySNejviceShodami != -1) {
	        System.out.println("Nejvíce společných vazeb (" + maxSpolecnych + ") má s kolegou ID: " + idKolegySNejviceShodami);
	    } else {
	        System.out.println("Analytik nemá dostatek vazeb pro výpočet.");
	    }
	}
}
