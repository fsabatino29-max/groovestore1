package model.sql;
import java.sql.Connection;
import java.sql.DriverManager;


public class Connessione {
	
	
	
	public Connessione() {
	
	}

	public Connection connessione(){
		Connection con = null;
      try{

          String url = "jdbc:mysql://127.0.0.1:3306/groovestore";
          String username = "root";
          String password = "localhost00";

          con = DriverManager.getConnection(url, username, password);

      }
      catch(Exception e){
         System.out.println("Connessione Fallita \n");   
		 System.out.println(e);
      }
      return con;
	}

}
