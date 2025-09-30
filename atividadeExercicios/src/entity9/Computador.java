package entity9;

public class Computador {
    
    private Processador processador;
    private Memoria memoria;


    public Computador() {
    }


    public Computador(Processador processador, Memoria memoria) {
        this.processador = processador;
        this.memoria = memoria;
    }


    public Processador getProcessador() {
        return processador;
    }


    public void setProcessador(Processador processador) {
        this.processador = processador;
    }


    public Memoria getMemoria() {
        return memoria;
    }


    public void setMemoria(Memoria memoria) {
        this.memoria = memoria;
    }

    @Override
    public String toString() {
        String cap = (memoria == null || memoria.getCapacidade() == null) ? "N/A" : String.valueOf(memoria.getCapacidade());
        String modelo = (processador == null || processador.getModelo() == null) ? "N/A" : processador.getModelo();

        return String.format("""
                ==========   Memoria   ==========
                - Capacidade: %s
                ========== Processador ==========
                - Modelo: %s
                """, cap, modelo);
    }
}
