package database;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface DBOSelect extends Remote {
     public void selectAllTournamentIdOperation(String tournamentId) throws RemoteException;
     public void selectUserOperation(String username) throws RemoteException;
     String verifyLogin(String username, String password) throws RemoteException;
}
