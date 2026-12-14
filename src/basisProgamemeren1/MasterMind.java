package basisProgamemeren1;

import java.util.Scanner;


public class MasterMind {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RandomizerCodeMasterMind randomizer = new RandomizerCodeMasterMind();
		String[] checkPinnen = { "Zwart", "Wit","Leeg" };
		String[] rijVakken = new String[4];
		String[] rijcheckVaken = new String[4];
		String[] pinKleuren = { "Rood", "Groen", "Geel", "Paars", "Blauw", "Oranje" };
		String[] codeMakerCode = randomizer.Randomizer(pinKleuren);
		Scanner sc = new Scanner(System.in);
		int winaar = 0;
		for (int loop = 1; loop <= 10; loop++) {
            System.out.print("Kies uit de kleuren Rood, Groen, Geel, Paars, Blauw en Orangje.\n");			
			for(int i = 0; i < 4 ; i++) {
				System.out.print("Voer Pin " + (i + 1));
				rijVakken[i] = sc.next();
			}
			for(int i = 0; i < 4 ; i++) {
			if (rijVakken[i].equalsIgnoreCase(codeMakerCode[0])) {
				rijcheckVaken[i] = checkPinnen[0];
			} else if (rijVakken[i].equalsIgnoreCase(codeMakerCode[1]) || rijVakken[0].equalsIgnoreCase(codeMakerCode[2])
					|| rijVakken[i].equalsIgnoreCase(codeMakerCode[3])) {
				rijcheckVaken[i] = checkPinnen[1];
			} else {
				rijcheckVaken[i] =  checkPinnen[2];
			}
			}

			System.out.println("antwoord:");
			System.out.println(rijcheckVaken[0] + " " + rijcheckVaken[1] + " " + rijcheckVaken[2] + " " + rijcheckVaken[3]);

			if (rijcheckVaken[0].equalsIgnoreCase(checkPinnen[0]) && rijcheckVaken[1].equalsIgnoreCase(checkPinnen[0]) && rijcheckVaken[2].equalsIgnoreCase(checkPinnen[0])
					&& rijcheckVaken[3].equalsIgnoreCase(checkPinnen[0])) {
				winaar = 5;

				System.out.println("Je hebt gewonnen!");
				loop = 11;
			}
			
		
			} 	if (winaar != 5) {

				System.out.println("Je hebt verloren");
		}

	}

}
