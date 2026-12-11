import java.time.LocalDate;
import java.util.Scanner;

public class Farmacia {

    static Scanner teclado = new Scanner(System.in);

    static final int MAX = 1000;
    static final String USUARIO = "Empleado";
    static final String CONTRASENA = "empleado123";
    static final String[] DIAS = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};

    public static double redondear(double numero) {
        return Math.round(numero * 100) / 100.0;
    }

    public static int diaActual() {
        return LocalDate.now().getDayOfWeek().getValue() - 1;
    }

    public static boolean login() {
        System.out.println("=== Inicio de Sesion ===");
        for (int intento = 1; intento <= 3; intento++) {
            System.out.print("Usuario: ");
            String usuario = teclado.next();
            System.out.print("Contrasena: ");
            String contrasena = teclado.next();

            if (usuario.equals(USUARIO) && contrasena.equals(CONTRASENA)) {
                System.out.println("Sesion Iniciada\n");
                return true;
            }
            System.out.println("Usuario o Contraseña incorrectos");
        }
        System.err.println("DEMASIADO INTENTOS, ACCESO DENEGADO");
        return false;
    }

    public static void mostrarMenu() {
        System.out.println("\n===== MENU FARMACIA =====");
        System.out.println("1. Dar de alta medicamento");
        System.out.println("2. Consultar inventario");
        System.out.println("3. Buscar medicamento por codigo");
        System.out.println("4. Modificar precio / sumar piezas");
        System.out.println("5. Realizar venta");
        System.out.println("6. Reporte de ventas por dia");
        System.out.println("7. Salir");
        System.out.print("Elige una opcion: ");
    }

    public static int buscarIndice(String[] codigos, int total, String codigo) {
        for (int i = 0; i < total; i++) {
            if (codigos[i].equalsIgnoreCase(codigo)) {
                return i;
            }
        }
        return -1;
    }

    public static void mostrarMedicamento(int i,String[] codigos,String[] nombres,double[] precios,int[] existencias,boolean[] requiereReceta) {
        System.out.println("Codigo: " + codigos[i]);
        System.out.println("Nombre: " + nombres[i]);
        System.out.println("Precio: $" + redondear(precios[i]));
        System.out.println("Existencias: " + existencias[i]);
        System.out.println("Requiere receta: " + (requiereReceta[i] ? "Si" : "No"));
    }

    public static int altaMedicamento(String[] codigos,String[] nombres,double[] precios,int[] existencias,boolean[] requiereReceta,int total) {
        System.out.println("\n--- ALTA DE MEDICAMENTO ---");
        if (total == MAX) {
            System.out.println("El inventario esta lleno");
            return total;
        }

        System.out.print("Codigo: ");
        String codigo = teclado.next();
        if (buscarIndice(codigos, total, codigo) != -1) {
            System.out.println("Ya existe un medicamento con ese codigo");
            return total;
        }
        teclado.nextLine();

        System.out.print("Nombre del medicamento: ");
        String nombre = teclado.nextLine();
        System.out.print("Precio de venta: $");
        double precio = teclado.nextDouble();
        System.out.print("Cantidad de piezas: ");
        int cantidad = teclado.nextInt();
        System.out.print("Requiere receta? (si/no): ");
        String receta = teclado.next();

        if (precio < 0 || cantidad < 0) {
            System.err.println("Valores Negativo, producto no agregado");
            return total;
        }

        codigos[total] = codigo;
        nombres[total] = nombre;
        precios[total] = precio;
        existencias[total] = cantidad;
        requiereReceta[total] = receta.equalsIgnoreCase("si");

        System.out.println("Medicamento registrado correctamente");
        return total + 1;
    }

    public static void consultarInventario(String[] codigos,String[] nombres,double[] precios,int[] existencias,boolean[] requiereReceta,int total) {

        System.out.println("\n--- INVENTARIO ---");
        if (total == 0) {
            System.out.println("No hay medicamentos registrados");
            return;
        }
        System.out.println("Codigo | Nombre | Precio | Piezas | Receta");
        System.out.println("------------------------------------------");
        for (int i = 0; i < total; i++) {
            System.out.println(codigos[i] + " | " + nombres[i] + " | $" + redondear(precios[i])
                    + " | " + existencias[i] + " | " + (requiereReceta[i] ? "Si" : "No"));
        }
    }

    public static void buscarMedicamento(String[] codigos,String[] nombres,double[] precios,int[] existencias,boolean[] requiereReceta,int total) {
        System.out.println("\n--- BUSCAR MEDICAMENTO ---");
        System.out.print("Codigo del Medicamento: ");
        int i = buscarIndice(codigos, total, teclado.next());

        if (i == -1) {
            System.err.println("Codigo No existente");
        } else {
            mostrarMedicamento(i, codigos, nombres, precios, existencias, requiereReceta);
        }
    }

    public static void modificarMedicamento(String[] codigos,String[] nombres,double[] precios,int[] existencias,boolean[] requiereReceta,int total) {
        System.out.println("\n--- MODIFICAR MEDICAMENTO ---");
        System.out.print("Codigo del medicamento: ");
        int i = buscarIndice(codigos, total, teclado.next());

        if (i == -1) {
            System.out.println("Codigo no existente");
            return;
        }

        mostrarMedicamento(i, codigos, nombres, precios, existencias, requiereReceta);
        System.out.println("\n1. Cambiar precio");
        System.out.println("2. Agregar piezas");
        System.out.print("Opcion: ");
        int opcion = teclado.nextInt();

        if (opcion == 1) {
            System.out.print("Nuevo precio: $");
            double nuevoPrecio = teclado.nextDouble();
            if (nuevoPrecio < 0) {
                System.err.println("El precio no puede ser negativo");
            } else {
                precios[i] = nuevoPrecio;
                System.out.println("Precio actualizado");
            }
        } else if (opcion == 2) {
            System.out.print("Cantidad de piezas: ");
            int piezas = teclado.nextInt();
            if (piezas <= 0) {
                System.out.println("La cantidad debe ser mayor a 0");
            } else {
                existencias[i] = existencias[i] + piezas;
                System.out.println("Piezas agregadas");
            }
        } else {
            System.out.println("Opcion no valida");
        }
    }

    public static void realizarVenta(String[] codigos,String[] nombres,double[] precios,int[] existencias,boolean[] requiereReceta,
                                     int[][] ventasSemana,int total,double[] estadisticas) {
        System.out.println("\n--- NUEVA VENTA ---");
        if (total == 0) {
            System.out.println("No hay medicamentos en el inventario");
            return;
        }

        int[] posiciones = new int[MAX];
        int[] cantidades = new int[MAX];
        int productos = 0;
        int dia = diaActual();

        String codigo = "";
        while (!codigo.equals("0") && productos < MAX) {
            System.out.print("Codigo del medicamento (0 para terminar): ");
            codigo = teclado.next();

            if (!codigo.equals("0")) {
                int i = buscarIndice(codigos, total, codigo);

                if (i == -1) {
                    System.out.println("Medicamento no encontrado");
                } else if (existencias[i] == 0) {
                    System.err.println(nombres[i] + " esta AGOTADO");
                } else {
                    System.out.println("Medicamento: " + nombres[i] + " - Precio: $" + redondear(precios[i])
                            + " - Piezas disponibles: " + existencias[i]);

                    if (requiereReceta[i]) {
                        System.out.print("Requiere receta, ¿El cliente la presenta? (si/no): ");
                    }
                    if (requiereReceta[i] && !teclado.next().equalsIgnoreCase("si")) {
                        System.out.println("Venta Cancelada, Requiere receta");
                    } else {
                        System.out.print("Cantidad: ");
                        int cantidad = teclado.nextInt();

                        if (cantidad <= 0) {
                            System.out.println("La cantidad debe ser mayor a 0");
                        } else if (cantidad > existencias[i]) {
                            System.out.println("No hay suficientes piezas, Piezas existentes: "
                                    + existencias[i]);
                        } else {
                            existencias[i] = existencias[i] - cantidad;
                            ventasSemana[i][dia] = ventasSemana[i][dia] + cantidad;
                            posiciones[productos] = i;
                            cantidades[productos] = cantidad;
                            productos++;
                            System.out.println("Producto Agregado");
                        }
                    }
                }
            }
        }

        if (productos == 0) {
            System.out.println("No se agregaron productos, venta cancelada");
            return;
        }

        double subtotal = 0;
        for (int k = 0; k < productos; k++) {
            subtotal = subtotal + precios[posiciones[k]] * cantidades[k];
        }

        System.out.print("El cliente es mayor a 65 años? (si/no): ");
        double descuento = 0;
        if (teclado.next().equalsIgnoreCase("si")) {
            descuento = subtotal * 0.10;
        }
        double totalPagar = subtotal - descuento;

        System.out.println("\n==============================");
        System.out.println("        FARMACIA - TICKET");
        System.out.println("==============================");
        for (int k = 0; k < productos; k++) {
            int i = posiciones[k];
            System.out.println(nombres[i] + "  " + "Piezas: " + cantidades[k] + " Precio: $"
                    + redondear(precios[i]) + " Total= $" + redondear(precios[i] * cantidades[k]));
        }
        System.out.println("------------------------------");
        System.out.println("Subtotal:  $" + redondear(subtotal));
        if (descuento > 0) {
            System.out.println("Descuento: $" + redondear(descuento));
        }
        System.out.println("TOTAL:     $" + redondear(totalPagar));
        System.out.println("==============================");

        estadisticas[0] = estadisticas[0] + 1;
        estadisticas[1] = estadisticas[1] + totalPagar;
    }

    public static void mostrarVentasDelDia(int dia, String[] codigos, String[] nombres,
                                           int[][] ventasSemana, int total) {
        System.out.println("\n" + DIAS[dia] + ":");
        boolean huboVentas = false;
        for (int i = 0; i < total; i++) {
            if (ventasSemana[i][dia] > 0) {
                System.out.println("  " + codigos[i] + " | " + nombres[i] + " | "
                        + ventasSemana[i][dia] + " piezas");
                huboVentas = true;
            }
        }
        if (!huboVentas) {
            System.out.println("  Sin ventas");
        }
    }

    public static void reporteVentas(String[] codigos, String[] nombres, int[][] ventasSemana,
                                     int total) {
        System.out.println("\n--- REPORTE DE VENTAS POR DIA ---");
        if (total == 0) {
            System.out.println("No hubo medicamentos vendidos");
            return;
        }
        System.out.println("Selecciona el dia");
        System.out.println("1.Lunes 2.Martes 3.Miercoles 4.Jueves 5.Viernes 6.Sabado 7.Domingo");
        System.out.print("Dia (1-7, 0 para ver toda la semana) ");
        System.out.println("Dia seleccionado:");
        int dia = teclado.nextInt();

        if (dia == 0) {
            for (int d = 0; d < 7; d++) {
                mostrarVentasDelDia(d, codigos, nombres, ventasSemana, total);
            }
        } else if (dia >= 1 && dia <= 7) {
            mostrarVentasDelDia(dia - 1, codigos, nombres, ventasSemana, total);
        } else {
            System.out.println("Dia no valido");
        }
    }

    public static boolean salir(double[] estadisticas) {
        System.out.print("Seguro que deseas salir? (si/no): ");

        if (teclado.next().equals("si")) {
            System.out.println("\n=== ESTADISTICAS DEL DIA ===");
            System.out.println("Ventas: " + (int) estadisticas[0] + (estadisticas[0] == 1 ? " venta" : " ventas"));
            System.out.println("Ganancias del dia: $" + redondear(estadisticas[1]));
            System.out.println("Hasta pronto");
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println("==== FARMACIA ====");

        if (!login()) {
            return;
        }

        String[] codigos = new String[MAX];
        String[] nombres = new String[MAX];
        double[] precios = new double[MAX];
        int[] existencias = new int[MAX];
        boolean[] requiereReceta = new boolean[MAX];
        int total = 0;
        int[][] ventasSemana = new int[MAX][7];
        double[] estadisticas = new double[2];

        boolean terminar = false;
        while (!terminar) {
            mostrarMenu();
            int opcion = teclado.nextInt();

            if (opcion == 1) {
                total = altaMedicamento(codigos, nombres, precios, existencias,
                        requiereReceta, total);
            } else if (opcion == 2) {
                consultarInventario(codigos, nombres, precios, existencias,
                        requiereReceta, total);
            } else if (opcion == 3) {
                buscarMedicamento(codigos, nombres, precios, existencias,
                        requiereReceta, total);
            } else if (opcion == 4) {
                modificarMedicamento(codigos, nombres, precios, existencias,
                        requiereReceta, total);
            } else if (opcion == 5) {
                realizarVenta(codigos, nombres, precios, existencias,
                        requiereReceta, ventasSemana, total, estadisticas);
            } else if (opcion == 6) {
                reporteVentas(codigos, nombres, ventasSemana, total);
            } else if (opcion == 7) {
                terminar = salir(estadisticas);
            } else {
                System.out.println("Opcion no valida");
            }
        }
    }
}