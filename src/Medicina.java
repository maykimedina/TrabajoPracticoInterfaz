public class Medicina implements Descontable{
    //Atributos
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;
    private boolean esGenerico;


    //getters
    public double getPrecio() {
        return precio;
    }

    public String getNombre() {
        return nombre;
    }


    //Constructor

    public Medicina(String codigo, String nombre, double precio, int stock, boolean esGenerico) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.esGenerico = esGenerico;
    }


    //Metodo de la Interfaz

    @Override
    public double CalcularDescuento() {

        if(esGenerico){
            return precio * 0.10;
        }

        return 0;
    }
}
