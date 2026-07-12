package rmi;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServerMain {
    
    public static void main(String[] args) {
        try {
           
            DBOperationsImpl dbImpl = new DBOperationsImpl();
            
 
            Registry registry = LocateRegistry.createRegistry(1099);
            
            
            registry.rebind("Gaming Server", dbImpl);
            
            System.out.println("Server is available ...");
            
        } catch (RemoteException re) {
            System.out.println(re.getMessage());
        }
    }
}
