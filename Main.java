package main;
	import java.util.Scanner;

import sprava.DatabazeZamestnancu;
import zaměstnanci.urovenSpoluprace;

	public class Main {
	    public static void main(String[] args) {
	        
	      
	        DatabazeZamestnancu sprava = new DatabazeZamestnancu();
	       
	        Scanner scanner = new Scanner(System.in);
	        boolean beziProgram = true;

	        System.out.println("Program spuštěn");
	        while (beziProgram) {
	            System.out.println("\n=== HLAVNÍ MENU ===");
	            System.out.println("1 - Přidat zaměstnance (Bod A)");
	            System.out.println("2 - Přidat spolupráci (Bod B)");
	            System.out.println("3 - Vyhledat zaměstnance (Bod D)");
	            System.out.println("0 - Uložit a ukončit program");
	            System.out.print("Vyberte akci: ");

	            int volba = scanner.nextInt();
	            scanner.nextLine(); 
	            
	            switch (volba) {
	                case 1:
	                    System.out.print("Zadejte jméno: ");
	                    String jmeno = scanner.nextLine();
	                    System.out.print("Zadejte příjmení: ");
	                    String prijmeni = scanner.nextLine();
	                    System.out.print("Zadejte rok narození: ");
	                    int rok = scanner.nextInt();
	                    
	                    
	                    sprava.pridejDatovehoAnalytika(jmeno, prijmeni, rok);
	                    break;

	                case 2:
	                    System.out.print("Zadejte ID prvního zaměstnance: ");
	                    int id1 = scanner.nextInt();
	                    System.out.print("Zadejte ID druhého zaměstnance: ");
	                    int id2 = scanner.nextInt();
	                    
	                    
	                    sprava.pridejSpolupraci(id1, id2, urovenSpoluprace.DOBRA);
	                    break;
	                    
	                case 3:
	                    System.out.print("Zadejte ID zaměstnance, kterého chcete odebrat: ");
	                    int idSmazat = scanner.nextInt();
	                    scanner.nextLine();
	                    
	            
	                    sprava.odeberZamestnance(idSmazat);
	                    break;
	                    
	                case 4:
	                    System.out.print("Zadejte ID zaměstnance pro detailní výpis: ");
	                    int idVyhledat = scanner.nextInt();
	                    scanner.nextLine(); 
	                 
	                    sprava.vypisDetailZamestnance(idVyhledat);
	                    break;
	                    
	                case 5:
	                    System.out.print("Zadejte ID zaměstnance pro spuštění dovednosti: ");
	                    int idDovednost = scanner.nextInt();
	                    sprava.spustDovednostZaměstnanci1(idDovednost);
	                    break;
	                    
	                case 6:
	                    sprava.vypisAbecedneVeSkupinach();
	                    break;
	                    
	                case 7:
	                    sprava.vypisCelkoveStatistiky();
	                    break;
	                    
	                case 8:
	                    sprava.vypisPocetZamestnancuVeSkupinach();
	                    break;    
	                    
	                case 9:
	                    System.out.print("Zadejte ID zaměstnance, kterého chcete exportovat do souboru: ");
	                    int idUlozit = scanner.nextInt();
	                    sprava.ulozZamestnanceDoSouboru(idUlozit);
	                    break;
	                    
	                case 10: 
	                    System.out.print("Zadejte přesný název souboru k načtení (např. zamestnanec_1.txt): ");
	                    String souborKNacteni = scanner.nextLine();
	                    sprava.nactiZamestnanceZeSouboru(souborKNacteni);
	                    break;
	                    
	                case 0:
	                    System.out.println("Ukončit program...");
	                    beziProgram = false;
	                    break;
	                   

	                default:
	                    System.out.println("Neplatná volba, zkuste to znovu.");
	            }
	        }
	        
	        scanner.close();
	    }
}
