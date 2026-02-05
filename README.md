📦 Projeto ViaCEP

Projeto desenvovolvido durante a formação da Alura dentro do projeto Oracle Next Education G9 
Construído em Java que consulta endereços a partir de um CEP, utilizando a API pública do ViaCEP, e salva todos os CEPs consultados em um arquivo JSON.

🚀 Funcionalidades

Consulta de CEP via API ViaCEP

Validação de CEP (aceita 01001000 ou 01001-000)

Tratamento de CEP inválido ou inexistente

Armazena todos os CEPs encontrados em um arquivo Enderecos.json

Conversão de JSON usando Gson

🛠️ Tecnologias utilizadas

Java 25

HttpClient (java.net.http)

Gson

API ViaCEP

▶️ Como usar

Execute o programa

Digite um CEP válido quando solicitado

Repita quantas vezes quiser

Digite sair para encerrar o programa

Os CEPs consultados serão salvos no arquivo Enderecos.json

📁 Estrutura básica
src/
├─ Classes/
│  ├─ Cep.java
│  ├─ CepRecord.java
│  └─ CepInvalidoException.java
├─ Principal/
│  └─ ProjetoViaCep.java

📌 Observações

O programa ignora CEPs inválidos ou inexistentes

O arquivo JSON é gerado automaticamente ao encerrar o programa

Projeto com fins educacionais

📚 API utilizada

https://viacep.com.br
