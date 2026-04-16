package modele;
import java.util.ArrayList;
import java.util.List;

public class Document {
    private Integer idDocument;
    private String titlu;
    private String dataIncarcare;
    private List<Pagina> pagini;

    public Document(Integer idDocument, String titlu, String dataIncarcare, int numarPagini) {
        this.idDocument = idDocument;
        this.titlu = titlu;
        this.dataIncarcare = dataIncarcare;
        this.pagini = new ArrayList<>();
        for(int i = 1; i <= numarPagini; i++) {
            this.pagini.add(new Pagina(i, "Continut implicit generat pe CPU pentru pagina " + i));
        }
    }

    public void afiseazaDetalii() {
        System.out.println("Document: " + titlu + " | Incarcat la: " + dataIncarcare);
    }

    public Integer getIdDocument() { return idDocument; }
    public void setIdDocument(Integer idDocument) { this.idDocument = idDocument; }
    public String getTitlu() { return titlu; }
    public void setTitlu(String titlu) { this.titlu = titlu; }
    public String getDataIncarcare() { return dataIncarcare; }
    public void setDataIncarcare(String dataIncarcare) { this.dataIncarcare = dataIncarcare; }
    public List<Pagina> getPagini() { return pagini; }
}