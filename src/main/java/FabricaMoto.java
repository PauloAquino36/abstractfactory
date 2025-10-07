public class FabricaMoto implements FabricaAbstrata {

    @Override
    public Documento createDocumento() {
        return new DocumentoMoto();
    }

    @Override
    public Manual createManual() {
        return new ManualMoto();
    }
}