
package exp7_s7_konny_lagos;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Exp7_S7_Konny_Lagos {

    
    // Variables Estaticas
    
    private static double totalIncome = 0.0;      
    private static int totalTicketsSold = 0;       
    private static double totalDiscountGiven = 0.0; 
    private static int saleCounter = 0;            

    
    // Variables de Instancia 
   
    private String nombreTeatro;                  
    private int capacidadSala;                    
    private int entradasDisponibles;             
    private ArrayList<TicketSale> ventas;        

    private String[] ubicaciones = {"VIP", "Platea", "Balcon"}; 
    private int[] preciosBase = {30000, 20000, 12000};          

    private Scanner sc;                           

    public Exp7_S7_Konny_Lagos(String nombre, int capacidad) {
        this.nombreTeatro = nombre;
        this.capacidadSala = capacidad;
        this.entradasDisponibles = capacidad;
        this.ventas = new ArrayList<>();
        this.sc = new Scanner(System.in).useLocale(Locale.US);
    }

    public static void main(String[] args) {
        // Variables Locales
        String teatro = "Teatro Moro";  
        int capacidad = 100;            
        int opcion;                     
        Exp7_S7_Konny_Lagos app = new Exp7_S7_Konny_Lagos(teatro, capacidad); 
        app.start();
    }

    public void start() {
        int opcion = 0; 
        do {
            mostrarMenu();
            opcion = leerEntero("Elija una opcion (1-5): ");
            switch (opcion) {
                case 1:
                    venderEntradas();
                    break;
                case 2:
                    mostrarResumenVentas();
                    break;
                case 3:
                    mostrarBoletas();
                    break;
                case 4:
                    mostrarIngresosTotales();
                    break;
                case 5:
                    System.out.println("\nGracias por su compra. Que disfrute la funcion!");
                    break;
                default:
                    System.out.println("Opcion invalida. Intente nuevamente.");
            }
            System.out.println();
        } while (opcion != 5);
    }

    private void mostrarMenu() {
        System.out.println("========================================");
        System.out.println("  Bienvenido a " + nombreTeatro);
        System.out.println("  Entradas disponibles: " + entradasDisponibles + " / " + capacidadSala);
        System.out.println("========================================");
        System.out.println("1. Venta de entradas");
        System.out.println("2. Resumen de ventas");
        System.out.println("3. Mostrar boletas");
        System.out.println("4. Calcular ingresos totales");
        System.out.println("5. Salir");
    }

    private void venderEntradas() {
        System.out.println("\n--- VENTA DE ENTRADAS ---");

        // Variables Locales
        int ubicacionSeleccionada;
        int cantidad;
        int tipoComprador;
        double descuentoPorcentaje = 0.0;

        for (int i = 0; i < ubicaciones.length; i++) {
           
            System.out.println((i + 1) + ") " + ubicaciones[i] + ": $" + preciosBase[i]);
        }

        ubicacionSeleccionada = leerEntero("Seleccione la ubicacion (1-" + ubicaciones.length + "): ");
        if (ubicacionSeleccionada < 1 || ubicacionSeleccionada > ubicaciones.length) {
            System.out.println("Ubicacion invalida. Operacion cancelada.");
            return;
        }

        cantidad = leerEntero("Cuantas entradas desea comprar?: ");
        if (cantidad <= 0) {
            System.out.println("Cantidad invalida. Operacion cancelada.");
            return;
        }

        if (cantidad > entradasDisponibles) {
            System.out.println("Lo sentimos, no hay suficientes entradas disponibles.");
            return;
        }

        System.out.println("Tipo de comprador:");
        System.out.println("1) Estudiante (10% descuento)");
        System.out.println("2) Tercera edad (15% descuento)");
        System.out.println("3) Normal");
        tipoComprador = leerEntero("Elija una opcion (1-3): ");

        if (tipoComprador == 1) {
            descuentoPorcentaje = 0.10;
        } else if (tipoComprador == 2) {
            descuentoPorcentaje = 0.15;
        } else {
            descuentoPorcentaje = 0.0;
        }

        double precioBase = preciosBase[ubicacionSeleccionada - 1];

        for (int i = 0; i < cantidad; i++) {
            double descuentoAplicado = precioBase * descuentoPorcentaje;
            double precioFinal = precioBase - descuentoAplicado;
            saleCounter++;

            TicketSale venta = new TicketSale();
            venta.saleId = saleCounter;
            venta.ubicacion = ubicaciones[ubicacionSeleccionada - 1];
            venta.precioBase = precioBase;
            venta.descuentoAplicado = descuentoAplicado;
            venta.precioFinal = precioFinal;
            venta.tipoComprador = (tipoComprador == 1 ? "Estudiante" : (tipoComprador == 2 ? "Tercera Edad" : "General"));

            ventas.add(venta);
            totalIncome += precioFinal;
            totalDiscountGiven += descuentoAplicado;
            totalTicketsSold++;
            entradasDisponibles--;

            imprimirBoleta(venta);
        }

        System.out.println("Venta completada: " + cantidad + " entrada(s) vendida(s). Quedan " + entradasDisponibles + " entradas.");
    }

    private void mostrarResumenVentas() {
        System.out.println("\n--- RESUMEN DE VENTAS ---");
        if (ventas.isEmpty()) {
            System.out.println("No hay ventas registradas aun.");
            return;
        }
        System.out.println("N°   Ubicacion   Descuento   Precio final");
        for (TicketSale v : ventas) {
            System.out.println(v.saleId + "    " + v.ubicacion + "         " +
                    (int) v.descuentoAplicado + "          " + (int) v.precioFinal);
        }
    }

    private void mostrarBoletas() {
        System.out.println("\n--- BOLETAS ---");
        if (ventas.isEmpty()) {
            System.out.println("No hay ventas registradas aun.");
            return;
        }
        for (TicketSale v : ventas) {
            imprimirBoleta(v);
        }
    }

    private void mostrarIngresosTotales() {
        System.out.println("\n--- INGRESOS Y ESTADISTICAS ---");
        System.out.println("Entradas vendidas: " + totalTicketsSold);
        System.out.println("Ingresos totales: " + (int) totalIncome);
        System.out.println("Descuento total otorgado: " + (int) totalDiscountGiven);
    }

    private void imprimirBoleta(TicketSale s) {
        System.out.println("------------------------------------");
        System.out.println("          " + nombreTeatro);
        System.out.println("------------------------------------");
        System.out.println("Ubicacion: " + s.ubicacion);
        System.out.println("Costo Base: $" + (int) s.precioBase);
        int porcentaje = (s.descuentoAplicado > 0) ?
                (int) ((s.descuentoAplicado / s.precioBase) * 100) : 0;
        System.out.println("Descuento Aplicado: " + porcentaje + "%");
        System.out.println("Costo Final: $" + (int) s.precioFinal);
        System.out.println("------------------------------------");
        System.out.println("Gracias por su visita al " + nombreTeatro);
        System.out.println("------------------------------------\n");
    }

    private int leerEntero(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Entrada invalida. " + prompt);
        }
        return sc.nextInt();
    }

    
    private static class TicketSale {
        // Variables de Instancias
        public int saleId;
        public String ubicacion;
        public double precioBase;
        public double descuentoAplicado;
        public double precioFinal;
        public String tipoComprador;
    }
}