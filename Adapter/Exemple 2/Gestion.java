public class Gestion {
    private Stack pile;

    public Gestion(Stack pile) {
        this.pile = pile;
    }

    public void executerOperations() {
        pile.push("Element 1");
        pile.push("Element 2");
        pile.push("Element 3");

        System.out.println("Sommet actuel (top) : " + pile.top());
        System.out.println("Element depile (pop) : " + pile.pop());
        System.out.println("Nouveau sommet (top) : " + pile.top());
    }
}