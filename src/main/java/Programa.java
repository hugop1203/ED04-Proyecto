public class Programa {

    public static final double LIMITE_DESCUENTO = 50;
    public static final double LIMITE_ENVIO_GRATIS = 100;
    public static final double IVA = 0.21;

    public static void main(String[] args) {

        String nombreCliente = "Ana";

        double precioProducto1 = 10;
        double precioProducto2 = 20;
        double precioProducto3 = 30;

        double totalCompra = calcularTotal(precioProducto1, precioProducto2, precioProducto3);

        mostrarCliente(nombreCliente);
        mostrarTotalCompra(totalCompra);

        aplicarDescuento(totalCompra);
        mostrarEnvio(totalCompra);
        mostrarIVA(totalCompra);
    }

    public static double calcularTotal(double p1, double p2, double p3) {
        return p1 + p2 + p3;
    }

    public static void mostrarCliente(String nombre) {
        System.out.println("Cliente: " + nombre);
    }

    public static void mostrarTotalCompra(double total) {
        System.out.println("Total: " + total);
    }

    public static void aplicarDescuento(double total) {
        boolean tieneDescuento = total > LIMITE_DESCUENTO;
        if (tieneDescuento) {
            System.out.println("Descuento aplicado");
        } else {
            System.out.println("Sin descuento");
        }
    }

    public static void mostrarEnvio(double total) {
        if (tieneEnvioGratis(total)) {
            System.out.println("Envio gratis");
        } else {
            System.out.println("Envio cuesta 5 euros");
        }
    }

    public static boolean tieneEnvioGratis(double total) {
        return total > LIMITE_ENVIO_GRATIS;
    }

    public static void mostrarIVA(double total) {
        double ivaCalculado = total * IVA;
        System.out.println("IVA: " + ivaCalculado);
    }
}