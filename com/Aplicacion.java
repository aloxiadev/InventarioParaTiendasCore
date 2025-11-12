import clases.Televisor;
import clases.TiendaElectronica;
import clases.ComputadorPortatil;
public class Aplicacion {
    public static void main(String[] args) {
        //Se crean intancias de Televisor
        Televisor tv1 = new Televisor("Samsumg Smart Tv", 350.00,10, 50, "4K");
        Televisor tv2 = new Televisor("Samsung OLED", 520.50, 12, 60, "Full HD");

        //Se crean intancias de ComputadorPortatil
        ComputadorPortatil comp1 = new ComputadorPortatil("Asus Tuf Gaming F15", 899.99, 6, "Asus", "16GB", "ABC123123");
        ComputadorPortatil comp2 = new ComputadorPortatil("Asus Vivobook", 1420.99, 4, "Asus", "32GB", "ZXC987987");

        //Se crea instancia de la tienda electronica
        TiendaElectronica tienda = new TiendaElectronica();

        //Se agregan productos creados a la tienda
        System.out.println("================AGREGAR PRODUCTOS===============");
        tienda.agregarProducto(tv1);
        tienda.agregarProducto(tv2);
        tienda.agregarProducto(comp1);
        tienda.agregarProducto(comp2);

        //Se muestran productos agregados al inventario
        System.out.println("---------Inventario-----------");
        tienda.mostrarProductos();

        //Se realizan ventas
        System.out.println("---------VENTA-----------");
        tienda.realizarVenta("Samsung OLED");
        tienda.realizarVenta("Samsung OLED");
        tienda.realizarVenta("Samsung OLED");
        tienda.realizarVenta("Samsung OLED");
        tienda.realizarVenta("Asus Tuf Gaming F15");
        tienda.realizarVenta("Asus Tuf Gaming F15");
        tienda.realizarVenta("Asus Tuf Gaming F15");
        tienda.realizarVenta("Asus Tuf Gaming F15");
        tienda.realizarVenta("Asus Tuf Gaming F15");
        tienda.realizarVenta("Asus Tuf Gaming F15");
        tienda.realizarVenta("Asus Tuf Gaming F15");

        //Se muestran nuevamente los productos en inventario para verificar la cantidad disponible
        System.out.println("---------Todos los productos de inventario-----------");
        tienda.mostrarProductos();



    }
}
