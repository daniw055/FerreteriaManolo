
/**
 * Write a description of class ManoloElectrico here.
 * 
 * @author (karls) 
 * @version (a version number or a date)
 */
public class ManoloElectrico extends Manolo {
    private int voltaje;
//constructor
    public ManoloElectrico(String codigo, String nombre, double precio, int cantidad, int voltaje) {
        super(codigo, nombre, precio, cantidad);
        this.voltaje = voltaje;
    }
    //llama cons de pa, tu inicializha
//sobreescritura, vers prop d met q exis en pa
    public String toString() {
        return super.toString() + "\t" + voltaje + "V";
    }
    //llama a to de papáq sha dev y agreg
    public String aLinea() {
        return getCodigo() + ";" + getNombre() + ";" + getPrecio() + ";" + getCantidad() + ";" + voltaje;
    }
    //x ser priv,eta no acc dire, ahora met pub x get
}