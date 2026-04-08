import builder.CaminhaoBuilder;
import builder.CarroBuilder;
import builder.MotoBuilder;
import builder.VeiculoBuilder;
import director.Montadora;
import produto.Veiculo;

public class Main {
    public static void main(String[] args) {

        Montadora montadora = new Montadora();

        // Carro
        VeiculoBuilder carroBuilder = new CarroBuilder();
        montadora.construirVeiculo(carroBuilder);
        Veiculo carro = carroBuilder.getVeiculo();
        System.out.println("CARRO:\n" + carro);

        // Caminhão
        VeiculoBuilder caminhaoBuilder = new CaminhaoBuilder();
        montadora.construirVeiculo(caminhaoBuilder);
        Veiculo caminhao = caminhaoBuilder.getVeiculo();
        System.out.println("\nCAMINHÃO:\n" + caminhao);

        // Moto
        VeiculoBuilder motoBuilder = new MotoBuilder();
        montadora.construirVeiculo(motoBuilder);
        Veiculo moto = motoBuilder.getVeiculo();
        System.out.println("\nMOTO:\n" + moto);
    }
}