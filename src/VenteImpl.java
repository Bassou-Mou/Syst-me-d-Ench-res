import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class VenteImpl extends UnicastRemoteObject implements Vente {
    private double prixActuel ;
    private String dernierEncherreur;
    private List<Acheteur> acheteurs;


    public VenteImpl() throws RemoteException {
        super();
        this.prixActuel = 0.0;
        this.dernierEncherreur = "Personne";
        this.acheteurs = new ArrayList<Acheteur>();
    }

    @Override
    public synchronized void encherir(double montant, Acheteur a) throws RemoteException {
        String pseudo = a.getPseudo();
        System.out.println("Offre recue de " + pseudo + " : " + montant);
        if (montant > prixActuel) {
            this.prixActuel = montant;
            this.dernierEncherreur = pseudo;
            notifierToutLeMonde();
        }else{
            System.out.println("-> Offre rejetee (trop basse).");
            throw new RemoteException("Offre invalide ! Le prix actuel est de " + prixActuel);
        }
    }

    private void notifierToutLeMonde() {
        List<Acheteur> copieList = new ArrayList<>(acheteurs);
        for (Acheteur acheteur : copieList) {
            try{
                acheteur.notificationNouveauPrix(prixActuel,dernierEncherreur);
            } catch (RemoteException e) {
                acheteurs.remove(acheteur);
            }
        }
    }

    @Override
    public void inscription(Acheteur a) throws RemoteException {
        acheteurs.add(a);
        System.out.println("Nouvel acheteur inscrit : " + a.getPseudo());
        a.notificationNouveauPrix(prixActuel, dernierEncherreur);
    }
    public static void main(String[] args) {
        try{
            LocateRegistry.createRegistry(1099);
            Naming.rebind("VenteService", new VenteImpl());
            System.out.println("Salle des ventes ouverte. Mise à prix : 0.0€");
        } catch (Exception e) {
            e.printStackTrace();        }
    }
}
