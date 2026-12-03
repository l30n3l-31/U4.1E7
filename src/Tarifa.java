import java.util.List;
import java.util.ArrayList;
public class Tarifa {
    public Tarifa() {};
    public void cobrar(List<Cliente> clientes){
        for(Cliente c : clientes){
            c.aplicarDescuento();
        }
    };
}
