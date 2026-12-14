
/**
 * Write a description of class InterfazUsuario here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
import javax.swing.JOptionPane;
import javax.swing.UIManager;

// todos los cuadros de diálogo.
public class InterfazUsuario {

    public Manolo pideManolo() {
        boolean mal = true;
        String cod = "", nom = "";
        double precio = 0;
        int cant = 0, volt = 0;
        do {
            try {
                mal = false;
                cod = JOptionPane.showInputDialog("Código:");
                nom = JOptionPane.showInputDialog("Nombre:");
                precio = Double.parseDouble(JOptionPane.showInputDialog("Precio:"));
                cant = Integer.parseInt(JOptionPane.showInputDialog("Cantidad:"));
                volt = Integer.parseInt(JOptionPane.showInputDialog("Voltaje (0 si NO es eléctrica):"));
            } catch (NumberFormatException e) {
                mal = true;
                JOptionPane.showMessageDialog(null, "Hubo un error en los datos. Repita");
            }
        } while (mal);

        if (volt > 0)
            return new ManoloElectrico(cod, nom, precio, cant, volt);
        return new Manolo(cod, nom, precio, cant);
    }

    public String menu() {
        String opciones[] = new String[]{"Agregar herramienta", "Modificar precio", "Vender", "Listar inventario", "Ventas del día"};
        UIManager.put("OptionPane.cancelButtonText", "Salir");
        String opcion = (String) JOptionPane.showInputDialog(null, "Elije una opción", "Ferretería Manolo",
                JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
        if (opcion == null) opcion = "Salir";
        return opcion;
    }

    public String pideCodigo() {
        return JOptionPane.showInputDialog("Código de la herramienta:");
    }

    public int pideEntero(String mensaje) {
        boolean mal = true;
        int numero = 0;
        do {
            try {
                mal = false;
                numero = Integer.parseInt(JOptionPane.showInputDialog(mensaje));
            } catch (NumberFormatException e) {
                mal = true;
                JOptionPane.showMessageDialog(null, "Escribe un número entero");
            }
        } while (mal);
        return numero;
    }

    public double pideDecimal(String mensaje) {
        boolean mal = true;
        double numero = 0;
        do {
            try {
                mal = false;
                numero = Double.parseDouble(JOptionPane.showInputDialog(mensaje));
            } catch (NumberFormatException e) {
                mal = true;
                JOptionPane.showMessageDialog(null, "Escribe un número");
            }
        } while (mal);
        return numero;
    }

    public void mensaje(String texto) {
        JOptionPane.showMessageDialog(null, texto);
    }

    public void despedirse() {
        JOptionPane.showMessageDialog(null, "Hasta la vista!!!");
    }
}
