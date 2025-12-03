import java.util.ArrayList;
import java.util.List;

public class Historial {
    private List<Conversion> listaConversiones;

    public Historial() {
        this.listaConversiones = new ArrayList<>();
    }

    public void agregarConversion(Conversion conversion) {
        this.listaConversiones.add(conversion);
    }

    public List<Conversion> getConversiones() {
        return this.listaConversiones;
    }
}
