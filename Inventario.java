
/**
 * Write a description of class Inventario here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
//herramientas
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;//crec o disminuy

public class Inventario {
    ArrayList<Manolo> inventario = new ArrayList<>();
//guarda obj tip manol
    // Datos de ejemplo 
    public void llenar() {
        //add met de array para agreg un obj a list, new crea obj y tira a list
        inventario.add(new Manolo("M01", "Martillo", 85.5, 20));
        inventario.add(new Manolo("M02", "Pinzas", 60, 15));
        inventario.add(new ManoloElectrico("E01", "Taladro", 750, 5, 110));
    }

    public String toString() {
        String cad = "";//s crea cad vacia dond vam a ir ponien text
        for (Manolo m : inventario) {//recore cada obj ento e list inv 
            cad += m;          // polimorfismo: cada uno usa SU toString()
            cad += "\n";
        }//cada vuelta m es herram distint
        return cad;
    }

    // Devuelve la herramienta con ese código, o null si no existe
    public Manolo get(String codigo) {
        for (Manolo m : inventario) {
            if (m.getCodigo().equals(codigo))//par comp codig d ca herr
                return m;//si si, devue
        }
        return null;//si no, pos no
    }

    public void add(Manolo m) {
        inventario.add(m);//agr nue her a lis
        guardar();//en arch
    }

    // throw puede lanza el error; main lo atrapa con catch.
    public void vender(String codigo, int cantidad) throws Exception 
    {
        Manolo m = get(codigo);
        if (m == null)
            throw new Exception("No existe ese código");
        if (cantidad <= 0)
            throw new Exception("Cantidad no válida");
        if (cantidad > m.getCantidad())
            throw new Exception("Stock insuficiente. Solo hay " + m.getCantidad());
        m.setCantidad(m.getCantidad() - cantidad);//rest -cant  vend al stock
        guardar();
        registrarVenta(codigo, cantidad);
    }

    //  Flujos y archivos 
    public void guardar() 
    {
        try //si sale bien continua
        {
            PrintWriter pw = new PrintWriter(new FileWriter("inventario.txt"));
            //escribe dentro de arch,escribe y guarda en arc
            for (Manolo m : inventario) 
            {
                pw.println(m.aLinea());//cada herr com lin de tex
            }
            pw.close();//cierra archivo
        } catch (IOException e) {//atrapa error
            System.out.println("No se pudo guardar inventario.txt");
        }
    }

    public void cargar() {
        File f = new File("inventario.txt");//crea obj q repre el arc
        if (!f.exists()) {      // sino usa los datos de ejemplo
            llenar();
            guardar();
            return;
        }
        try {
            //permite leer arch, abre arc t lee sus caracteres
            BufferedReader br = new BufferedReader(new FileReader(f));
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] d = linea.split(";");   // codigo;nombre;precio;cantidad;voltaje
                double precio = Double.parseDouble(d[2]);
                int cantidad = Integer.parseInt(d[3]);
                int voltaje = Integer.parseInt(d[4]);
                if (voltaje > 0)
                    inventario.add(new ManoloElectrico(d[0], d[1], precio, cantidad, voltaje));
                else
                    inventario.add(new Manolo(d[0], d[1], precio, cantidad));
            }
            br.close();
        } catch (Exception e) {
            System.out.println("No se pudo leer inventario.txt");
        }
    }

    private void registrarVenta(String codigo, int cantidad) {
        try {
            FileWriter fw = new FileWriter("ventas.txt", true);   // true = agrega al final
            fw.write(LocalDate.now() + ";" + codigo + ";" + cantidad + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("No se pudo guardar la venta");
        }
    }

    public String ventasDelDia() {
        String hoy = LocalDate.now().toString();
        String cad = "";
        double total = 0;
        File f = new File("ventas.txt");
        if (f.exists()) {
            try {
                BufferedReader br = new BufferedReader(new FileReader(f));
                String linea;
                while ((linea = br.readLine()) != null) {
                    String[] d = linea.split(";");   // fecha;codigo;cantidad
                    if (d[0].equals(hoy)) {
                        Manolo m = get(d[1]);
                        int cant = Integer.parseInt(d[2]);
                        cad += m.getNombre() + ": " + cant + " pzas\n";
                        total += cant * m.getPrecio();
                    }
                }
                br.close();
            } catch (Exception e) {
                return "No se pudieron leer las ventas";
            }
        }
        return cad + "Total del día: $" + total;
    }
}
