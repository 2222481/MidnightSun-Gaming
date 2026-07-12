package database;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface DBODelete extends Remote{
    public void deleteUser(String username) throws RemoteException;
    public void deleteTournament(int tournamentId) throws RemoteException;
    public void deleteMatch(int matchId) throws RemoteException;
}
