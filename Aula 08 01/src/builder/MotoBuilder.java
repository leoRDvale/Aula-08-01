package builder;

public class MotoBuilder extends VeiculoBuilder {

    public void construirMotor() {
        veiculo.setMotor("500cc");
    }

    public void construirTransmissao() {
        veiculo.setTransmissao("Manual");
    }

    public void construirCor() {
        veiculo.setCor("Vermelha");
    }

    public void construirRodas() {
        veiculo.setRodas(2);
    }
}