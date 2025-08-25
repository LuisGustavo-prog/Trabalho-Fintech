import java.util.Random;
public class Email {
    int id;
    String nomeEmail;
    String senhaEmail;
    String nomeVerdadeiro; 

    public Email(){}

    public Email(String nomeEmail, String senhaEmail, String nomeVerdadeiro){
        this.nomeEmail = nomeEmail;
        this.senhaEmail = senhaEmail;
        this.nomeVerdadeiro = nomeVerdadeiro;

        Random rand = new Random();
        this.id = rand.nextInt(9000) + 1000;
    }

    public void mostrarDados() {
        System.out.println("Email: " + nomeEmail);
        System.out.println("Senha: " + senhaEmail);
        System.out.println("Nome verdadeiro: " + nomeVerdadeiro);
        System.out.println("Id da conta:" + id);
    }

    public boolean fazerLogin(String emailDigitado, String senhaDigitada) {
        return nomeEmail.equals(emailDigitado) && senhaEmail.equals(senhaDigitada);
    }

    public String trocarSenha(String novaSenha) {
        this.senhaEmail = novaSenha;
        return this.senhaEmail;
    }

    public String recuperarSenha(String confirmandoNome) {
        if (this.nomeVerdadeiro.equals(confirmandoNome)) {
            System.out.println(this.senhaEmail);
            return confirmandoNome;
        } else {
            System.out.println("Nome inválido");
        }
        return confirmandoNome;
    }
}
