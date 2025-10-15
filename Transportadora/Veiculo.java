import java.util.ArrayList;
import java.util.List;

abstract public class Veiculo {
    List<Motorista> motoristas;
    List<Pedido> pedidos;
    String modelo;
    String placa;
    String chassi;
    double km;
    String tipo;

    public Veiculo(String modelo,String placa,String chassi,String km, String tipo){
        this.modelo = modelo;
        this.motoristas = new ArrayList<>();
        this.pedidos = new ArrayList<>();
    }

    public void addMotorista(Motorista motorista){
        motoristas.add(motorista);
    }

    public void addMotorista(Pedido pedido){
        pedidos.add(pedido);
    }

    public List<Motorista> getMotoristas() {
        return motoristas;
    }

    public void setMotoristas(List<Motorista> motoristas) {
        this.motoristas = motoristas;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getChassi() {
        return chassi;
    }

    public void setChassi(String chassi) {
        this.chassi = chassi;
    }

    public double getKm() {
        return km;
    }

    public void setKm(double km) {
        this.km = km;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }


}