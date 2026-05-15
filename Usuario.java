public class Usuario{
    private ChatMediator chat;
    private String nickname;

    public Usuario(ChatMediator chat, String nickname) {
        this.setMediator(chat);
        this.setNickname(nickname);
    }
    
    private void setMediator(ChatMediator m) {
        this.chat = m;
    }

    public void setNickname(String name) {
        this.nickname = name;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void enviarMsg(String msg) {
        this.chat.UsuarioEnviarMsg(this, msg);
    }

    public void receberMsg(Usuario u, String msg) {
        System.out.println("POV " + this.getNickname() + "\n" + u.getNickname() + ": " + msg);
    }
}
