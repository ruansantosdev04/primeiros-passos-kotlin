<img width="3000" height="1256" alt="exercicios" src="https://github.com/user-attachments/assets/4b2ef37f-b68c-4456-b826-e24898efabc2" />
<img width="3600" height="1402" alt="capa (6)" src="https://github.com/user-attachments/assets/06c2cdd6-28d0-4c3e-a665-d0abb8f2f72c" />

```markdown
# Primeiros passos em Kotlin 👣

Meus primeiros exercícios de lógica de programação em **Kotlin**. São 21 programas curtos, que rodam no terminal, organizados em três blocos: variáveis e entrada de dados, condicionais e laços de repetição.

![Capa](./docs/capa.png)

## 📚 Exercícios

### 1 · Variáveis e entrada de dados
| Arquivo | O que faz |
|---------|-----------|
| `1.1.kt` | Guarda o nome de um carro numa variável e mostra na tela |
| `1.2.kt` | Lê o nome do usuário e mostra de volta |
| `1.3.kt` | Lê nome e idade, convertendo a idade para número |

### 2 · Condicionais
| Arquivo | O que faz |
|---------|-----------|
| `2.1.kt` | Mostra o maior entre dois números |
| `2.2.kt` | Diz se o número é positivo, negativo ou zero, repetindo até o usuário parar |
| `2.3.kt` | Mostra o maior entre três números |
| `2.4.kt` | Encontra os dois maiores entre três números e soma os dois |
| `2.5.kt` | Lê seis números e mostra a soma |
| `2.6.kt` | Mostra o primeiro, o último e o maior entre quatro valores |
| `2.7.kt` | Soma seis números, ignorando os maiores que 71 |
| `2.8.kt` | Calcula a média de quatro notas (de 1 a 10) e diz se passou |
| `2.9.kt` | Diz se a pessoa pode votar este ano, a partir do ano de nascimento |

### 3 · Laços de repetição
| Arquivo | O que faz |
|---------|-----------|
| `3.1.kt` | Contagem regressiva de 30 até a "explosão" |
| `3.2.kt` | Divide dois números, sem aceitar divisor zero |
| `3.4.kt` | Soma e média de todos os inteiros de 15 a 100 |
| `3.5.kt` | Média entre dois números e os inteiros entre eles *(em andamento)* |
| `3.6.kt` | Calcula a média de vários alunos e conta os aprovados |
| `3.7.kt` | Média de seis notas, aceitando só valores de 0 a 10 |
| `3.8.kt` | Mostra os números de 1 até N |
| `3.9.kt` | Mostra os números de 101 a 110 |
| `3.10.kt` | Conta quantos de 10 números estão entre 24 e 42 |

![Exercícios](./docs/exercicios.png)

## ▶️ Como rodar

Abra o projeto no IntelliJ IDEA e clique no ▶ ao lado do `fun main()` do exercício que quiser executar. Cada arquivo é um programa independente.
```

---

**Primeiros passos em Kotlin — Lógica de programação**

Coleção de 21 exercícios que marcam o começo do meu aprendizado em Kotlin. Cada exercício é um pequeno programa de terminal com seu próprio `main`: lê dados com `readln()`, converte texto em número, toma decisões com `if/else` e operadores lógicos e repete tarefas com `while` e `for` (incluindo `downTo` e intervalos com `..`). Os problemas vão de mostrar uma variável na tela até calcular médias com validação de notas, contar aprovados e verificar se a pessoa pode votar usando a data atual com `LocalDate`.

**Stack:** Kotlin · IntelliJ IDEA

---

Todo mundo começa de algum lugar 👣

Organizei no GitHub os meus primeiros exercícios em Kotlin: 21 programinhas de terminal que me ensinaram a base da programação.

✅ Variáveis e leitura de dados com readln()
✅ Decisões com if, else if e operadores lógicos
✅ Repetições com while e for (até uma contagem regressiva para uma "bomba" 💣)
✅ Validação de entrada, médias e contadores

Olhar para esses códigos hoje mostra o quanto evoluí, e é bom ter esse registro.

Código no GitHub: github.com/ruansantosdev04/primeiros-passos-kotlin

#Kotlin #LogicaDeProgramacao #PrimeirosPassos #Estudos #Programacao

---

21 exercícios de lógica de programação em Kotlin: variáveis, entrada de dados, condicionais e laços de repetição.

---

Esse repositório guarda os meus primeiros códigos em Kotlin. São exercícios curtos, cada um num arquivo, que fui fazendo para aprender o básico da programação. Deixei a numeração do jeito que estava na lista de exercícios: o bloco 1 é sobre variáveis e entrada de dados, o 2 sobre condicionais e o 3 sobre laços de repetição.

No começo é bem simples: guardar o nome de um carro numa variável, ler o nome do usuário e mostrar de volta. Depois os problemas vão ficando mais interessantes, como descobrir o maior entre três números, somar os dois maiores, calcular a média de notas e dizer se a pessoa passou, ou ver se alguém já pode votar a partir do ano de nascimento. No bloco de laços tem até uma contagem regressiva para uma "bomba" explodir, um programa que conta quantos alunos foram aprovados e outro que só aceita notas de 0 a 10.

Olhando hoje, dá para ver o que eu faria diferente, mas foi aqui que eu entendi como um programa pensa: ler, decidir e repetir.

### Tecnologias que usei

- **Kotlin:** a linguagem de todos os exercícios. Cada arquivo tem a sua própria função `main()`, então cada um roda como um programa separado.

- **Variáveis e tipos:** usei `val` para valores fixos e `var` para os que mudam, e trabalhei com `String`, `Int`, `Float` e `Double`. Em alguns exercícios, converti de um tipo para outro, como `toFloat()` para fazer uma divisão com casas decimais.

- **Entrada e saída:** os dados são digitados no terminal e lidos com `readln()`, convertendo para número com `toInt()` e `toFloat()`. Para mostrar os resultados, usei `println` e `print` com string templates (`"O maior numero é: $n1"`).

- **Condicionais:** `if`, `else if` e `else` com operadores de comparação (`>`, `<`, `>=`, `<=`, `==`) e lógicos (`&&` e `||`) para encontrar o maior número, validar notas e decidir aprovação. No exercício 3.6, usei `when` para tratar a resposta S/N.

- **Laços de repetição:** `while` para repetir enquanto o usuário quiser continuar ou enquanto a entrada for inválida, e `for` com intervalos (`1..10`, `15..100`) e `downTo` para a contagem regressiva. Também usei `continue` e `break` para controlar o laço e contadores para somar e contar resultados.

- **java.time:** no exercício 2.9, usei `LocalDate.now().year` para pegar o ano atual e calcular se a pessoa já tem 16 anos.

- **IntelliJ IDEA:** o projeto foi criado e executado no IntelliJ.
