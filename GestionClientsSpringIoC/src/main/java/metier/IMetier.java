package metier;

import java.util.List;
import model.Client;

public interface IMetier {
    void ajouterClient(Client c);
    List<Client> listeClients();
    Client getClient(int id);
    void modifierClient(Client c);
    void supprimerClient(int id);
    public List<Client> rechercherClients(String keyword);

}
