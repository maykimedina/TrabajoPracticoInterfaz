import java.util.ArrayList;

public class Clinica {

    private String nombreClinica;
    private ArrayList<Medicina> listaMedicina;
    private ArrayList<Cliente> listaClientes;
    private ArrayList<Empleado> listaEmpleados;
    private ArrayList<Venta> listaVentas;

    public Clinica(String nombreClinica) {
        this.nombreClinica = nombreClinica;
        this.listaMedicina = new ArrayList<>();
        this.listaClientes = new ArrayList<>();
        this.listaEmpleados = new ArrayList<>();
        this.listaVentas = new ArrayList<>();
    }

    public void registrarCliente(Cliente cliente){
        listaClientes.add(cliente);
    }

    public void registrarEmpleado(Empleado empleado){
        listaEmpleados.add(empleado);
    }

    public void registrarMedicamento(Medicina medicina){
        listaMedicina.add(medicina);
    }

    public void registrarVenta(Venta venta){
        listaVentas.add(venta);
    }
}