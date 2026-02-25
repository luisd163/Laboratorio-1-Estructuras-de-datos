import java.util.LinkedHashMap;

public class RegistroVentasDiariasLinkedHashMap {
    public static void main(String[] args) {
        LinkedHashMap<Integer, Venta> registro_ventas = new LinkedHashMap<>();

        Venta venta_1 = new Venta(1, "Arroz", 4, 4000);
        Venta venta_2 = new Venta(2, "Azucar", 4, 6000);
        Venta venta_3 = new Venta(3, "Sal", 6, 4000);

        registro_ventas.put(venta_1.getCodigo(), venta_1);
        registro_ventas.put(venta_3.getCodigo(), venta_3);
        registro_ventas.put(venta_2.getCodigo(), venta_2);

        System.out.println("claves: " + registro_ventas.keySet()); // Se ordena por orden de inserción
    }
}
