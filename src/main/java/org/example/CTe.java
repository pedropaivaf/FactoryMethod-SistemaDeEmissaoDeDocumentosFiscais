package org.example;

public class CTe extends DocumentoFiscal {

    private final String remetente;
    private final String destinatarioTransporte;

    public CTe(String numero, double valorTotal, String remetente, String destinatarioTransporte) {
        super(numero, valorTotal);
        if (remetente == null || remetente.isBlank()) {
            throw new DocumentoFiscalException("Remetente e obrigatorio para CT-e");
        }
        if (destinatarioTransporte == null || destinatarioTransporte.isBlank()) {
            throw new DocumentoFiscalException("Destinatario de transporte e obrigatorio para CT-e");
        }
        this.remetente = remetente;
        this.destinatarioTransporte = destinatarioTransporte;
    }

    @Override
    public String getTipoDocumento() {
        return "CT-e";
    }

    @Override
    public void validar() {
        if (getNumero().length() < 5) {
            throw new DocumentoFiscalException("Numero do CT-e deve ter pelo menos 5 caracteres");
        }
        setValidado(true);
    }

    @Override
    public double calcularImpostos() {
        double imposto = getValorTotal() * 0.07;
        setImpostos(imposto);
        return imposto;
    }

    @Override
    public String gerarXml() {
        String xml = "<CTe><numero>" + getNumero() + "</numero>"
                + "<valorTotal>" + getValorTotal() + "</valorTotal>"
                + "<remetente>" + remetente + "</remetente>"
                + "<destinatario>" + destinatarioTransporte + "</destinatario>"
                + "<impostos>" + getImpostos() + "</impostos></CTe>";
        setXml(xml);
        return xml;
    }

    public String getRemetente() { return remetente; }
    public String getDestinatarioTransporte() { return destinatarioTransporte; }
}