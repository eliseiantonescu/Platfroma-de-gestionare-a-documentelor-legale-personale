package modele;
import java.util.ArrayList;
import java.util.List;

public class Utilizator {
    private String nume;
    private String cnp;
    private List<Document> documenteGestionate; // Relatie de Asociatie

    public Utilizator(String nume, String cnp) {
        this.nume = nume;
        this.cnp = cnp;
        this.documenteGestionate = new ArrayList<>();
    }

    public void incarcaDocument(Document doc) {
        documenteGestionate.add(doc);
        System.out.println("Utilizatorul " + nume + " a incarcat documentul: " + doc.getTitlu());
    }

    public void stergeDocument(Document doc) {
        documenteGestionate.remove(doc);
        System.out.println("Utilizatorul " + nume + " a sters documentul: " + doc.getTitlu());
    }

    public String getNume() { return nume; }
    public void setNume(String nume) { this.nume = nume; }
    public String getCnp() { return cnp; }
    public void setCnp(String cnp) { this.cnp = cnp; }
    public List<Document> getDocumenteGestionate() { return documenteGestionate; }
}