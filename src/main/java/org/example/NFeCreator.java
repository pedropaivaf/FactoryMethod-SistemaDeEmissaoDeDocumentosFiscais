package org.example;

public class NFeCreator extends DocumentoFiscalCreator {

    @Override
    public DocumentoFiscal criarDocumento(String numero, double valorTotal, String... params) {
        String destinatario = (params != null && params.length > 0) ? params[0] : null;
        return new NFe(numero, valorTotal, destinatario);
    }
}