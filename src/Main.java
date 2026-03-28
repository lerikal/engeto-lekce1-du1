import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        ProdejceBiomrkve prodejce1, prodejce2;
        prodejce1 = new ProdejceBiomrkve();
        prodejce2 = new ProdejceBiomrkve();

        prodejce1.setJmenoProdejce("Petr Novak");
        prodejce1.setDatumNarozeni(LocalDate.of(1990, 4, 4));

        prodejce2.setJmenoProdejce("Jan Cerny");
        prodejce2.setDatumNarozeni(LocalDate.of(1990, 12, 31));

        System.out.println(prodejce1.getJmenoProdejce());
        System.out.println(prodejce2.getJmenoProdejce());
    }
}
