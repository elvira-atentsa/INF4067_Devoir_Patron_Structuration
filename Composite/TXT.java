public class TXT implements Fichier {
    private String nom;
    private String type = "txt";

    public TXT(String nom) {
        this.nom = nom;
    }

    @Override
    public void decrire() {
        System.out.println("Nom : " + nom + " | Type : " + type);
    }

    @Override
    public void ajouter(ComponentSF element) {
        throw new UnsupportedOperationException("Impossible d'ajouter un element a un fichier TXT.");
    }

    @Override
    public void supprimer(ComponentSF element) {
        throw new UnsupportedOperationException("Impossible de supprimer un element d'un fichier TXT.");
    }

    @Override
    public ComponentSF obtenir(int index) {
        throw new UnsupportedOperationException("Un fichier TXT ne contient pas de sous-elements.");
    }
}