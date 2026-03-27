package org.example;

public abstract class DocumentoFiscalCreator {

    public abstract DocumentoFiscal criarDocumento(String numero, double valorTotal, String... params);

    public DocumentoFiscal emitirDocumento(String numero, double valorTotal, String... params) {
        DocumentoFiscal documento = criarDocumento(numero, valorTotal, params);
        documento.validar();
        documento.calcularImpostos();
        documento.gerarXml();
        return documento;
    }

    public static DocumentoFiscalCreator getCreator(TipoOperacao tipo) {
        return switch (tipo) {
            case VENDA -> new NFeCreator();
            case DEVOLUCAO -> new NFCeCreator();
            case TRANSFERENCIA -> new CTeCreator();
        };
    }
}