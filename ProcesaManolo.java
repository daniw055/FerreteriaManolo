
/**
 * Write a description of class ProcesaManolo here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ProcesaManolo {

    public static void main(String[] args) {
        InterfazUsuario ui = new InterfazUsuario();
        //crea obj q mue dat, men,inte
        
        // Se crea el inventario y se lee del archivo
        Inventario inventario = new Inventario();
        inventario.cargar();

        String opMenu = ""; //sug opc, ejec acci
        do {
            opMenu = ui.menu();
            switch (opMenu) {
                case "Agregar herramienta" -> {
                    Manolo m = ui.pideManolo();
                    if (inventario.get(m.getCodigo()) != null)
                        ui.mensaje("Ese código ya existe");
                    else
                        inventario.add(m);
                }
                case "Modificar precio" -> {
                    Manolo m = inventario.get(ui.pideCodigo());
                    if (m == null) {
                        ui.mensaje("Nop existe ese código");
                    } else {
                        m.setPrecio(ui.pideDecimal("Nuevo precio:"));
                        inventario.guardar();
                    }
                }
                case "Vender" -> {
                    String codigo = ui.pideCodigo();
                    int cantidad = ui.pideEntero("Cantidad a vender:");
                    try {
                        inventario.vender(codigo, cantidad);
                        ui.mensaje("Venta registrada");
                    } catch (Exception e) {
                        ui.mensaje(e.getMessage());   // aquí sale "Stock insuficiente"
                    }
                }
                case "Listar inventario" -> System.out.println(inventario);
                case "Ventas del día" -> System.out.println(inventario.ventasDelDia());
            }
        } while (!opMenu.equals("Salir"));
        ui.despedirse();
        //repit sino opc sal

        System.exit(0);
    }
}
