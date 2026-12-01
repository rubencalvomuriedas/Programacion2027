import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Pelicula {

    private DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private String titulo;
    private String codigo;
    private Genero genero;
    private LocalDate fechaBaja;
    private LocalDate fechaRegistro;
    private LocalDateTime fechaAlquiler;
    private boolean esAlquilada;

    public Pelicula(String codigo, String titulo, Genero genero){
        this.codigo = codigo;
        this.titulo = titulo;
        this.genero = genero;
        this.inPelicula();
    }

    public Pelicula(String titulo, Genero genero){
        this.codigo = UUID.randomUUID().toString();
        this.titulo = titulo;
        this.genero = genero;
        this.inPelicula();
    }

    private void inPelicula(){
        this.fechaRegistro = LocalDate.now();
        this.fechaBaja = null;
        this.fechaAlquiler = null;
        this.esAlquilada = false;
    }

    public String getCodigo(){
        return this.codigo;
    }

    public String getTitulo(){
        return this.titulo;
    }

    public Genero getGenero(){
        return this.genero;
    }

    public LocalDate getFechaBaja(){
        return this.fechaBaja;
    }

    public LocalDate getFechaRegistro(){
        return this.fechaRegistro;
    }

    public LocalDateTime getFechaAlquiler(){
        return this.fechaAlquiler;
    }

    public boolean isEsAlquilada(){
        return this.esAlquilada;
    }

    public void setFechaBaja(LocalDate fechaBaja){
        this.fechaBaja = fechaBaja;
    }

    public void setFechaAlquiler(LocalDateTime fechaAlquiler) {
        this.fechaAlquiler = fechaAlquiler;
    }

    public void setEsAlquilada(boolean esAlquilada) {
        this.esAlquilada = esAlquilada;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Pelicula{");
        sb.append("titulo='").append(titulo).append("\n");
        sb.append(", codigo='").append(codigo).append("\n");
        sb.append(", genero=").append(genero).append("\n");
        sb.append(", fechaBaja=").append(fechaBaja).append("\n");
        sb.append(", fechaRegistro=").append(fechaRegistro).append("\n");
        sb.append(", fechaAlquiler=").append(fechaAlquiler).append("\n");
        sb.append(", esAlquilada=").append(esAlquilada).append("\n");
        sb.append("}");
        return sb.toString();
    }

    public String mostrarInfoPelicula() {
        return this.toString();
    }
}
