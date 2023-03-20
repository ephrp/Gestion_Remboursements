public class Monnaie {

    public int cents;
    private int partieEntiere;
    private int partieDecimale;

    public Monnaie (String montant){
        String tmp = montant.replace("$", "").replace(',','.');
        double montantEnDouble = Double.parseDouble(tmp);

        this.cents = (int) (montantEnDouble * 100);
        this.partieEntiere = cents / 100;
        this.partieDecimale = cents % 100;
    }
    public Monnaie(int cents){
        this.cents = cents;
        this.partieEntiere = cents / 100;
        this.partieDecimale = cents % 100;
    }

    public Monnaie additionner(Monnaie montant){
        return new Monnaie(cents + montant.cents);
    }

    public Monnaie appliquerTaux(int taux){
        return new Monnaie(cents * taux /100);
    }

    @Override
    public String toString(){

        return partieEntiere + "." + String.format("%02d", partieDecimale) + "$";
    }


}
