package clases;
//Se agrega herencia de ProductoElectrodomestico
public class Televisor extends ProductoElectrodomestico{
    //Atributos adicionales
    private int tamanoPantalla;
    private String resolucion;

    //Se implementa constructor para inicializar atributos
    public Televisor(String nombre, double precio, int cantidadDisponible, int tamanoPantalla, String resolucion) {
        super(nombre, precio, cantidadDisponible);
        this.tamanoPantalla = tamanoPantalla;
        this.resolucion = resolucion;
    }

    //Se sobreescribe metodo mostrarInformacion agregando datos de Televisor
    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("--Informacion Televisor:");
        System.out.println("Tamaño Pantalla: " + tamanoPantalla);
        System.out.println("Resolucion: " + resolucion);
    }

    
}
