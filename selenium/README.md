# Projeto de Automação com Selenium - DESAFIO PARTE 2

Este projeto automatiza testes utilizando Selenium WebDriver para manipulação de progress bar, criação, edição e exclusão de registros em uma web table, entre outras funcionalidades.

---

## Pré-requisitos

- Java 8 ou superior
- Maven (ou outro gerenciador de dependências)
- Navegador compatível (ex: Chrome) e driver correspondente (ex: chromedriver)
- Biblioteca Faker para geração de dados aleatórios
- Selenium WebDriver configurado no projeto

---

## Configuração do arquivo para upload

Para que os testes que envolvem upload de arquivo funcionem corretamente, é necessário que exista um arquivo de teste no seguinte caminho:


C:\Particular\Desafio_QA\selenium\src\test\resources\upload\teste.txt



Certifique-se de que:

- O diretório `upload` existe dentro de `src\test\resources`
- O arquivo `teste.txt` está presente neste diretório
- O arquivo pode conter qualquer conteúdo, pois é apenas para fins de teste

---

## Como executar os testes

1. Clone este repositório
2. Configure o driver do navegador (ex: chromedriver) no seu PATH ou no projeto
3. Verifique se o arquivo `teste.txt` está no caminho indicado
4. Execute os testes via IDE ou linha de comando (ex: `mvn test`)

---

## Funcionalidades automatizadas

- Manipulação da progress bar (start, stop, reset)
- Criação, edição e exclusão de registros na web table com dados dinâmicos gerados pelo Faker
- Criação de múltiplos registros de forma dinâmica
- Upload de arquivo de teste

---

## Contato

Para dúvidas ou sugestões, entre em contato: [seu-email@exemplo.com]

---

*Este projeto é para fins de estudo e automação de testes.*

