public class Empresa extends Cuenta{

    private String giro;

    public Empresa() {
    }

    public Empresa(int anioRegistro, String contrsenia, String nombreUsuario, int seguidores, String giro) {
        super(anioRegistro, contrsenia, nombreUsuario, seguidores);
        this.giro = giro;
    }

    public String getGiro() {
        return giro;
    }

    public void setGiro(String giro) {
        this.giro = giro;
    }

    @Override
    public double calcularRating() {
        int antiguedad = 2025 - getAnioRegistro();
        return getSeguidores() > 0 ? (double) antiguedad / getSeguidores() : 0;
    }
}
