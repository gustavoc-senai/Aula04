package aula04;

public class Computador {
	String processador;
    int memoriaRam;
    int armazenamento;
    String placaMae;
    String placaVideo;
    String monitor;
    String teclado;
    String mouse;

    // Getters e Setters
    public String getProcessador() {
        return processador;
    }
    public void setProcessador(String processador) {
        this.processador = processador;
    }

    public int getMemoriaRam() {
        return memoriaRam;
    }
    public void setMemoriaRam(int memoriaRam) {
        this.memoriaRam = memoriaRam;
    }

    public int getArmazenamento() {
        return armazenamento;
    }
    public void setArmazenamento(int armazenamento) {
        this.armazenamento = armazenamento;
    }

    public String getPlacaMae() {
        return placaMae;
    }
    public void setPlacaMae(String placaMae) {
        this.placaMae = placaMae;
    }

    public String getPlacaVideo() {
        return placaVideo;
    }
    public void setPlacaVideo(String placaVideo) {
        this.placaVideo = placaVideo;
    }

    public String getMonitor() {
        return monitor;
    }
    public void setMonitor(String monitor) {
        this.monitor = monitor;
    }

    public String getTeclado() {
        return teclado;
    }
    public void setTeclado(String teclado) {
        this.teclado = teclado;
    }

    public String getMouse() {
        return mouse;
    }
    public void setMouse(String mouse) {
        this.mouse = mouse;
    } public void exibir () {
    	System.out.println("PROCESSADOR: " + processador);
    	System.out.println("MEMÓRIA RAM: " + memoriaRam);
    	System.out.println("ARMAZENAMENTO: " + armazenamento);
    	System.out.println("PLACA MÃE: " + placaMae);
    	System.out.println("PLACA DE VÍDEO: " + placaVideo);
    	System.out.println("MONITOR: " + monitor);
    	System.out.println("TECLADO: " + teclado);
    	System.out.println("MOUSE: " + mouse);
    	
    } public void cheio () {
    	System.out.println("O armazenamento " + armazenamento + " está cheio ");
    	
    } public void ligado () {
    	System.out.println("O monitor " + monitor + " está ligado ");
    	
    } public void conectado () {
    	System.out.println("O mouse " + mouse + " está conectado via Bluetooth ");
    	
    } public void lento () {
    	System.out.println("O processador " + processador + " está lento ");
    }
}