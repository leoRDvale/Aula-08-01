package builder;

import produto.Veiculo;

public abstract class VeiculoBuilder {
    protected Veiculo veiculo;

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void criarNovoVeiculo() {
        veiculo = new Veiculo();
    }

    public abstract void construirMotor();
    public abstract void construirTransmissao();
    public abstract void construirCor();
    public abstract void construirRodas();
}