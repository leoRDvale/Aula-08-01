package builder;

public class CaminhaoBuilder extends VeiculoBuilder {

    public void construirMotor() {
        veiculo.setMotor("Diesel V8");
    }

    public void construirTransmissao() {
        veiculo.setTransmissao("Manual Pesada");
    }

    public void construirCor() {
        veiculo.setCor("Azul");
    }

    public void construirRodas() {
        veiculo.setRodas(6);
    }
}