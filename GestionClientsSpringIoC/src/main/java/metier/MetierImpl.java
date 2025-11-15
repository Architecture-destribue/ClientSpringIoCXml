package metier;

import java.util.List;
import dao.IDao;
import model.Client;

public class MetierImpl implements IMetier {

    private IDao dao; 

    public void setDao(IDao dao) {
        this.dao = dao;
    }

    @Override
    public List<Client> rechercherClients(String keyword) {
        return dao.search(keyword);
    }

    @Override
    public void ajouterClient(Client c) {
        dao.save(c);
    }

    @Override
    public List<Client> listeClients() {
        return dao.findAll();
    }

    @Override
    public Client getClient(int id) {
        return dao.getById(id);
    }

    @Override
    public void modifierClient(Client c) {
        dao.update(c);
    }

    @Override
    public void supprimerClient(int id) {
        dao.delete(id);
    }
}
