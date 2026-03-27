package org.example;

import java.time.LocalDateTime;

public abstract class DocumentoFiscal {

    private final String numero;
    private final double valorTotal;
    private final LocalDateTime dataEmissao;
    private String xml;
    private boolean validado;
    private double impostos;

    protected DocumentoFiscal(String numero, double valorTotal) {
        if (numero == null || numero.isBlank()) {
            throw new DocumentoFiscalException("Numero do documento e obrigatorio");
        }
        if (valorTotal <= 0) {
            throw new DocumentoFiscalException("Valor total deve ser maior que zero");
        }
        this.numero = numero;
        this.valorTotal = valorTotal;
        this.dataEmissao = LocalDateTime.now();
    }

    public abstract String getTipoDocumento();
    public abstract void validar();
    public abstract double calcularImpostos();
    public abstract String gerarXml();

    public String getNumero() { return numero; }
    public double getValorTotal() { return valorTotal; }
    public LocalDateTime getDataEmissao() { return dataEmissao; }
    public String getXml() { return xml; }
    public void setXml(String xml) { this.xml = xml; }
    public boolean isValidado() { return validado; }
    public void setValidado(boolean validado) { this.validado = validado; }
    public double getImpostos() { return impostos; }
    public void setImpostos(double impostos) { this.impostos = impostos; }
}