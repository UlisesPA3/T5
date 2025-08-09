public class Personal extends Cuenta{

    private String mensaje;

    public Personal() {
    }

    public Personal(int anioRegistro, String contrsenia, String nombreUsuario, int seguidores, String mensaje) {
        super(anioRegistro, contrsenia, nombreUsuario, seguidores);
        this.mensaje = mensaje;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public double calcularRating() {
        int minusculas = 0;
        int signos = 0;
        char [] signosPermitidos = {'.' , ',', '?', '¿'};

        for(int i = 0; i < mensaje.length(); i++){
            char c = mensaje.charAt(i);
            if(Character.isLowerCase(c)){
                minusculas++;
            }
            for(char signo : signosPermitidos){
                if(c == signo){
                    signos++;
                    break;
                }
            }
        }
        return getSeguidores() > 0 ? (double) (minusculas + signos) / getSeguidores() : 0;
    }
}
