import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

public class Chat implements ChatMediator{
    private List<Usuario> usuarios = new ArrayList<Usuario>();

    public Chat() {}

    public void addUsuario(Usuario u) {
        this.usuarios.add(u);
    }

    public Usuario buscaUsuario(String nickname) {
        Iterator<Usuario> it = this.usuarios.iterator();
        while (it.hasNext()) {
            Usuario user = it.next();
            if (user.getNickname().equals(nickname)) 
                return user;
        }
        return null;
    }

    public void removeUsuario(String nickname) {
        Usuario u = this.buscaUsuario(nickname);
        if (u != null) {
            this.removeUsuario(u);
            System.out.println(nickname + " foi removido(a) do Chat.");
        }
        else
            System.out.println("Usuário não encontrado.");
    }

    public void removeUsuario(Usuario u) {
        this.usuarios.remove(u);
    }

    public void UsuarioEnviarMsg(String nickname, String msg) {
        Usuario u = this.buscaUsuario(nickname);
        if (u == null)
            System.out.println("Esse usuário não existe.");
        else 
            this.UsuarioEnviarMsg(u, msg);
    }

    public void UsuarioEnviarMsg(Usuario u, String msg) {
        Iterator<Usuario> it = this.usuarios.iterator();
        while (it.hasNext()) {
            Usuario user = it.next();
            if (!user.getNickname().equals(u.getNickname())) {
                this.UsuarioReceberMsg(u, user, msg);
            }
        }
    }

    public void UsuarioReceberMsg(Usuario send, Usuario receive, String msg) {
        receive.receberMsg(send, msg);
    }
}
