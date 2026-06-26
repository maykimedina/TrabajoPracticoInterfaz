public class Cliente implements Descontable{
    //Atributos
    private String dni;
    private String nombre;
    private boolean tineSeguro;

    //constructor

    public Cliente(String dni, String nombre, boolean tineSeguro) {
        this.dni = dni;
        this.nombre = nombre;
        this.tineSeguro = tineSeguro;
    }
    //Getters

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isTineSeguro() {
        return tineSeguro;
    }


    //Metodo de la Interfaz

    @Override
    public double CalcularDescuento() {

        if(tineSeguro){
            return 25;
        }

        return 0;
    }
}
