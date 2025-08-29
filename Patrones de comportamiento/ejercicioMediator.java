import java.util.ArrayList;
import java.util.List;


interface ServerVideojuegos {
    void enviarMensaje(String ataque, Usuario sender);
}


class ServidorConcreto implements ServerVideojuegos {
    private List<Usuario> usuarios = new ArrayList<>();

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    @Override
    public void enviarMensaje(String ataque, Usuario sender) {
        for (Usuario user : usuarios) {
            if (user != sender) {
                user.recibirAtaque(ataque, sender);
            }
        }
    }
}


class Usuario {
    private String nombre;
    private ServerVideojuegos servidor;

    public Usuario(String nombre, ServerVideojuegos servidor) {
        this.nombre = nombre;
        this.servidor = servidor;
        if (servidor instanceof ServidorConcreto) {
            ((ServidorConcreto) servidor).registrarUsuario(this);
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void atacar(String ataque) {
        System.out.println(nombre + " lanza un ataque: " + ataque);
        servidor.enviarMensaje(ataque, this);
    }

    public void recibirAtaque(String ataque, Usuario usuario) {
        System.out.println(nombre + " recibe notificación: " +
                           usuario.getNombre() + " ha usado " + ataque);
    }
}


public class Main {
    public static void main(String[] args) {
        ServidorConcreto server = new ServidorConcreto();

        Usuario jugador1 = new Usuario("Jugador1", server);
        Usuario jugador2 = new Usuario("Jugador2", server);
        Usuario jugador3 = new Usuario("Jugador3", server);

        jugador1.atacar("Fuego");
        jugador2.atacar("Hielo");
        jugador3.atacar("Rayo");
    }
}
