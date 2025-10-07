public class FabricaCarro implements FabricaAbstrata {

    @Override
    public Documento createDocumento() {
        return new DocumentoCarro();
    }

    @Override
    public Manual createManual() {
        return new ManualCarro();
    }
}