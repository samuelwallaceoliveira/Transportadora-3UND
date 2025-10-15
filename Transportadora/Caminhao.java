public class Caminhao extends Veiculo {
    private String capacidade;

    public Caminhao(String modelo, String placa, String chassi, String km, String tipo, String capacidade) {
        super(modelo, placa, chassi, km, tipo);
        this.capacidade = capacidade;
    }

    public String getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(String capacidade) {
        this.capacidade = capacidade;
    }

    
}
