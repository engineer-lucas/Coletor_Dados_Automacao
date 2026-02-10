package Logica_Automacao.model;

public class Leitura {
    private String sensor;
    private double valor;
    private String status;

    public Leitura(String sensor, double valor, String status) {
        this.sensor = sensor;
        this.valor = valor;
        this.status = status;
    }

    // Getters para a View poder exibir
    public String getSensor() { return sensor; }
    public double getValor() { return valor; }
    public String getStatus() { return status; }

    public static class LeituraSensor {
        private String nome;
        private double valor;
        private String status;

        public LeituraSensor(String status, String nome, double valor) {
            this.status = status;
            this.nome = nome;
            this.valor = valor;
        }

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public double getValor() {
            return valor;
        }

        public void setValor(double valor) {
            this.valor = valor;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }
}
