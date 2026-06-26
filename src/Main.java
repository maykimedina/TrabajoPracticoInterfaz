public static void main(String[] args) {

    Medicina medicina1 =
            new Medicina("1322fsdf",
                    "Paracetamol",
                    34.5,
                    5,
                    true);

    Cliente cliente1 =
            new Cliente("3213214",
                    "Juanito",
                    true);

    Empleado empleado1 =
            new Empleado("1234",
                    "Mario Perez Torres",
                    3500,
                    "Cajero");

    Clinica clinica1 =
            new Clinica("Clinica & Farmacia San Jeronimo");

    clinica1.registrarCliente(cliente1);
    clinica1.registrarEmpleado(empleado1);
    clinica1.registrarMedicamento(medicina1);

    Venta venta1 =
            new Venta(medicina1, cliente1, 2);

    clinica1.registrarVenta(venta1);

    System.out.println("----- FACTURA -----");
    System.out.println("Clinica & Farmacia San Jeronimo");

    venta1.calcularTotal();
}