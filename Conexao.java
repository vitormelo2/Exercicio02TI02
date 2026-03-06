import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {
    public static Connection conectar(){
        Connection conn=null;
        try{
            conn=DriverManager.getConnection("jdbc:postgresql://localhost:5432/teste","postgres","postgres");
        }catch(Exception e){
            e.printStackTrace();
        }
        return conn;
    }
}