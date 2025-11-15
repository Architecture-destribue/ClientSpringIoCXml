package dao;
import java.sql.*;
import java.util.*;
import model.Client;
import util.SingletonConnexionDB;

public class ClientDaoImpl implements IDao {
	@Override
	public List<Client> search(String keyword) {
	    List<Client> list = new ArrayList<>();
	    try {
	        PreparedStatement ps = SingletonConnexionDB.getConnection().prepareStatement(
	            "SELECT * FROM client WHERE nom LIKE ? OR prenom LIKE ?"
	        );
	        ps.setString(1, "%" + keyword + "%");
	        ps.setString(2, "%" + keyword + "%");
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            list.add(new Client(rs.getInt("id"), rs.getString("nom"),
	                    rs.getString("prenom"), rs.getInt("age")));
	        }
	    } catch (Exception e){
	        e.printStackTrace();
	    }
	    return list;
	}

    @Override
    public void save(Client c) {
        try {
            PreparedStatement ps = SingletonConnexionDB.getConnection().prepareStatement("INSERT INTO client(nom,prenom,age) VALUES (?,?,?)");
            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setInt(3, c.getAge());
            ps.executeUpdate();
        } catch(Exception e){ e.printStackTrace(); }
    }
    

    @Override
    public List<Client> findAll() {
        List<Client> list = new ArrayList<>();
        try {
            PreparedStatement ps = SingletonConnexionDB.getConnection().prepareStatement("SELECT * FROM client");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                list.add(new Client(rs.getInt("id"), rs.getString("nom"),
                        rs.getString("prenom"), rs.getInt("age")));
            }
        } catch(Exception e){ e.printStackTrace(); }
        return list;
    }

    @Override
    public Client getById(int id) {
        Client c = null;
        try {
            PreparedStatement ps = SingletonConnexionDB.getConnection().prepareStatement("SELECT * FROM client WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                c = new Client(rs.getInt("id"), rs.getString("nom"),
                        rs.getString("prenom"), rs.getInt("age"));
            }
        } catch(Exception e){
            System.out.println("ERREUR INSERT CLIENT : " + e.getMessage());
            e.printStackTrace();
        }

        return c;
    }

    @Override
    public void update(Client c) {
        try {
            PreparedStatement ps = SingletonConnexionDB.getConnection().prepareStatement("UPDATE client SET nom=?, prenom=?, age=? WHERE id=?");
            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setInt(3, c.getAge());
            ps.setInt(4, c.getId());
            ps.executeUpdate();
        } catch(Exception e){ e.printStackTrace(); }
    }

    @Override
    public void delete(int id) {
        try {
            PreparedStatement ps = SingletonConnexionDB.getConnection()
                .prepareStatement("DELETE FROM client WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch(Exception e){ e.printStackTrace(); }
    }
}
