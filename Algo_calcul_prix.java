import java.util.Scanner;

public class Algo_calcul_prix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String nom;
		float TTC,HT;
		Scanner masaisie = new Scanner(System.in);
		
		System.out.println("Veuillez entrer votre nom");
		nom = masaisie.nextLine();
		System.out.println("Veuillez indiquer le montant hors taxe");
		HT = masaisie.nextFloat();
		
		if (HT>=100)
		{
			TTC = (float) (HT * 1.05);
			System.out.println("Madame, Monsieur "+nom+" : le montant TTC est de "+TTC+"€");
		}
		else
		{
			TTC = (float) (HT * 1.10);
			System.out.println("Madame, Monsieur "+nom+" : le montant TTC est de "+TTC+"€");
		}
	}

}
