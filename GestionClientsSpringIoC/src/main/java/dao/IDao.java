package dao;
import java.util.List;
import model.Client;

public interface IDao {
	public List<Client> search(String keyword);
    void save(Client c);
    List<Client> findAll();
    Client getById(int id);
    void update(Client c);
    void delete(int id);
}
