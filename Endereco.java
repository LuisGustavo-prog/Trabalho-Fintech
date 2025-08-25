public class Endereco {
    String nomeRua;
    String cepRua;
    String cidade;
    String estado;
    int numeroRua;


    public Endereco() {}

    public Endereco(String nomeRua, String cepRua, String cidade, String estado, int numeroRua) {
        this.nomeRua = nomeRua;
        this.cepRua = cepRua;
        this.cidade = cidade;
        this.estado = estado;
        this.numeroRua = numeroRua;
    }

    public void dadosRua() {
        System.out.println("Endereço do email cadastrado:");
        System.out.println("Rua: " + nomeRua + ", Nº " + numeroRua);
        System.out.println("CEP: " + cepRua);
        System.out.println("Cidade: " + cidade);
        System.out.println("Estado: " + estado);
    }
}
