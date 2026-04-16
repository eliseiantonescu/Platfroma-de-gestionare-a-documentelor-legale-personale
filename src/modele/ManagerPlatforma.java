package modele;
import java.util.ArrayList;
import java.util.List;

public class ManagerPlatforma {
    private String conexiuneBazaDate = "none";
    private List<Utilizator> utilizatori;

    public ManagerPlatforma() {
        this.utilizatori = new ArrayList<>();
    }

    public void adaugaUtilizator(Utilizator u) {
        this.utilizatori.add(u);
    }

    public void alocaResurseProcesor() {
        System.out.println("Alocare resurse sistem: OK.");
        System.out.println("Motor executie setat pe: CPU (GPU ignorat).");
        System.out.println("Stare conexiune persistenta: " + conexiuneBazaDate);
    }

    public void valideazaSistem() {
        System.out.println("Platforma validata local. Gata de utilizare pentru " + utilizatori.size() + " utilizatori.");
    }

    public String getConexiuneBazaDate() { return conexiuneBazaDate; }
}