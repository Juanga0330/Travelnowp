import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Main {

    private static Scanner sc = new Scanner(System.in);
    private static List<Cliente> clientes = new ArrayList<>();
    private static List<PaqueteDeViaje> paquetes = new ArrayList<>();
    private static List<Reserva> reservas = new ArrayList<>();
    private static final String ARCHIVO_PAQUETES = "paquetes.csv";

    public static void main(String[] args) {
        cargarPaquetesDesdeCSV();
        int opcion;
        do {
            mostrarMenu();
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    registrarCliente();
                    break;
                case 2:
                    crearReserva();
                    break;
                case 3:
                    mostrarPaquetes();
                    break;
                case 4:
                    mostrarReservas();
                    break;
                case 5:
                    procesarPago();
                    break;
                case 6:
                    agregarPaquete();
                    break;
                case 7:
                    guardarPaquetesEnCSV();
                    break;
                case 0:
                    guardarPaquetesEnCSV();
                    System.out.println("¡Gracias por usar el sistema!");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n=== SISTEMA DE RESERVAS DE VIAJES ===");
        System.out.println("1. Registrar Cliente");
        System.out.println("2. Crear Reserva");
        System.out.println("3. Mostrar Paquetes");
        System.out.println("4. Mostrar Reservas");
        System.out.println("5. Procesar Pago");
        System.out.println("6. Agregar Paquete");
        System.out.println("7. Guardar Paquetes en CSV");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void cargarPaquetesDesdeCSV() {
        try {
            List<String> lineas = Files.readAllLines(Paths.get(ARCHIVO_PAQUETES));
            boolean primeraLinea = true;
            for (String linea : lineas) {
                if (primeraLinea && linea.toLowerCase().contains("id")) {
                    primeraLinea = false;
                    continue;
                }
                String[] datos = linea.split(",");
                if (datos.length >= 4) {
                    int id = Integer.parseInt(datos[0].trim());
                    String destino = datos[1].trim();
                    double precio = Double.parseDouble(datos[2].trim());
                    int cantidad = Integer.parseInt(datos[3].trim());
                    PaqueteDeViaje paquete = new PaqueteDeViaje(id, destino, precio, cantidad);
                    paquetes.add(paquete);
                }
            }
            System.out.println("Paquetes cargados desde CSV: " + paquetes.size());
        } catch (Exception e) {
            System.out.println("Error al cargar paquetes desde CSV: " + e.getMessage());
        }
    }

    private static void guardarPaquetesEnCSV() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ARCHIVO_PAQUETES))) {
            writer.println("id,destino,precioBase,cantidadDisponible");
            for (PaqueteDeViaje paquete : paquetes) {
                writer.println(paquete.getIdPaquete() + "," +
                              paquete.getDestino() + "," +
                              paquete.getPrecioBase() + "," +
                              paquete.getCantidadDisponible());
            }
            System.out.println("Paquetes guardados en CSV exitosamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar paquetes en CSV: " + e.getMessage());
        }
    }

    private static void agregarPaquete() {
        System.out.println("ID del paquete: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Destino: ");
        String destino = sc.nextLine();
        System.out.println("Precio base: ");
        double precio = sc.nextDouble();
        System.out.println("Cantidad disponible: ");
        int cantidad = sc.nextInt();
        sc.nextLine();
        PaqueteDeViaje paquete = new PaqueteDeViaje(id, destino, precio, cantidad);
        paquetes.add(paquete);
        System.out.println("Paquete agregado exitosamente!");
    }

    private static void registrarCliente() {
        System.out.println("ID del cliente: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("Nombre: ");
        String nombre = sc.nextLine();
        System.out.println("Correo: ");
        String correo = sc.nextLine();
        System.out.println("Teléfono: ");
        String telefono = sc.nextLine();
        Cliente cliente = new Cliente(id, nombre, correo, telefono);
        clientes.add(cliente);
        System.out.println("Cliente registrado exitosamente!");
    }

    private static void crearReserva() {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        System.out.println("Clientes disponibles:");
        for (Cliente cliente : clientes) {
            System.out.println("ID: " + cliente.getId() + " - " + cliente.getNombre());
        }
        System.out.print("ID del cliente: ");
        int clienteId = sc.nextInt();
        sc.nextLine();
        Cliente clienteSeleccionado = null;
        for (Cliente cliente : clientes) {
            if (cliente.getId() == clienteId) {
                clienteSeleccionado = cliente;
                break;
            }
        }
        if (clienteSeleccionado == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }
        System.out.print("ID de la reserva: ");
        int idReserva = sc.nextInt();
        sc.nextLine();
        System.out.print("Fecha de reserva (dd/mm/yyyy): ");
        String fechaReserva = sc.nextLine();
        System.out.print("Fecha de viaje (dd/mm/yyyy): ");
        String fechaViaje = sc.nextLine();
        Reserva reserva = new Reserva(idReserva, fechaReserva, fechaViaje);
        reservas.add(reserva);
        clienteSeleccionado.registrarReserva();
        mostrarPaquetes();
        System.out.print("ID del paquete a agregar: ");
        int paqueteId = sc.nextInt();
        for (PaqueteDeViaje paquete : paquetes) {
            if (paquete.getIdPaquete() == paqueteId) {
                reserva.agregarPaquete(paquete);
                paquete.descontarDisponibilidad();
                break;
            }
        }
        reserva.calcularCosto();
        System.out.println("Reserva creada exitosamente!");
        procesarPagoInmediato(reserva);
    }

    private static void mostrarPaquetes() {
        System.out.println("\n=== PAQUETES DISPONIBLES ===");
        for (PaqueteDeViaje paquete : paquetes) {
            paquete.mostrarPaquete();
            System.out.println("-------------------");
        }
    }

    private static void mostrarReservas() {
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas registradas.");
            return;
        }
        System.out.println("\n=== RESERVAS REGISTRADAS ===");
        for (Reserva reserva : reservas) {
            reserva.mostrarReserva();
            System.out.println("-------------------");
        }
    }

    private static void procesarPago() {
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas para procesar pago.");
            return;
        }
        System.out.println("Reservas disponibles:");
        for (Reserva reserva : reservas) {
            System.out.println("ID: " + reserva.getIdReserva() + " - Costo: $" + reserva.getCostoTotal());
        }
        System.out.print("ID de la reserva: ");
        int reservaId = sc.nextInt();
        sc.nextLine();
        Reserva reservaSeleccionada = null;
        for (Reserva reserva : reservas) {
            if (reserva.getIdReserva() == reservaId) {
                reservaSeleccionada = reserva;
                break;
            }
        }
        if (reservaSeleccionada == null) {
            System.out.println("Reserva no encontrada.");
            return;
        }
        procesarPagoInmediato(reservaSeleccionada);
    }

    private static void procesarPagoInmediato(Reserva reserva) {
        System.out.println("Procesando pago para la reserva ID: " + reserva.getIdReserva() + " - Total: $" + reserva.getCostoTotal());
        System.out.println("Métodos de pago:");
        System.out.println("1. Tarjeta de Crédito");
        System.out.println("2. Transferencia Bancaria");
        System.out.print("Seleccione método: ");
        int metodoPago = sc.nextInt();
        System.out.print("Monto a pagar: $");
        double monto = sc.nextDouble();
        int idPago = (int)(Math.random() * 10000) + 1;
        if (metodoPago == 1) {
            Tarjeta tarjeta = new Tarjeta(idPago, monto);
            tarjeta.procesarPago();
        } else if (metodoPago == 2) {
            TransferenciaEnBanco transferencia = new TransferenciaEnBanco(idPago, monto);
            transferencia.procesarPago();
        } else {
            System.out.println("Método de pago no válido.");
        }
    }
}