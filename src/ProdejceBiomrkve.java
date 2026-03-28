import java.time.LocalDate;

public class ProdejceBiomrkve {
    private String jmenoProdejce;
    private LocalDate datumNarozeni;
    private int pocetSmluv;
    private double prodanoTunMrkve;
    private boolean jeSenior;

    public String getJmenoProdejce() {
        return jmenoProdejce;
    }

    public void setJmenoProdejce(String jmenoProdejce) {
        this.jmenoProdejce = jmenoProdejce;
    }

    public LocalDate getDatumNarozeni() {
        return datumNarozeni;
    }

    public void setDatumNarozeni(LocalDate datumNarozeni) {
        this.datumNarozeni = datumNarozeni;
    }
}
