# Incoming Java files

Coloque aqui os arquivos `.java` que deseja importar para o Arctic Client.

## Como importar pelo celular

1. Abra o repositório no GitHub e entre nesta pasta (`incoming/`).
2. Use **Add file → Upload files** e envie o arquivo `.java`.
3. Faça o commit do upload na branch `main`.
4. Abra **Actions → Import Java file into Arctic Client → Run workflow**.
5. Informe o caminho completo, por exemplo `incoming/MeuModulo.java`.
6. Inicie o workflow.

O workflow lê a declaração `package` do arquivo, calcula a pasta correspondente em `src/main/java/`, tenta compilar o projeto e só então faz commit do novo arquivo. Se a compilação falhar, o arquivo não é adicionado ao código-fonte.

**Limites atuais:** apenas um arquivo Java por execução, até 256 KB, com declaração de pacote válida. O importador não converte automaticamente código de servidor em código de client, não cria integração do módulo e não corrige APIs incompatíveis. Revise o código antes de importar.
