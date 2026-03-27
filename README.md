# Factory Method - Sistema de Emissao de Documentos Fiscais

## Descricao
Implementacao do padrao de projeto **Factory Method** aplicado a um sistema de emissao de documentos fiscais.
O Factory Method decide qual tipo de documento fiscal instanciar com base no tipo de operacao.

## Padrao Factory Method
- **Product (Abstrato):** `DocumentoFiscal` - classe abstrata com campos e metodos comuns
- **ConcreteProduct:** `NFe`, `NFCe`, `CTe` - implementacoes concretas de documentos fiscais
- **Creator (Abstrato):** `DocumentoFiscalCreator` - declara o factory method `criarDocumento()`
- **ConcreteCreator:** `NFeCreator`, `NFCeCreator`, `CTeCreator` - implementam o factory method

## Operacoes
| Operacao       | Documento | Imposto  |
|---------------|-----------|----------|
| VENDA         | NF-e      | 27.25%   |
| DEVOLUCAO     | NFC-e     | 12%      |
| TRANSFERENCIA | CT-e      | 7%       |

## Testes
| # | Teste                              | Descricao                                    |
|---|-------------------------------------|----------------------------------------------|
| 1 | testTipoCorretoGeradoNFe           | VENDA cria NFe                               |
| 2 | testTipoCorretoGeradoNFCe          | DEVOLUCAO cria NFCe                          |
| 3 | testTipoCorretoGeradoCTe           | TRANSFERENCIA cria CTe                       |
| 4 | testCamposObrigatoriosNFe          | NFe sem destinatario lanca excecao           |
| 5 | testCamposObrigatoriosCTe          | CTe sem destinatario lanca excecao           |
| 6 | testCalculoImpostosNFe             | NFe calcula 27.25% (272.5 em 1000)           |
| 7 | testCalculoImpostosNFCe            | NFCe calcula 12% (120.0 em 1000)             |
| 8 | testCalculoImpostosCTe             | CTe calcula 7% (70.0 em 1000)                |
| 9 | testEmissaoCompletaDocumento       | Emissao completa valida, calcula e gera XML  |
|10 | testValorInvalidoLancaExcecao      | Valor negativo lanca excecao                 |

## Tecnologias
- Java 21
- Maven
- JUnit 5