# 📦 Java — Herança, Polimorfismo e Contas Bancárias

Repositório criado para armazenar os estudos práticos sobre **Herança e Polimorfismo** em Java, desenvolvidos durante o curso do professor Nélio Alves (Udemy).

---

## 📁 Estrutura do Projeto

```text
HerancaJAVA/
└── src/
    ├── entities/
    │   ├── Account.java
    │   ├── BussinessAccount.java
    │   └── SavingsAccount.java
    ├── Main.java
    └── Sobreposição.java
```
O arquivo `Main.java` é responsável pela demonstração de Upcasting e Downcasting. O arquivo `Sobreposição.java` demonstra a sobrescrita de métodos com `@Override`. Dentro do pacote `entities`, temos `Account.java` que é a classe mãe representando uma conta bancária base, `BussinessAccount.java` que é a subclasse representando uma conta empresarial e `SavingsAccount.java` que é a subclasse representando uma conta poupança.

---

## 📚 O que aprendi

### 🔹 Herança (`extends`)

Herança é o mecanismo que permite que uma classe filha reutilize atributos e métodos de uma classe mãe, evitando repetição de código. Em Java, a herança é declarada com a palavra-chave `extends`. No projeto, tanto `BussinessAccount` quanto `SavingsAccount` herdam de `Account`, o que significa que ambas já possuem automaticamente os atributos `number`, `balance` e `holder`, além dos métodos `deposit` e `withdraw`, sem precisar redeclará-los.

### 🔹 Palavra-chave `super`

A palavra `super` é usada dentro da classe filha para chamar o construtor ou um método da classe mãe. Isso é essencial para reaproveitar a lógica já existente na superclasse sem precisar reescrevê-la. No projeto, o construtor de `BussinessAccount` chama `super(number, balance, holder)` para inicializar os atributos herdados de `Account` antes de definir o seu próprio atributo `loanLimit`.

### 🔹 Sobrescrita de métodos (`@Override`)

A sobrescrita, também chamada de sobreposição, permite que a classe filha redefina o comportamento de um método herdado da classe mãe. A anotação `@Override` indica explicitamente que estamos sobrescrevendo um método, o que ajuda o compilador a detectar erros. No projeto, `BussinessAccount` sobrescreve o método `withdraw` para cobrar uma taxa adicional de R$ 2,00 além da taxa padrão, usando `super.withdraw(amount)` para aproveitar a lógica da classe mãe e depois aplicando a taxa extra. Já `SavingsAccount` sobrescreve o `withdraw` para não cobrar nenhuma taxa, pois conta poupança não tem tarifa de saque.

### 🔹 Upcasting

Upcasting é quando tratamos um objeto de uma classe filha como se fosse do tipo da classe mãe. Isso acontece automaticamente em Java, sem precisar de nenhuma conversão explícita. O objeto continua sendo do tipo filho por dentro, mas é visto externamente como do tipo mãe. Isso é muito útil quando queremos tratar objetos de tipos diferentes de forma uniforme, por exemplo em uma lista de `Account` que pode conter tanto `BussinessAccount` quanto `SavingsAccount`.

### 🔹 Downcasting

Downcasting é o processo inverso do upcasting — converter um objeto que está sendo tratado como a classe mãe de volta para o tipo da classe filha. Ao contrário do upcasting, o downcasting precisa ser feito manualmente com uma conversão explícita entre parênteses. No projeto, convertemos `acc2` de `Account` para `BussinessAccount` para poder chamar o método `loan`, que é exclusivo da conta empresarial e não existe na classe mãe `Account`.

### 🔹 Operador `instanceof`

O `instanceof` é um operador que verifica se um objeto é de um determinado tipo antes de fazer o downcasting. Sem essa verificação, o downcasting pode lançar uma `ClassCastException` em tempo de execução caso o objeto não seja do tipo esperado. No projeto, antes de converter `acc3` para `SavingsAccount`, verificamos com `instanceof` se ele realmente é desse tipo — se fosse um `BussinessAccount`, o bloco não seria executado e o programa não quebraria.

### 🔹 Modificador `protected`

O modificador de acesso `protected` permite que um atributo seja acessado pelas subclasses, diferente do `private` que restringe o acesso apenas à própria classe. No projeto, o atributo `balance` foi declarado como `protected` em `Account` justamente para que `BussinessAccount` e `SavingsAccount` pudessem acessá-lo e modificá-lo diretamente dentro dos seus próprios métodos.

### 🔹 Método `final`

A palavra-chave `final` em um método impede que qualquer subclasse o sobrescreva. No projeto, o método `withdraw` de `SavingsAccount` foi marcado como `final`, garantindo que nenhuma classe que eventualmente herde de `SavingsAccount` possa alterar esse comportamento de saque sem taxa.

---

## 🧠 Conceito Principal

 Todo `BussinessAccount` **é uma** `Account`, mas nem toda `Account` **é uma** `BussinessAccount`. Essa relação de **"é um"** é o que define quando usar herança.

---

## 🛠️ Tecnologias Utilizadas

Java 17+ · IntelliJ IDEA · Git e GitHub

---

## 👨‍💻 Autor

**André Cano** — Estudante de Engenharia de Software na FIAP, aprendendo Java com o curso do professor Nélio Alves na Udemy.
