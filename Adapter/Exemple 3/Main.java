public class Main {
    public static void main(String[] args) {
        System.out.println("=== Test avec Square (implementation directe) ===");
        ISquare carreDirect = new Square();
        Programme progDirect = new Programme(carreDirect);
        progDirect.lancerCalculs(4.0);

        System.out.println("\n=== Test avec RectImpSquare (Adapter vers Rectangle) ===");
        ISquare carreAdapte = new RectImpSquare();
        Programme progAdapte = new Programme(carreAdapte);
        progAdapte.lancerCalculs(5.0);
    }
}