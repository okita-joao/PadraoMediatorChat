import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);
        Chat chat = new Chat();
        while (true) {
            System.out.println("addu : Adiciona usuário ao chat\nremu : Remove usuário do chat\nsend : Manda mensagem\nsair : Encerra o programa");
            String op = scan.nextLine();
            
            if (op.equals("sair"))
                break;

            switch(op) {
                case "addu":
                    System.out.print("Nickname do novo Usuário: ");
                    chat.addUsuario(new Usuario(chat, scan.nextLine()));
                    break;

                case "remu":
                    System.out.print("Nickname do Usuário a ser removido: ");
                    chat.removeUsuario(scan.nextLine());
                    break;

                case "send":
                    System.out.print("Nickname do Usuário que vai mandar a mensagem: ");
                    String usuario = scan.nextLine();
                    System.out.print("Digite a mensagem: ");
                    String msg = scan.nextLine();
                    chat.UsuarioEnviarMsg(usuario, msg);
                    break;
            }
        }
        scan.close();
    }
}
