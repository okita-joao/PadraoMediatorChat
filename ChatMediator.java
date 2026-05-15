public interface ChatMediator {
    public void UsuarioEnviarMsg(Usuario u, String msg);
    public void UsuarioReceberMsg(Usuario send, Usuario receive, String msg);
}
