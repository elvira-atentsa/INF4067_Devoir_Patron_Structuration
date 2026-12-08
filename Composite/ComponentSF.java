public interface ComponentSF {
    void decrire();
    void ajouter(ComponentSF element);
    void supprimer(ComponentSF element);
    ComponentSF obtenir(int index);
}