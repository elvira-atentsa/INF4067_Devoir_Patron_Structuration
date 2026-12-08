public class Main {
    public static void main(String[] args) {
        ComponentSF f1 = new TXT("notes.txt");
        ComponentSF f2 = new PDF("cours.pdf");
        ComponentSF f3 = new TXT("todo.txt");

        ComponentSF sousDossier = new Dossier("Exercices");
        sousDossier.ajouter(f1);
        sousDossier.ajouter(f3);

        ComponentSF racine = new Dossier("Projet");
        racine.ajouter(f2);
        racine.ajouter(sousDossier);

        racine.decrire();
    }
}