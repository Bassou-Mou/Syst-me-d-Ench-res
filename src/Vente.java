import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Vente extends Remote {
    public void encherir(double montant, Acheteur a) throws RemoteException;
    public void inscription(Acheteur a) throws RemoteException;
}
