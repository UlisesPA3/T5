import java.util.ArrayList;

public class Famoso extends Cuenta {

   private ArrayList<String> mensajes;

    public Famoso() {
    }

    public Famoso(int anioRegistro, String contrsenia, String nombreUsuario, int seguidores, ArrayList<String> mensaje) {
        super(anioRegistro, contrsenia, nombreUsuario, seguidores);
        this.mensajes = mensaje;
    }

    public ArrayList<String> getMensaje() {
        return mensajes;
    }

    public void setMensaje(ArrayList<String> mensaje) {
        this.mensajes = mensaje;
    }

    @Override
    public double calcularRating() {
        int totalPalabras = 0;

        for(String mensaje : mensajes){
            String[] palabras = mensaje.split("\\s+");

            for (String palabra : palabras){
                palabra = palabra.replaceAll("[^a-zA-ZáéíóúÁÉÍÓÚñÑ]","");
                if(!palabra.isEmpty()){
                        totalPalabras++;
                    }
                }
            }
        return getSeguidores() > 0 ? (double) totalPalabras / getSeguidores() : 0;
    }
}
