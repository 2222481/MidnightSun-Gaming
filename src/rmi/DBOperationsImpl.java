package rmi;

import database.*;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.*;



public class DBOperationsImpl extends UnicastRemoteObject implements DBOperations {

    Connection con;
    public DBOperationsImpl() throws RemoteException {
        
       database.DBConnection db = new database.DBConnection();
        Connection con = db.getConnection();
    }
   
    
   
    @Override
    public void insertUser(String username, String email, String password, String role) throws RemoteException {
         
        try { 
           
             
        String query = "INSERT INTO users (usedrname, email, password, role) VALUES (?, ? ,? , ?)";
        PreparedStatement  pst = con.prepareStatement(query);
        pst.setString(1, username);
        pst.setString(2, email);
        pst.setString(3, password);
        pst.setString(4, role);
        
        int rowsAffected = pst.executeUpdate();
        System.out.println("User insert successful" +rowsAffected);
        con.close();
    } catch (SQLException sqlee) {
        System.out.println("User insert failed");
       
    }  
    }
    

    @Override
    public void insertTournament(String name, String game, String maxTeams, String prizePool, String startDate) throws RemoteException {
       
     
        
        try{
            String query = "INSERT INTO tournaments(name, game, max_teams, prize_pool, start_date) VALUES (?, ?, CAST(? AS INT), CAST(? AS NUMERIC), CAST(? AS DATE))";
            PreparedStatement pst = con.prepareStatement(query);
           
            pst.setString(1, name);
            pst.setString(2, game);
            pst.setString(3, maxTeams);
            pst.setString(4, prizePool);
            pst.setString(5, startDate);
            
            int rowsAffected = pst.executeUpdate();
            System.out.println("Insert successful!" +rowsAffected);
            con.close();
        } catch(SQLException sqlee) {
            System.out.println("Insert Failed");
        }
    }

    @Override
    public void insertMatch(String tournamentId, String team1Id, String team2Id) throws RemoteException {
        try{
            String query = "INSERT INTO matches(tournamentId, team1_id, team2_id) VALUES (CAST(? AS INT), CAST(? AS INT), CAST(? AS INT))";
            PreparedStatement pst = con.prepareStatement(query);
           
            pst.setString(1, tournamentId);
            pst.setString(2, team1Id);
            pst.setString(3, team2Id);
            
            
            int rowsAffected = pst.executeUpdate();
            System.out.println("Successful!" +rowsAffected);
        } catch(SQLException sqlee) {
            System.out.println("Failed");
    }
    }

    @Override
    public void selectAllTournamentIdOperation(String tournamentId) throws RemoteException {
        try{
            String query = "SELECT * FROM tournaments WHERE tournament_id = CAST(? AS INT)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, tournamentId);
            
            ResultSet rs = pst.executeQuery();
             while (rs.next()){
            System.out.println("Tournament Found " +rs.getString("name"));
        }
        } catch(SQLException sqlee) {
            System.out.println("Search failed" +sqlee.getMessage());
    }
     

    }

    @Override
    public void selectUserOperation(String username) throws RemoteException {
         try{
            String query = "Select usedrname, password, role FROM users WHERE usedrname = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, username);
            
            ResultSet rs = pst.executeQuery();
            if(rs.next()) {
                System.out.println("User found -> Username: " +rs.getString("usedrname") + " Role: "+rs.getString("role"));
            }
        } catch(SQLException sqlee) {
            System.out.println("User execution failed");
        }
    }

    @Override
    public String verifyLogin(String username, String password) throws RemoteException {
        try {
        String query = "SELECT role FROM users WHERE usedrname = ? AND password = ?";
        PreparedStatement pst = con.prepareStatement(query);
        pst.setString(1, username);
        pst.setString(2, password);
        
        ResultSet rs = pst.executeQuery();
        if(rs.next()) {
            String role = rs.getString("role");
            System.out.println("User found " +username+ "Role: "+role);
            return role;
        }
        con.close();
    }catch (SQLException sqlee) {
        System.out.println("Login Verification Failed"+sqlee.getMessage());
    }
    return null;
    }

    @Override
    public void updateMatchScoreOperation(String matchId, String score, String status) throws RemoteException {
        try{
            String query = "UPDATE matches SET score = ?, status = ? WHERE match_id = CAST(? INT)";
            PreparedStatement pst = con.prepareStatement(query);
           
            pst.setString(1, score);
            pst.setString(2, status);
            pst.setString(3, matchId);
           
            int rowsAffected = pst.executeUpdate();
            System.out.println("Update successful!" +rowsAffected);
        } catch(SQLException sqlee) {
            System.out.println("Update Failed");
    }
    }

    @Override
    public void deleteUser(String username) throws RemoteException {
        try {
            PreparedStatement pst = con.prepareStatement("DELETE FROM users WHERE usedrname = ?");
            pst.setString(1, username);
            int rowsAffected = pst.executeUpdate();
            System.out.println("User delete successful" + rowsAffected);
        } catch (SQLException sqlee) {
            System.out.println("User delete failed: " + sqlee.getMessage());
        }
         
       
    }

    @Override
    public void deleteTournament(int tournamentId) throws RemoteException {
        try {
            PreparedStatement pst = con.prepareStatement("DELETE FROM tournaments WHERE tournament_id = ?");
            pst.setInt(1, tournamentId);
            int rowsAffected = pst.executeUpdate();
            System.out.println("Tournament delete successful " + rowsAffected);
        } catch (SQLException sqlee) {
            System.out.println("Tournament delete failed: " + sqlee.getMessage());
        }
    }

    @Override
    public void deleteMatch(int matchId) throws RemoteException {
   try {
            PreparedStatement pst = con.prepareStatement("DELETE FROM matches WHERE match_id = ?");
            pst.setInt(1, matchId);
            int rowsAffected = pst.executeUpdate();
            System.out.println("Match delete successful" + rowsAffected);
        } catch (SQLException sqlee) {
            System.out.println("Match delete failed: " + sqlee.getMessage());
        }
    }
    }
