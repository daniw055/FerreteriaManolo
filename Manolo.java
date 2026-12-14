
/**
 * Write a description of class Manolo here.
 * 
 * @author (karls) 
 * @version (a version number or a date)
 */
//clase padre
public class Manolo {
    private String codigo;
    private String nombre;
    private double precio;
    private int cantidad;

    // Constructor 1: con todos los datos
    public Manolo(String codigo, String nombre, double precio, int cantidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        //atributo/parametro,lo  q s pas. cop val de der a iz
    }

    // Constructor 2 (sobrecarga, distintos parametros):sin cantidad, empieza en 0
    public Manolo(String codigo, String nombre, double precio) {
        this(codigo, nombre, precio, 0);
        //llam a 1er cons x ls 3 dat+
    }
    //ls met q leen un atr emp en get, (no + dat, solo l q sabem)
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }//toma t val q ped, met bye
    public double getPrecio() { return precio; }
    public int getCantidad() { return cantidad; }

    public void setPrecio(double precio) { this.precio = precio; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
            //no da, cambia   ¿cual es el nuev?----nuev guard en viej
    public String toString() {
        return codigo + "\t" + nombre + "\t$" + precio + "\t" + cantidad;
    }
    //s quiere impr obj muestr asi
    // Línea para guardar en el archivo (el 0 final = no es eléctrica)
    public String aLinea() {
        return codigo + ";" + nombre + ";" + precio + ";" + cantidad + ";0";
    }
}
