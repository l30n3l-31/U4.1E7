import java.util.List;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        List<Cliente> clientes = new ArrayList<>();
        clientes.add(new ClienteRegular("Jorge",235316343, 2334.45));
        clientes.add(new ClienteCorporativo("Leito",3245252, 3422.00));
        clientes.add(new ClientePremium("Ramon", 2343757, 52222.22));

        Tarifa f = new Tarifa();
        f.cobrar(clientes);

    };
}
