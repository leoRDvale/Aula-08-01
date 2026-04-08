package builder;

public class CarroBuilder extends VeiculoBuilder {

    public void construirMotor() {
        veiculo.setMotor("1.6 Flex");
    }

    public void construirTransmissao() {
        veiculo.setTransmissao("Automática");
    }

    public void construirCor() {
        veiculo.setCor("Prata");
    }

    public void construirRodas() {
        veiculo.setRodas(4);
    }
}