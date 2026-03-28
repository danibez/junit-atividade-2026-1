# Atividade Prática — Testes Unitários com JUnit

## Enunciado

Nesta atividade, deverá ser criada uma suíte de testes unitários para o sistema de cadastro de alunos disponibilizado. O projeto já possui as classes principais responsáveis por representar o aluno, calcular média, determinar situação acadêmica e gerenciar o cadastro.

O objetivo da atividade é praticar a escrita de testes com JUnit, validando tanto os comportamentos esperados do sistema quanto os cenários de erro.

Cada equipe deverá analisar o código fornecido e implementar testes unitários para verificar se o sistema está funcionando corretamente.

## O que deve ser testado

Os testes devem cobrir, no mínimo, os seguintes comportamentos:

### Cadastro de aluno
Deve existir teste verificando se um aluno é adicionado corretamente ao cadastro.

### Quantidade de alunos cadastrados
Deve existir teste verificando se a quantidade total de alunos cadastrados está correta após inserções.

### Busca de aluno existente
Deve existir teste verificando se o sistema consegue identificar que um aluno já está cadastrado.

### Busca de aluno inexistente
Deve existir teste verificando se o sistema informa corretamente quando um aluno não está cadastrado.

### Cálculo da média
Deve existir teste verificando se a média de um aluno é calculada corretamente.

### Situação do aluno: aprovado
Deve existir teste para um aluno cuja média resulte em aprovação.

### Situação do aluno: recuperação
Deve existir teste para um aluno cuja média resulte em recuperação.

### Situação do aluno: reprovado
Deve existir teste para um aluno cuja média resulte em reprovação.

### Nome inválido
Deve existir teste verificando que o sistema lança exceção ao tentar criar aluno com nome vazio.

### Nota inválida
Deve existir teste verificando que o sistema lança exceção ao tentar criar aluno com nota fora do intervalo permitido.

### Aluno não encontrado
Deve existir teste verificando que o sistema lança exceção ao tentar consultar média ou situação de um aluno não cadastrado.

## Requisitos da atividade

Nos testes implementados, devem ser utilizados obrigatoriamente os seguintes métodos de asserção do JUnit:

- `assertEquals`
- `assertTrue`
- `assertFalse`
- `assertThrows`

A atividade deve demonstrar o uso correto desses quatro tipos de verificação.

## Entrega esperada

A equipe deverá entregar:

- a classe de testes implementada;
- os métodos de teste com nomes coerentes;
- o arquivo de entrada utilizado nos testes, quando necessário;
- o projeto funcionando corretamente com execução dos testes sem erros.

## Observações

Os testes devem ser objetivos, independentes entre si e escritos de forma organizada. Não basta apenas executar o sistema manualmente; é necessário validar o comportamento por meio de testes automatizados com JUnit.