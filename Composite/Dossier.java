import java.util.ArrayList;
import java.util.List;

public class Dossier implements ComponentSF {
    private String nom;
    private String type = "dossier";
    private List<ComponentSF> elements = new ArrayList<>();

    public Dossier(String nom) {
        this.nom = nom;
    }

    @Override
    public void decrire() {
        System.out.println("Nom : " + nom + " | Type : " + type);
        for (ComponentSF element : elements) {
            element.decrire();
        }
    }

    @Override
    public void ajouter(ComponentSF element) {
        elements.add(element);
    }

    @Override
    public void supprimer(ComponentSF element) {
        elements.remove(element);
    }

    @Override
    public ComponentSF obtenir(int index) {
        return elements.get(index);
    }
}