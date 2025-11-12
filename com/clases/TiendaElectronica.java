package clases;
import java.util.ArrayList;

public class TiendaElectronica {
    //Se crea atibuto ArrayList
    private ArrayList<ProductoElectrodomestico> listaDeProducto;

    //Se inicializa ArrayList en constructor
    public TiendaElectronica() {
        this.listaDeProducto = new ArrayList<>();
    }

    //Se crea metodo para agregar productos al inventario
    public void agregarProducto(ProductoElectrodomestico producto){
        listaDeProducto.add(producto);
        System.out.println("Producto agregado al inventario:" + producto.getNombre());
    }

    //Se crea metodo para mostrar los productos disponibles
    public void mostrarProductos(){
        System.out.println("--------PRODUCTOS INVENTARIO------");
        for(ProductoElectrodomestico prod : listaDeProducto){
            prod.mostrarInformacion();
        }
    }

    //Se crea metodo para buscar producto por nombre
    public ProductoElectrodomestico buscarProducto(String nombre){
        //Ciclo for que se ejecuta hasta encontrar producto, si es así devuelve objeto completo
        for(ProductoElectrodomestico prod : listaDeProducto){
            if(prod.getNombre().equalsIgnoreCase(nombre)){
                return prod;
            }
        }
        return null;
    }

    //Se crea metodo que realiza una venta
    public void realizarVenta(String nombre){
        //Se crea variable que busca el producto en el inventario por nombre
        ProductoElectrodomestico prod = buscarProducto(nombre);
        //Verifica si encuentra el producto
        if(prod != null){
            //Si el producto existe, se verifica si hay cantidad suficiente
            if(prod.getCantidadDisponible() > 0){
                //Se realiza venta restando 1 a la cantidad disponible
                prod.setCantidadDisponible(prod.getCantidadDisponible() - 1);
                System.out.println("------------ VENTA -----------");
                System.out.println("Producto: " + prod.getNombre());
                System.out.println("Cantidad disponible después de venta: " + prod.getCantidadDisponible());

            }else{
                //Cantidad = 0 -> No existe stock
                System.out.println("Producto agotado!!");
            }
        }else{
            //Error en el nombre o no existe producto
            System.out.println("Producto no econtrado!!");
        }
    }

    
}
