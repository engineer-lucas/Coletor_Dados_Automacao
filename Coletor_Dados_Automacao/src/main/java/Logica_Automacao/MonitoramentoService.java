package Logica_Automacao;

public class MonitoramentoService {
    // Constantes para evitar "números mágicos" no código
    private static final double TEMP_MIN = 20.0;
    private static final double TEMP_MAX = 80.0;

    public String processarStatus(double valor) {
        if (valor >= TEMP_MIN && valor <= TEMP_MAX) {
            return "OPERAÇÃO NORMAL";
        }
        return "ALERTA: FORA DOS NÍVEIS DE SEGURANÇA!";
    }
}
