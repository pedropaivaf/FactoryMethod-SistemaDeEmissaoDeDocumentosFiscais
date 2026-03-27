package org.example;

public class NFCe extends DocumentoFiscal {

    private final String cpfConsumidor;

    public NFCe(String numero, double valorTotal, String cpfConsumidor) {
        super(numero, valorTotal);
        this.cpfConsumidor = cpfConsumidor;
    }

    @Override
    public String getTipoDocumento() {
        return "NFC-e";
    }

    @Override
    public void validar() {
        if (getValorTotal() > 200000) {
            throw new DocumentoFiscalException("Valor maximo para NFC-e e R$200.000,00");
        }
        setValidado(true);
    }

    @Override
    public double calcularImpostos() {
        double imposto = getValorTotal() * 0.12;
        setImpostos(imposto);
        return imposto;
    }

    @Override
    public String gerarXml() {
        String xml = "<NFCe><numero>" + getNumero() + "</numero>"
                + "<valorTotal>" + getValorTotal() + "</valorTotal>"
                + "<cpfConsumidor>" + (cpfConsumidor != null ? cpfConsumidor : "N/A") + "</cpfConsumidor>"
                + "<impostos>" + getImpostos() + "</impostos></NFCe>";
        setXml(xml);
        return xml;
    }

    public String getCpfConsumidor() { return cpfConsumidor; }
}