package director;

import builder.VeiculoBuilder;

public class Montadora {

    public void construirVeiculo(VeiculoBuilder builder) {
        builder.criarNovoVeiculo();
        builder.construirMotor();
        builder.construirTransmissao();
        builder.construirCor();
        builder.construirRodas();
    }
}