import java.util.ArrayList;

public class Eskuvo extends Esemeny{

    public Eskuvo(String ugyfel, int resztvevok, int koltsegvetes, int ar) {
        super(ugyfel, resztvevok, koltsegvetes, ar);
    }

    private ArrayList<Integer> koltsegek;

    private void fejenkentiKoltseg(){
        int dekoracio = 5000;
        int felszolgalas = 1000;

        koltsegek.add(dekoracio+felszolgalas);
    }
}