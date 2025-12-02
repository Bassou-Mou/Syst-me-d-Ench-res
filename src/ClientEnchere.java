import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Scanner;

public class ClientEnchere extends UnicastRemoteObject implements Acheteur {
    private String pseudo;
    public ClientEnchere(String pseudo) throws RemoteException {
        super();
        this.pseudo = pseudo;
    }

    @Override
    public void notificationNouveauPrix(double montant, String encherisseur) throws RemoteException {
        System.out.println("\n>>> NOUVEAU PRIX : " + montant + "€ (par " + encherisseur + ")");
        System.out.println("Votre enchere >");
    }

    @Override
    public void venteTerminee(String gagnant) throws RemoteException {
        System.out.println("\n!!! VENTE TERMINEE. Gagnant : " + gagnant + " !!!");
        System.exit(0);
    }

    @Override
    public String getPseudo() throws RemoteException {
        return this.pseudo;
    }
    public static void main(String[] args) {
        try{
            Scanner scanner = new Scanner(System.in);
            System.out.print("Entrez votre pseudo : ");
            String nom = scanner.nextLine();
            ClientEnchere moi = new ClientEnchere(nom);
            Vente serveur = (Vente) Naming.lookup("rmi://localhost/VenteService");
            System.out.println("Vous etes inscrit. Encherissez !");
            serveur.inscription(moi);
            while(true){
                String input = scanner.nextLine();
                try{
                    double montant = Double.parseDouble(input);
                    serveur.encherir(montant, moi);
                }catch(NumberFormatException e){
                    System.out.println("Veuillez entrer un chiffre!");
                }catch(RemoteException e){
                    System.out.println("ERREUR" + e.getMessage());
                }
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
