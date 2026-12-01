import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Cliente {
    private String nombre;
    private String dni;
    private String numSocio;
    private String direccion;
    private LocalDate fechaBaja;
    private LocalDate fechaNacimiento;
    private Pelicula[] peliculas;


    private int contadorPeliculas = 0;
    private static int contadorSocios = 0;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Cliente(String nombre, String dni, String direccion, LocalDate fechaNacimiento){
        this.nombre = nombre;
        this.dni = dni;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;

        this.fechaBaja = null;
        this.peliculas = new Pelicula[10];
        this.numSocio = String.format("S-%04d", contadorSocios);
        contadorSocios++;
    }

    public String getNombre(){
        return this.nombre;
    }

    public String getDni(){
        return this.dni;
    }

    public String getNumSocio(){
        return this.numSocio;
    }

    public String getDireccion(){
        return this.direccion;
    }

    public LocalDate getFechaBaja(){
        return  this.fechaBaja;
    }

    public LocalDate getFechaNacimiento(){
        return this.fechaNacimiento;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public String mostrarInfoCliente() {

        StringBuilder sb = new StringBuilder();

        sb.append("DNI: ").append(this.dni).append("\n");
        sb.append("Nombre: ").append(this.nombre).append("\n");
        sb.append("Numero de socio: ").append(this.numSocio).append("\n");
        sb.append("Direccion: ").append(this.direccion).append("\n");
        sb.append("Fecha nacimiento: ").append(this.fechaNacimiento.format(this.formatter)).append("\n");

        if (this.fechaBaja == null) {
            sb.append("Fecha baja: Cliente activo\n");
        } else {
            sb.append("Fecha baja: ").append(this.fechaBaja.format(this.formatter)).append("\n");
        }

        return sb.toString();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Cliente{");
        sb.append("nombre='").append(this.nombre).append('\'');
        sb.append(", dni='").append(this.dni).append('\'');
        sb.append(", numSocio='").append(this.numSocio).append('\'');
        sb.append(", direccion='").append(this.direccion).append('\'');
        sb.append(", fechaNacimiento=").append(this.fechaNacimiento);
        sb.append(", fechaBaja=").append(this.fechaBaja);
        sb.append('}');
        return sb.toString();
    }

    public String mostrarPeliculasAlquiladas() {

        if (this.contadorPeliculas == 0) {
            return "No hay peliculas alquiladas.";
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < this.contadorPeliculas; i++) {

            sb.append("Codigo: ").append(this.peliculas[i].getCodigo());
            sb.append(" | Titulo: ").append(this.peliculas[i].getTitulo());
            sb.append("\n");
        }

        return sb.toString();
    }

    public boolean alquilarPelicula(Pelicula pelicula) {

        boolean resultado = false;

        if (pelicula != null && this.contadorPeliculas < this.peliculas.length) {

            this.peliculas[this.contadorPeliculas] = pelicula;
            this.contadorPeliculas++;

            resultado = true;
        }

        return resultado;
    }

    public boolean devolverPelicula(Pelicula pelicula) {

        boolean resultado = false;
        int index = -1;

        if (pelicula != null) {

            for (int i = 0; i < this.contadorPeliculas; i++) {

                if (this.peliculas[i].getCodigo().equalsIgnoreCase(pelicula.getCodigo())) {
                    index = i;
                    break;
                }
            }

            if (index != -1) {

                this.peliculas[index] = this.peliculas[this.contadorPeliculas - 1];
                this.peliculas[this.contadorPeliculas - 1] = null;

                this.contadorPeliculas--;

                resultado = true;
            }
        }

        return resultado;
    }

    public boolean tienePeliculasAlquiladas() {
        return this.contadorPeliculas > 0;
    }
}
