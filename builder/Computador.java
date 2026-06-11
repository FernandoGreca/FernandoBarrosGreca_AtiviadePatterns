package builder;

public class Computador {
    private final String processador;
    private final String memoriaRam;
    private final String armazenamento;
    private final String placaDeVideo;
    private final String sistemaOperacional;

    Computador(ComputadorBuilder builder) {
        this.processador = builder.getProcessador();
        this.memoriaRam = builder.getMemoriaRam();
        this.armazenamento = builder.getArmazenamento();
        this.placaDeVideo = builder.getPlacaDeVideo();
        this.sistemaOperacional = builder.getSistemaOperacional();
    }

    public String getProcessador() {
        return processador;
    }

    public String getMemoriaRam() {
        return memoriaRam;
    }

    public String getArmazenamento() {
        return armazenamento;
    }

    public String getPlacaDeVideo() {
        return placaDeVideo;
    }

    public String getSistemaOperacional() {
        return sistemaOperacional;
    }

    public void exibirDados() {
        System.out.println("Processador: " + valueOrDefault(processador));
        System.out.println("RAM: " + valueOrDefault(memoriaRam));
        System.out.println("Armazenamento: " + valueOrDefault(armazenamento));
        System.out.println("Placa de video: " + valueOrDefault(placaDeVideo));
        System.out.println("Sistema operacional: " + valueOrDefault(sistemaOperacional));
    }

    private String valueOrDefault(String value) {
        return value == null || value.isBlank() ? "N/A" : value;
    }
}
