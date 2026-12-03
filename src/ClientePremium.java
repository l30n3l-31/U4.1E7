public class ClientePremium extends Cliente{
    double costo;
    public ClientePremium(String name, int dni, double costo) {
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
        double precioFinal = costo * 0.90;
        System.out.println("Precio = " + precioFinal);

    };
}
