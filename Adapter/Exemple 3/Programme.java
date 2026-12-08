public class Programme {
    private final ISquare carre;

    public Programme(ISquare carre) {
        this.carre = carre;
    }

    public void lancerCalculs(double cote) {
        carre.setSide(cote);
        System.out.println("Périmètre : " + carre.perimeter());
        System.out.println("Aire : " + carre.area());
    }

    public static void main(String[] args) {
        ISquare adapte = new RectImpSquare();
        Programme prog = new Programme(adapte);
        prog.lancerCalculs(5.0);
    }
}