import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Acheteur extends Remote {
    public void notificationNouveauPrix(double montant, String encherisseur) throws RemoteException;
    public void venteTerminee(String gagnant) throws RemoteException;
    String getPseudo() throws RemoteException;
}
