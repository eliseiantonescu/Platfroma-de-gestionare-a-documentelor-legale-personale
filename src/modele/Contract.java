package modele;

public class Contract extends Document {
    private String partiImplicate;

    public Contract(Integer idDocument, String titlu, String dataIncarcare, int numarPagini, String partiImplicate) {
        super(idDocument, titlu, dataIncarcare, numarPagini);
        this.partiImplicate = partiImplicate;
    }

    public void semneazaDigital() {
        System.out.println("Se aplica semnatura digitala (Procesare CPU) pentru partile: " + partiImplicate);
    }

    public String getPartiImplicate() { return partiImplicate; }
    public void setPartiImplicate(String partiImplicate) { this.partiImplicate = partiImplicate; }
}