package modele;

public class Testament extends Document { // Relatie de Generalizare
    private String numeBeneficiar;

    public Testament(Integer idDocument, String titlu, String dataIncarcare, int numarPagini, String numeBeneficiar) {
        super(idDocument, titlu, dataIncarcare, numarPagini);
        this.numeBeneficiar = numeBeneficiar;
    }

    public void valideazaNotarial() {
        System.out.println("Testamentul pentru beneficiarul " + numeBeneficiar + " a fost validat in memorie.");
    }

    public String getNumeBeneficiar() { return numeBeneficiar; }
    public void setNumeBeneficiar(String numeBeneficiar) { this.numeBeneficiar = numeBeneficiar; }
}