public class Carro {

    private Documento documento;
    private Manual manual;

    public Carro (FabricaAbstrata fabrica) {
        this.documento = fabrica.createDocumento();
        this.manual = fabrica.createManual();
    }

    public String emitirDocumento() {
        return this.documento.emitir();
    }

    public String emitirManual() {
        return this.manual.emitir();
    }
}
