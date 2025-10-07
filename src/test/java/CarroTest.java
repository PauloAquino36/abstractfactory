
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CarroTest {

    @Test
    void deveEmitirManualCarro() {
        FabricaAbstrata fabrica = new FabricaCarro();
        Carro carro = new Carro(fabrica);
        assertEquals("Manual do Carro", carro.emitirManual());
    }

    @Test
    void deveEmitirManualMoto() {
        FabricaAbstrata fabrica = new FabricaMoto();
        Carro veiculo = new Carro(fabrica);
        assertEquals("Manual da Moto", veiculo.emitirManual());
    }

    @Test
    void deveEmitirDocumentoCarro() {
        FabricaAbstrata fabrica = new FabricaCarro();
        Carro carro = new Carro(fabrica);
        assertEquals("Documento do carro", carro.emitirDocumento());
    }

    @Test
    void deveEmitirDocumentoMoto() {
        FabricaAbstrata fabrica = new FabricaMoto();
        Carro veiculo = new Carro(fabrica);
        assertEquals("Documento da moto", veiculo.emitirDocumento());
    }
}
