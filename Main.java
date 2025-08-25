public class Main {
    public static void main(String[] args) {
        Email email1 = new Email("email1@gmail.com", "senha1", "Maria");
        Email email2 = new Email("email1@gmail.com", "senha12", "Maria");
        email2.mostrarDados();
        Endereco endereco1 = new Endereco("Rua das Flores", "12345-678", "São Paulo", "SP", 100);

        boolean sucesso = email1.fazerLogin("email1@gmail.com", "senha1");
        if (sucesso) {
            System.out.println("✅ Login bem-sucedido!");
            email1.mostrarDados();
            endereco1.dadosRua();
        } else {
            System.out.println("❌ Email ou senha incorretos.");
        }

        email2.trocarSenha("test1");
        email2.mostrarDados();

        email2.recuperarSenha("Maria");
    }
}
