public class Esemeny {
    private String ugyfel;
    private int resztvevok;
    private int koltsegvetes;
    private int profit;
    private int ar;

    public Esemeny(String ugyfel, int resztvevok, int koltsegvetes, int ar) {
        this.setUgyfel(ugyfel);
        this.setResztvevok(resztvevok);
        this.setKoltsegvetes(koltsegvetes);
        this.setAr(ar);
        this.setProfit(this.profitszamol());
    }

    public String getUgyfel() {
        return ugyfel;
    }

    public int getAr() {
        return ar;
    }

    public void setAr(int ar) {
        this.ar = ar;
    }

    public void setUgyfel(String ugyfel) {
        this.ugyfel = ugyfel;
    }

    public int getProfit() {
        return profit;
    }

    public void setProfit(int profit) {
        this.profit = profit;
    }

    public int getKoltsegvetes() {
        return koltsegvetes;
    }

    public void setKoltsegvetes(int koltsegvetes) {
        this.koltsegvetes = koltsegvetes;
    }

    public int getResztvevok() {
        return resztvevok;
    }

    public void setResztvevok(int resztvevok) {
        this.resztvevok = resztvevok;
    }

    @Override
    public String toString() {
        return "Esemeny{" +
                "ugyfel='" + ugyfel + '\'' +
                ", resztvevok=" + resztvevok +
                ", koltsegvetes=" + koltsegvetes +
                ", profit=" + profit +
                '}';
    }


    public int profitszamol(){
        return (getResztvevok()*getAr())-getKoltsegvetes();
    }
}
