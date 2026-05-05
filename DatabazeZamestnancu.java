package sprava;
import zaměstnanci.Zaměstnanci;
import zaměstnanci.urovenSpoluprace;
import datovyAnalytik.DatovyAnalytik;
import bezpečnostniSpecialista.BezpecnostniSpecialista;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class DatabazeZamestnancu {
	private Map<Integer, Zaměstnanci> databaze;
    private int dalsiVolneID;

    public DatabazeZamestnancu() {
        this.databaze = new HashMap<>();
        this.dalsiVolneID = 1;
}
    public void pridejDatovehoAnalytika(String Jmeno, String Prijmeni, int rokNarozeni) {
        int prideleneID = this.dalsiVolneID;
        this.dalsiVolneID++;
        Zaměstnanci novyAnalytik = new DatovyAnalytik(prideleneID, Jmeno, Prijmeni, rokNarozeni);
        this.databaze.put(prideleneID, novyAnalytik);
        System.out.println("Přidán Analytik: " + Jmeno + " " + Prijmeni + " (Přidělené ID: " + prideleneID + ")");

}
    public void pridejBezpecnostnihoSpecialistu(String Jmeno, String Prijmeni,int rokNarozeni) {
    	int prideleneID = this.dalsiVolneID;
    	this.dalsiVolneID++;
    	Zaměstnanci novySpecialista = new BezpecnostniSpecialista(prideleneID, Jmeno, Prijmeni, rokNarozeni);
    	this.databaze.put(prideleneID, novySpecialista);
    	System.out.println("Přidán Specialista:" + Jmeno + " " + Prijmeni + " (Přidělené ID: " + prideleneID +")");
    }
    public Zaměstnanci najdiZamestnance(int hledaneID) {
        if (databaze.containsKey(hledaneID)) {
            return databaze.get(hledaneID);
        } else {
            System.out.println("Zaměstnanec s ID " + hledaneID + " neexistuje!");
            return null;
            }
        }
        public void pridejSpolupraci(int IDZamestnance, int IDKolegy, urovenSpoluprace uroven) {
           
            Zaměstnanci prvni = najdiZamestnance(IDZamestnance);
            Zaměstnanci druhy = najdiZamestnance(IDKolegy);
            
            if (prvni == null || druhy == null) {
                System.out.println("Chyba: Jeden nebo oba zaměstnanci s těmito ID neexistují!");
                return;
            }

            if (IDZamestnance == IDKolegy) {
                System.out.println("Chyba: Zaměstnanec nemůže spolupracovat sám se sebou!");
                return;
            }

            prvni.pridejSpolupracovnika(IDKolegy, uroven);
            
            druhy.pridejSpolupracovnika(IDZamestnance, uroven);

            System.out.println("Spolupráce mezi ID " + IDZamestnance + " a ID " + IDKolegy + " byla úspěšně přidána.");
    
   }
        public void odeberZamestnance(int IDKeSmazani) {
            

            if (!databaze.containsKey(IDKeSmazani)) {
                System.out.println("Chyba: Zaměstnanec s ID " + IDKeSmazani + " neexistuje!");
                return;
            }
            databaze.remove(IDKeSmazani);

           
            for (Zaměstnanci z : databaze.values()) {
                z.odeberSpolupracovnika(IDKeSmazani);
            }

            System.out.println("Zaměstnanec s ID " + IDKeSmazani + " byl úspěšně odebrán (včetně všech vazeb).");
        }
  public void vypisDetailZamestnance(int hledaneID) {
            
         
            Zaměstnanci nalezeny = najdiZamestnance(hledaneID);

            
            if (nalezeny != null) {
                nalezeny.vypisInformaceAStatistiky();
            } 
            }
            
public void spustDovednostZaměstnanci1(int idDovednost){
                Zaměstnanci z = najdiZamestnance(idDovednost);
                if (z != null) {
                    
                    z.spustDovednost(this.databaze);
                }
       }
public void vypisAbecedneVeSkupinach() {
                    
          
                    List<Zaměstnanci> analytici = new ArrayList<>();
                    List<Zaměstnanci> specialistove = new ArrayList<>();

                    for (Zaměstnanci z : databaze.values()) {
                        
                        if (z instanceof DatovyAnalytik) {
                            analytici.add(z);
                        } else if (z instanceof BezpecnostniSpecialista) {
                            specialistove.add(z);
                        }
                    }

                    Comparator<Zaměstnanci> podlePrijmeni = Comparator.comparing(Zaměstnanci::getPrijmeni);

                    analytici.sort(podlePrijmeni);
                    specialistove.sort(podlePrijmeni);

                    System.out.println("\n=== DATOVÍ ANALYTICI (Abecedně) ===");
                    if (analytici.isEmpty()) {
                        System.out.println("Žádní analytici v databázi.");
                    } 
                    else {
                        for (Zaměstnanci a : analytici) {
                            System.out.println(a.getPrijmeni() + " " + a.getJmeno() + " (ID: " + a.getID() + ")");
                        }
                    }

                    System.out.println("\n=== BEZPEČNOSTNÍ SPECIALISTÉ (Abecedně) ===");
                    if (specialistove.isEmpty()) {
                        System.out.println("Žádní specialisté v databázi.");
                    } else {
                        for (Zaměstnanci s : specialistove) {
                            System.out.println(s.getPrijmeni() + " " + s.getJmeno() + " (ID: " + s.getID() + ")");
                        }
                    }
                }
public void vypisCelkoveStatistiky() {
    
    if (databaze.isEmpty()) {
        System.out.println("Databáze je prázdná, nelze vypsat statistiky.");
        return;
    }

    int celkemDobrych = 0;
    int celkemPrumernych = 0;
    int celkemSpatnych = 0;


    int maxVazeb = -1;
    Zaměstnanci rekordman = null;

   
    for (Zaměstnanci z : databaze.values()) {
        
        int pocetVazebZamestnance = z.getSeznamSpolupracovniku().size();
        
        if (pocetVazebZamestnance > maxVazeb) {
            maxVazeb = pocetVazebZamestnance;
            rekordman = z;
        }

        for (urovenSpoluprace uroven : z.getSeznamSpolupracovniku().values()) {
            if (uroven == urovenSpoluprace.DOBRA) celkemDobrych++;
            else if (uroven ==urovenSpoluprace.PRUMERNA) celkemPrumernych++;
            else if (uroven == urovenSpoluprace.SPATNA) celkemSpatnych++;
        }
    }

    System.out.println("\n=== CELKOVÉ FIREMNÍ STATISTIKY ===");


    if (rekordman != null && maxVazeb > 0) {
        System.out.println("Zaměstnanec s nejvíce vazbami: " + rekordman.getJmeno() + " " + rekordman.getPrijmeni() + 
                           " (ID: " + rekordman.getID() + ") s počtem vazeb: " + maxVazeb);
    } else {
        System.out.println("Zatím nebyla vytvořena žádná spolupráce, rekordman neexistuje.");
    }
    System.out.println("\nCelkový počet vazeb ve firmě: " + (celkemDobrych + celkemPrumernych + celkemSpatnych));
    
    if (celkemDobrych >= celkemPrumernych && celkemDobrych >= celkemSpatnych && celkemDobrych > 0) {
        System.out.println("Kvalita spolupráce je: DOBRÁ (" + celkemDobrych + "x)");
    } else if (celkemPrumernych >= celkemDobrych && celkemPrumernych >= celkemSpatnych && celkemPrumernych > 0) {
        System.out.println("Kvalita spolupráce je: PRŮMĚRNÁ (" + celkemPrumernych + "x)");
    } else if (celkemSpatnych > 0) {
        System.out.println("Kvalita spolupráce je: ŠPATNÁ (" + celkemSpatnych + "x)");
    } else {
        System.out.println("Zatím nebyly zaznamenány žádné úrovně spolupráce.");
    }
}
public void vypisPocetZamestnancuVeSkupinach() {
    int pocetAnalytiku = 0;
    int pocetSpecialistu = 0;

    for (Zaměstnanci z : databaze.values()) {
        
        if (z instanceof DatovyAnalytik) {
            pocetAnalytiku++;
        } else if (z instanceof BezpecnostniSpecialista) {
            pocetSpecialistu++;
        }
    }

    System.out.println("\n=== POČET ZAMĚSTNANCŮ VE SKUPINÁCH ===");
    System.out.println("Datoví analytici: " + pocetAnalytiku);
    System.out.println("Bezpečnostní specialisté: " + pocetSpecialistu);
    System.out.println("Celkem zaměstnanců: " + databaze.size());
    System.out.println("======================================");
}
public void ulozZamestnanceDoSouboru(int idKeStazeni) {
    Zaměstnanci z = najdiZamestnance(idKeStazeni);
    if (z == null) {
        return;
    }
    String nazevSouboru = "zamestnanec_" + z.getID() + ".txt";

    try (PrintWriter writer = new PrintWriter(nazevSouboru)) {
        
        writer.println(z.getClass().getSimpleName()); 
        writer.println(z.getID());
        writer.println(z.getJmeno());
        writer.println(z.getPrijmeni());
        writer.println(z.getrokNarozeni());
    
        writer.println("---VAZBY---");
        for (Map.Entry<Integer, urovenSpoluprace> zaznam : z.getSeznamSpolupracovniku().entrySet()) {
            writer.println(zaznam.getKey() + ";" + zaznam.getValue());
        }

        System.out.println("Zaměstnanec byl úspěšně uložen do souboru: " + nazevSouboru);

    } catch (IOException e) {
        System.out.println("Nastala chyba při ukládání do souboru: " + e.getMessage());
    }
}
public void nactiZamestnanceZeSouboru(String nazevSouboru) {
    File soubor = new File(nazevSouboru);
    try (Scanner ctecka = new Scanner(soubor)) {
        String typZamestnance = ctecka.nextLine();
        int id = Integer.parseInt(ctecka.nextLine());
        String jmeno = ctecka.nextLine();
        String prijmeni = ctecka.nextLine();
        int rok = Integer.parseInt(ctecka.nextLine());

        if (databaze.containsKey(id)) {
            System.out.println("Chyba: Zaměstnanec s ID " + id + " už v databázi existuje, načtení bylo zrušeno!");
            return;
        }

       Zaměstnanci novyZamestnanec;
        if (typZamestnance.equals("DatovyAnalytik")) {
            novyZamestnanec = new DatovyAnalytik(id, jmeno, prijmeni, rok);
        } else if (typZamestnance.equals("BezpecnostniSpecialista")) {
            novyZamestnanec = new BezpecnostniSpecialista(id, jmeno, prijmeni, rok);
        } else {
            System.out.println("Chyba: Neznámý typ zaměstnance v souboru!");
            return;
        }

        if (ctecka.hasNextLine()) {
            String oddelovac = ctecka.nextLine();
            while (ctecka.hasNextLine()) {
                String radek = ctecka.nextLine();
                if (radek.trim().isEmpty()) continue; 
                String[] casti = radek.split(";");
              
                if (casti.length == 2) {
                    int idKolegy = Integer.parseInt(casti[0]);
                    urovenSpoluprace uroven = urovenSpoluprace.valueOf(casti[1]); 
                    novyZamestnanec.pridejSpolupracovnika(idKolegy, uroven);
                }
            }
        }

        databaze.put(id, novyZamestnanec);
        
        
        if (id >= this.dalsiVolneID) {
            this.dalsiVolneID = id + 1;
        }

        System.out.println("Zaměstnanec " + jmeno + " " + prijmeni + " (ID: " + id + ") byl úspěšně načten.");

    } catch (FileNotFoundException e) {
        System.out.println("Chyba: Soubor s názvem '" + nazevSouboru + "' se nepodařilo najít.");
    } catch (Exception e) {
        System.out.println("Chyba při čtení souboru (pravděpodobně je poškozený): " + e.getMessage());
    }
}
}
 