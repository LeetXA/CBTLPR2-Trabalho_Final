
Trabalho prático de LPII (Java) — IFSP Campus Cubatão.

## Tecnologias
Java 17, Swing, JDBC, SQLite e Maven.
##

O banco está em `database/academia.db`. Se a tabela não existir, a aplicação a cria automaticamente.


## Tratamento dos campos e observação sobre consistência

- **Nome:** aceita letras (inclusive acentuadas), espaços, hífen e apóstrofo; não aceita números.
- **Idade:** aceita somente números inteiros e limita a digitação a 3 algarismos.
- **Peso e altura:** aceitam somente números, com ponto ou vírgula como separador decimal.
- **Objetivo:** aceita texto livre.
- Os cinco campos são obrigatórios, conforme o enunciado.
- O sistema trata entradas inválidas para evitar erros de conversão.

O enunciado pede a inclusão "sem consistência". Por isso, não foram adicionadas regras de negócio como faixa etária, limite de peso/altura ou bloqueio de cadastros repetidos. As restrições acima controlam apenas o formato de entrada e o preenchimento dos campos, sem avaliar se os dados fazem sentido para a realidade.
