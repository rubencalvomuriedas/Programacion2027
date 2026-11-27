import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Movimiento {

    private int id;
    private LocalDateTime fecha;
    private Tipo tipo;
    private double cantidad;

    private static int contadorMoviemiento = 0;
    private DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy  HH:mm:ss");

    public Movimiento(){
    }

    public Movimiento(Tipo tipo, double cantidad){
        this.id = contadorMoviemiento;
        this.fecha = LocalDateTime.now();
        this.tipo = tipo;
        this.cantidad = cantidad;

        contadorMoviemiento++;
    }

    public int getId(){
        return this.id;
    }

    public LocalDateTime getFecha(){
        return this.fecha;
    }

    public Tipo getTipo(){
        return this.tipo;
    }

    public double getCantidad(){
        return this.cantidad;
    }

    public String mostrarInfoMovimiento(){
        String infoMovimiento = "";
        infoMovimiento += "ID: " + this.id + "\n";
        infoMovimiento += "Fecha: " + this.fecha + "\n";
        infoMovimiento += "Tipo: " + this.tipo + "\n";
        infoMovimiento += "Cantidad: " + this.cantidad + "€" + "\n";
        return infoMovimiento;
    }

}
