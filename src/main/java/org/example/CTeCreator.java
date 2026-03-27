package org.example;

public class CTeCreator extends DocumentoFiscalCreator {

    @Override
    public DocumentoFiscal criarDocumento(String numero, double valorTotal, String... params) {
        String remetente = (params != null && params.length > 0) ? params[0] : null;
        String destinatario = (params != null && params.length > 1) ? params[1] : null;
        return new CTe(numero, valorTotal, remetente, destinatario);
    }
}