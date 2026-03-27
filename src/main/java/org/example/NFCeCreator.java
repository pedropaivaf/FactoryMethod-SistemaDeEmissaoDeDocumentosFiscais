package org.example;

public class NFCeCreator extends DocumentoFiscalCreator {

    @Override
    public DocumentoFiscal criarDocumento(String numero, double valorTotal, String... params) {
        String cpf = (params != null && params.length > 0) ? params[0] : null;
        return new NFCe(numero, valorTotal, cpf);
    }
}