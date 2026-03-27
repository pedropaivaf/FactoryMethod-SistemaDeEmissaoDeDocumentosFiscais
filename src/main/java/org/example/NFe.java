package org.example;

public class NFe extends DocumentoFiscal {

    private final String destinatario;

    public NFe(String numero, double valorTotal, String destinatario) {
        super(numero, valorTotal);
        if (destinatario == null || destinatario.isBlank()) {
            throw new DocumentoFiscalException("Destinatario e obrigatorio para NF-e");
        }
        this.destinatario = destinatario;
    }

    @Override
    public String getTipoDocumento() {
        return "NF-e";
    }

    @Override
    public void validar() {
        if (getNumero().length() < 5) {
            throw new DocumentoFiscalException("Numero da NF-e deve ter pelo menos 5 caracteres");
        }
        setValidado(true);
    }

    @Override
    public double calcularImpostos() {
        double imposto = getValorTotal() * 0.2725;
        setImpostos(imposto);
        return imposto;
    }

    @Override
    public String gerarXml() {
        String xml = "<NFe><numero>" + getNumero() + "</numero>"
                + "<valorTotal>" + getValorTotal() + "</valorTotal>"
                + "<destinatario>" + destinatario + "</destinatario>"
                + "<impostos>" + getImpostos() + "</impostos></NFe>";
        setXml(xml);
        return xml;
    }

    public String getDestinatario() { return destinatario; }
}