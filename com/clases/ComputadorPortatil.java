package clases;

//Se agrega herencia de ProductoElectrodomestico
public class ComputadorPortatil extends ProductoElectrodomestico{
    //Atributos adicionales
    private String marca;
    private String memoriaRam;
    private String numeroSerie;

    //Se implementa constructor para inicializar atributos
    public ComputadorPortatil(String nombre, double precio, int cantidadDisponible, String marca, String memoriaRam, String numeroSerie) {
        super(nombre, precio, cantidadDisponible);
        this.marca = marca; 
        this.memoriaRam = memoriaRam;
        this.numeroSerie = numeroSerie;
    }

    //Se sobreescribe metodo mostrarInformacion agregando datos de ComputadorPortatil
    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("--Informacion Computador Portatil:");
        System.out.println("Marca: " + marca);
        System.out.println("Memoria Ram: " + memoriaRam);
        System.out.println("Numero de Serie: " + numeroSerie);
    }


}
