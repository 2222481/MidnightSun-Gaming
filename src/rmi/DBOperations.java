package rmi;

import database.DBODelete;
import database.DBOInsert;
import database.DBOSelect;
import database.DBOUpdate;
import java.rmi.Remote;

public interface DBOperations extends DBOInsert, DBOSelect, DBOUpdate, DBODelete, Remote{
    
}
