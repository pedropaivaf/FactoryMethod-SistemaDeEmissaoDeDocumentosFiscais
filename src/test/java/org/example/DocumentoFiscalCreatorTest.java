package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DocumentoFiscalCreatorTest {

    @Test
    void testTipoCorretoGeradoNFe() {
        DocumentoFiscalCreator creator = DocumentoFiscalCreator.getCreator(TipoOperacao.VENDA);
        DocumentoFiscal doc = creator.criarDocumento("12345", 1000.0, "Empresa XYZ");
        assertInstanceOf(NFe.class, doc);
        assertEquals("NF-e", doc.getTipoDocumento());
    }

    @Test
    void testTipoCorretoGeradoNFCe() {
        DocumentoFiscalCreator creator = DocumentoFiscalCreator.getCreator(TipoOperacao.DEVOLUCAO);
        DocumentoFiscal doc = creator.criarDocumento("12345", 500.0, "12345678900");
        assertInstanceOf(NFCe.class, doc);
        assertEquals("NFC-e", doc.getTipoDocumento());
    }

    @Test
    void testTipoCorretoGeradoCTe() {
        DocumentoFiscalCreator creator = DocumentoFiscalCreator.getCreator(TipoOperacao.TRANSFERENCIA);
        DocumentoFiscal doc = creator.criarDocumento("12345", 2000.0, "Remetente SA", "Destinatario SA");
        assertInstanceOf(CTe.class, doc);
        assertEquals("CT-e", doc.getTipoDocumento());
    }

    @Test
    void testCamposObrigatoriosNFe() {
        DocumentoFiscalCreator creator = DocumentoFiscalCreator.getCreator(TipoOperacao.VENDA);
        assertThrows(DocumentoFiscalException.class, () ->
                creator.criarDocumento("12345", 1000.0));
    }

    @Test
    void testCamposObrigatoriosCTe() {
        DocumentoFiscalCreator creator = DocumentoFiscalCreator.getCreator(TipoOperacao.TRANSFERENCIA);
        assertThrows(DocumentoFiscalException.class, () ->
                creator.criarDocumento("12345", 1000.0, "Remetente SA"));
    }

    @Test
    void testCalculoImpostosNFe() {
        DocumentoFiscalCreator creator = DocumentoFiscalCreator.getCreator(TipoOperacao.VENDA);
        DocumentoFiscal doc = creator.criarDocumento("12345", 1000.0, "Empresa XYZ");
        double impostos = doc.calcularImpostos();
        assertEquals(272.5, impostos, 0.01);
    }

    @Test
    void testCalculoImpostosNFCe() {
        DocumentoFiscalCreator creator = DocumentoFiscalCreator.getCreator(TipoOperacao.DEVOLUCAO);
        DocumentoFiscal doc = creator.criarDocumento("12345", 1000.0, "12345678900");
        double impostos = doc.calcularImpostos();
        assertEquals(120.0, impostos, 0.01);
    }

    @Test
    void testCalculoImpostosCTe() {
        DocumentoFiscalCreator creator = DocumentoFiscalCreator.getCreator(TipoOperacao.TRANSFERENCIA);
        DocumentoFiscal doc = creator.criarDocumento("12345", 1000.0, "Remetente SA", "Destinatario SA");
        double impostos = doc.calcularImpostos();
        assertEquals(70.0, impostos, 0.01);
    }

    @Test
    void testEmissaoCompletaDocumento() {
        DocumentoFiscalCreator creator = DocumentoFiscalCreator.getCreator(TipoOperacao.VENDA);
        DocumentoFiscal doc = creator.emitirDocumento("12345", 1000.0, "Empresa XYZ");
        assertTrue(doc.isValidado());
        assertTrue(doc.getImpostos() > 0);
        assertNotNull(doc.getXml());
        assertTrue(doc.getXml().contains("<NFe>"));
    }

    @Test
    void testValorInvalidoLancaExcecao() {
        DocumentoFiscalCreator creator = DocumentoFiscalCreator.getCreator(TipoOperacao.VENDA);
        assertThrows(DocumentoFiscalException.class, () ->
                creator.criarDocumento("12345", -100.0, "Empresa XYZ"));
    }
}