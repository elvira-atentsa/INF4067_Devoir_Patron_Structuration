public class PDF implements Fichier {
    private String nom;
    private String type = "pdf";

    public PDF(String nom) {
        this.nom = nom;
    }

    @Override
    public void decrire() {
        System.out.println("Nom : " + nom + " | Type : " + type);
    }

    @Override
    public void ajouter(ComponentSF element) {
        throw new UnsupportedOperationException("Impossible d'ajouter un element a un fichier PDF.");
    }

    @Override
    public void supprimer(ComponentSF element) {
        throw new UnsupportedOperationException("Impossible de supprimer un element d'un fichier PDF.");
    }

    @Override
    public ComponentSF obtenir(int index) {
        throw new UnsupportedOperationException("Un fichier PDF ne contient pas de sous-elements.");
    }
}