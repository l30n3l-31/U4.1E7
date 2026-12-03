public abstract class Cliente {
    private String name;
    private int dni;
    public Cliente(String name, int dni){
        this.name = name;
        this.dni = dni;
    }

    public abstract void aplicarDescuento();
    public int getDni(){
       return dni;
    };
    public String getName(){
        return name;
    };

}
