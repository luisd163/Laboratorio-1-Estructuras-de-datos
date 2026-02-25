import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class RegistroVentasDiariasHashMap {

    public static void main(String[] args) {
        HashMap<Integer, Venta> registro_ventas = new HashMap<>();
        ArrayList<Integer> ordenClaves = new ArrayList<>();

        Venta venta_1 = new Venta(1, "Arroz", 4, 4000);
        Venta venta_2 = new Venta(2, "Azucar", 4, 6000);
        Venta venta_3 = new Venta(3, "Sal", 6, 4000);

        agregar(registro_ventas, ordenClaves, venta_3.getCodigo(), venta_3);
        agregar(registro_ventas, ordenClaves, venta_1.getCodigo(), venta_1);
        agregar(registro_ventas, ordenClaves, venta_2.getCodigo(), venta_2);

        System.out.println("claves : " + registro_ventas.keySet()); // No se ordena automaticamente, pero se usa una arraylist para  ordenarla


    }


    public static void agregar(HashMap<Integer, Venta> mapa, ArrayList<Integer> orden, Integer clave, Venta valor) {
        if (!mapa.containsKey(clave)) {
            orden.add(clave);
            Collections.sort(orden);
        }
        mapa.put(clave, valor);
    }
    

}
