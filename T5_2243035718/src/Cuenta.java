public abstract class Cuenta {

    private String nombreUsuario;
    private String contrsenia;
    private int seguidores;
    private int anioRegistro;

    public Cuenta() {
    }

    public Cuenta(int anioRegistro, String contrsenia, String nombreUsuario, int seguidores) {
        this.anioRegistro = anioRegistro;
        this.contrsenia = contrsenia;
        this.nombreUsuario = nombreUsuario;
        this.seguidores = seguidores;
    }

    public int getAnioRegistro() {
        return anioRegistro;
    }

    public void setAnioRegistro(int anioRegistro) {
        this.anioRegistro = anioRegistro;
    }

    public String getContrsenia() {
        return contrsenia;
    }

    public void setContrsenia(String contrsenia) {
        this.contrsenia = contrsenia;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public int getSeguidores() {
        return seguidores;
    }

    public void setSeguidores(int seguidores) {
        this.seguidores = seguidores;
    }

    public abstract double calcularRating();

    @Override
    public String toString() {
        return "Cuenta{" +
                "anioRegistro=" + anioRegistro +
                ", nombreUsuario='" + nombreUsuario + '\'' +
                ", contrsenia='" + contrsenia + '\'' +
                ", seguidores=" + seguidores +
                '}';
    }
}
