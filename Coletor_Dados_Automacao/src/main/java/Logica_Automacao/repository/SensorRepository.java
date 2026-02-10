package Logica_Automacao.repository;
import java.util.Random;
public class SensorRepository {
    private Random gerador = new Random();

    public double lerSensorIndustrial() {
        // Simula leitura de 10 a 100
        return 10 + (100 - 10) * gerador.nextDouble();
    }
}
