package util;
import java.sql.Connection;
import java.sql.DriverManager;

public class SingletonConnexionDB {
    private static Connection connection;

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/gestion_clients?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                "root",
                ""  
            );
            System.out.println("✅ Connexion Base de Données établie avec succès !");
        } catch(Exception e){
            System.out.println("❌ ERREUR CONNEXION BD : " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {
        return connection;
    }
}
