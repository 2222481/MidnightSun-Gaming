package database;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface DBOInsert extends Remote {
    public void insertUser(String username, String email, String password, String role) throws RemoteException;
    public void insertTournament(String name, String game, String maxTeams, String prizePool, String startDate) throws RemoteException;
    public void  insertMatch(String tournamentId, String team1Id, String team2Id) throws RemoteException;


}
