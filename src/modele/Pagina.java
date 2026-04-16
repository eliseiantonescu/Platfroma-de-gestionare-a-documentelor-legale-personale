package modele;

public class Pagina {
    private Integer numarPagina;
    private String continut;

    public Pagina(Integer numarPagina, String continut) {
        this.numarPagina = numarPagina;
        this.continut = continut;
    }

    public void citesteText() {
        System.out.println("Se proceseaza pe CPU textul de la pagina: " + numarPagina);
        System.out.println("Continut: " + continut);
    }

    public Integer getNumarPagina() { return numarPagina; }
    public void setNumarPagina(Integer numarPagina) { this.numarPagina = numarPagina; }
    public String getContinut() { return continut; }
    public void setContinut(String continut) { this.continut = continut; }
}