import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class ClientEnchere extends UnicastRemoteObject implements Acheteur {

    @Override
    public void notificationNouveauPrix(double montant, String message) throws RemoteException {

    }

    @Override
    public void venteTerminee(String gagnant) throws RemoteException {

    }

    @Override
    public String getPseudo() throws RemoteException {
        return "";
    }
}
