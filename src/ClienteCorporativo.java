public class ClienteCorporativo extends Cliente{
    double costo;
    public ClienteCorporativo(String name, int dni, double costo) {
        super(name, dni);
        this.costo = costo;
    };

    @Override
    public void aplicarDescuento() {
        System.out.println("================================");
        System.out.println("Precio = " + costo);
        System.out.println("Nombre =" + getName());
        System.out.println("DNI =" + getDni());
        System.out.println("ClienteRegular");
        double precioFinal = costo * 0.80;
        System.out.println("Precio = " + precioFinal);

    };
}
