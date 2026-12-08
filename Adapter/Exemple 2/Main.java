public class Main {
    public static void main(String[] args) {
        Stack maPile = new DListImpStack();
        Gestion gestion = new Gestion(maPile);
        gestion.executerOperations();
    }
}