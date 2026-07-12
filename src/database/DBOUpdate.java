package database;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface DBOUpdate extends Remote{
    
   public void updateMatchScoreOperation(String matchId, String score, String status) throws RemoteException;
    
}
