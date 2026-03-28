# Atividade Banco

## Objetivo:

Você irá desenvolver os testes da classe ContaBancaria, que terá como funcionalidades principais:

- Depositar: Adicionar um valor ao saldo da conta.
- Sacar: Subtrair um valor do saldo, desde que haja saldo suficiente.
- Consultar Saldo: Retornar o saldo atual da conta.

Além disso, o sistema deve possuir um estado que determina se o banco está ativo ou inativo. Quando o banco estiver inativo, as operações de depósito, saque e consulta de saldo devem ser bloqueadas.

Para garantir que o sistema se comporta adequadamente, será necessário desenvolver uma bateria de testes utilizando JUnit. Esses testes irão verificar:

- Se as operações de depósito, saque e consulta funcionam corretamente quando o banco está ativo.
- Se o sistema bloqueia corretamente as operações quando o banco está inativo.
- Se as anotações do JUnit, como @BeforeAll e @AfterAll, e os métodos de asserção, como assertEquals, assertTrue, assertFalse, assumeTrue, e assumeFalse, estão sendo usados corretamente.

## Requisitos:

Utilize as anotações:

- @BeforeAll: Para inicializar a classe ContaBancaria antes de cada teste.
- @AfterAll: Para exibir uma mensagem de término ao final de cada teste.
- @Test: Para definir os métodos de teste.

Utilize os métodos de asserção:

- assertEquals: Para verificar se os valores das operações (depósito, saque, consulta de saldo) estão corretos.
- assertTrue: Para garantir que as operações de depósito e saque estão sendo realizadas corretamente quando o banco está ativo.
- assertFalse: Para garantir que o saldo não está negativo ou as operações falharam quando o banco não está ativo ou o saldo é insuficiente.

Utilize as funções:

- assumeTrue: Para garantir que o teste só seja executado se o banco estiver ativo.
- assumeFalse: Para garantir que o teste só seja executado se o banco estiver inativo.

## Cenários para Teste:

### Teste de Depósito:

- Quando o banco está ativo, deve ser possível realizar um depósito e o saldo deve ser atualizado corretamente.

### Teste de Saque:

- Quando o banco está ativo e há saldo suficiente, deve ser possível realizar um saque e o saldo deve ser reduzido corretamente.
- Quando o saldo é insuficiente ou o banco está inativo, o saque não deve ser permitido.

### Teste de Operações com o Banco Inativo:

- Quando o banco está inativo, qualquer tentativa de depósito, saque ou consulta de saldo deve falhar.
