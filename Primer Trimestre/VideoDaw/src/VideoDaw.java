import java.time.LocalDate;
import java.time.LocalDateTime;

public class VideoDaw {

    private String cif;
    private String direccion;
    private LocalDate fechaAlta;
    private Pelicula [] peliculasRegistradas;
    private Cliente [] clientesRegistrados;

    private int contadorPeliculas = 0;
    private int contadorClientes = 0;

    public VideoDaw(String cif,String direccion){
        this.cif = cif;
        this.direccion = direccion;
        this.fechaAlta = LocalDate.now();
        this.peliculasRegistradas = new Pelicula[10];
        this.clientesRegistrados = new Cliente[10];
    }

    public String getCif() {
        return cif;
    }

    public String getDireccion() {
        return direccion;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String mostrarInfoVideoClub(){
        final StringBuilder sb = new StringBuilder("VideoDaw{");
        sb.append("cif='").append(cif).append('\'');
        sb.append(", direccion='").append(direccion).append('\'');
        sb.append(", fechaAlta=").append(fechaAlta);
        sb.append('}');
        return sb.toString();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("VideoDaw{");
        sb.append("cif='").append(cif).append("\n");
        sb.append(", direccion='").append(direccion).append("\n");
        sb.append(", fechaAlta=").append(fechaAlta);
        sb.append('}');
        return sb.toString();
    }

    public String mostrarPeliculasRegistradas() {

        if (this.contadorPeliculas == 0) {
            return "No hay peliculas registradas.";
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < this.contadorPeliculas; i++) {
            sb.append(this.peliculasRegistradas[i].toString()).append("\n");
        }

        return sb.toString();
    }

    public String mostrarClientesRegistrados() {

        if (this.contadorClientes == 0) {
            return "No hay clientes registrados.";
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < this.contadorClientes; i++) {
            sb.append(this.clientesRegistrados[i].mostrarInfoCliente()).append("\n");
        }

        return sb.toString();
    }

    public boolean alquilarPelicula(Pelicula pelicula, Cliente cliente) {

        boolean resultado = false;

        if (pelicula != null && cliente != null) {

            Pelicula peliculaRegistrada = this.buscarPelicula(pelicula.getCodigo());
            Cliente clienteRegistrado = this.buscarCliente(cliente.getDni());

            if (peliculaRegistrada != null && clienteRegistrado != null) {

                if (!peliculaRegistrada.isEsAlquilada()
                        && peliculaRegistrada.getFechaBaja() == null
                        && clienteRegistrado.getFechaBaja() == null) {

                    if (clienteRegistrado.alquilarPelicula(peliculaRegistrada)) {

                        peliculaRegistrada.setEsAlquilada(true);
                        peliculaRegistrada.setFechaAlquiler(LocalDateTime.now());

                        resultado = true;
                    }
                }
            }
        }

        return resultado;
    }

    public boolean devolverPelicula(Pelicula pelicula, Cliente cliente) {

        boolean resultado = false;

        if (pelicula != null && cliente != null) {

            Pelicula peliculaRegistrada = this.buscarPelicula(pelicula.getCodigo());
            Cliente clienteRegistrado = this.buscarCliente(cliente.getDni());

            if (peliculaRegistrada != null && clienteRegistrado != null) {

                if (peliculaRegistrada.isEsAlquilada()) {

                    if (clienteRegistrado.devolverPelicula(peliculaRegistrada)) {

                        peliculaRegistrada.setEsAlquilada(false);
                        peliculaRegistrada.setFechaAlquiler(null);

                        resultado = true;
                    }
                }
            }
        }

        return resultado;
    }

    public boolean eliminarCliente(Cliente cliente){
        boolean resultado = false;

        if(cliente != null) {
            int index = -1;
            for(int i = 0; i < this.contadorClientes; i++) {
                if (this.clientesRegistrados[i] != null) {
                    if (this.clientesRegistrados[i].getDni().equalsIgnoreCase(cliente.getDni())) {
                        index = i;
                        break; //para eliminar la primera ocurrencia
                    }
                }
            }

            if(index != -1){
                this.clientesRegistrados[index] = null;
                resultado = true;

                this.clientesRegistrados[index] = this.clientesRegistrados[this.contadorClientes- 1];
                this.clientesRegistrados[contadorClientes- 1] = null;
                this.contadorClientes--;
            }
        }
        return  resultado;
    }

    public boolean darBajaCliente(Cliente cliente) {

        boolean resultado = false;

        if (cliente != null) {

            Cliente clienteRegistrado = this.buscarCliente(cliente.getDni());

            if (clienteRegistrado != null
                    && clienteRegistrado.getFechaBaja() == null
                    && !clienteRegistrado.tienePeliculasAlquiladas()) {

                clienteRegistrado.setFechaBaja(LocalDate.now());

                resultado = true;
            }
        }

        return resultado;
    }

    public boolean registrarCliente(Cliente cliente) {

        boolean resultado = false;

        if (cliente != null && this.contadorClientes < this.clientesRegistrados.length) {

            if (this.buscarCliente(cliente.getDni()) == null
                    && !cliente.getFechaNacimiento().plusYears(18).isAfter(LocalDate.now())) {

                this.clientesRegistrados[this.contadorClientes] = cliente;
                this.contadorClientes++;

                resultado = true;
            }
        }

        return resultado;
    }

    public boolean registrarPelicula(Pelicula pelicula) {

        boolean resultado = false;

        if (pelicula != null && this.contadorPeliculas < this.peliculasRegistradas.length) {

            if (this.buscarPelicula(pelicula.getCodigo()) == null) {

                this.peliculasRegistradas[this.contadorPeliculas] = pelicula;
                this.contadorPeliculas++;

                resultado = true;
            }
        }

        return resultado;
    }

    public Cliente buscarCliente(String dni) {

        for (int i = 0; i < this.contadorClientes; i++) {

            if (this.clientesRegistrados[i].getDni().equalsIgnoreCase(dni)) {
                return this.clientesRegistrados[i];
            }
        }

        return null;
    }

    public Pelicula buscarPelicula(String codigo) {

        for (int i = 0; i < this.contadorPeliculas; i++) {

            if (this.peliculasRegistradas[i].getCodigo().equalsIgnoreCase(codigo)) {
                return this.peliculasRegistradas[i];
            }
        }
        return null;
    }

    public boolean darBajaPelicula(Pelicula pelicula) {

        boolean resultado = false;

        if (pelicula != null) {

            Pelicula peliculaRegistrada = this.buscarPelicula(pelicula.getCodigo());

            if (peliculaRegistrada != null
                    && peliculaRegistrada.getFechaBaja() == null
                    && !peliculaRegistrada.isEsAlquilada()) {

                peliculaRegistrada.setFechaBaja(LocalDate.now());

                resultado = true;
            }
        }

        return resultado;
    }

    public String mostrarPeliculasDisponibles() {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < this.contadorPeliculas; i++) {

            if (this.peliculasRegistradas[i].getFechaBaja() == null
                    && !this.peliculasRegistradas[i].isEsAlquilada()) {

                sb.append("Codigo: ").append(this.peliculasRegistradas[i].getCodigo());
                sb.append(" | Titulo: ").append(this.peliculasRegistradas[i].getTitulo());
                sb.append("\n");
            }
        }

        return sb.toString();
    }

    public String mostrarClientesActivos() {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < this.contadorClientes; i++) {

            if (this.clientesRegistrados[i].getFechaBaja() == null) {

                sb.append("DNI: ").append(this.clientesRegistrados[i].getDni());
                sb.append(" | Nombre: ").append(this.clientesRegistrados[i].getNombre());
                sb.append("\n");
            }
        }

        return sb.toString();
    }

    public String mostrarClientesParaBaja() {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < this.contadorClientes; i++) {

            if (this.clientesRegistrados[i].getFechaBaja() == null
                    && !this.clientesRegistrados[i].tienePeliculasAlquiladas()) {

                sb.append("DNI: ").append(this.clientesRegistrados[i].getDni());
                sb.append(" | Nombre: ").append(this.clientesRegistrados[i].getNombre());
                sb.append("\n");
            }
        }

        return sb.toString();
    }

    public String mostrarClientesConAlquileres() {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < this.contadorClientes; i++) {

            if (this.clientesRegistrados[i].tienePeliculasAlquiladas()) {

                sb.append("DNI: ").append(this.clientesRegistrados[i].getDni());
                sb.append(" | Nombre: ").append(this.clientesRegistrados[i].getNombre());
                sb.append("\n");
            }
        }

        return sb.toString();
    }
}
