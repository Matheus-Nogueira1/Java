# Sistema de Gestão de Funcionários

Programa desktop para cadastrar funcionários e gerentes, relacioná-los a setores e consultar, editar ou remover registros. Os dados ficam salvos no computador e continuam disponíveis ao abrir o programa novamente.

## Tecnologias

Java 17, Swing e Maven. O projeto não usa bibliotecas externas.

## Como executar

Abra a pasta `SistemaGestaoFuncionarios` no VS Code e execute `src/main/java/Main.java` pela extensão Java. Também é possível usar o terminal nessa pasta:

```powershell
mvn clean package
java -cp target/classes Main
```

Os funcionários são salvos em `~/.gestao-funcionarios/funcionarios.dat`. Os setores Administrativo, Tecnologia e Recursos Humanos são carregados ao iniciar.

## Organização

- `model`: classes `Funcionario`, `Gerente` e `Setor`.
- `controller`: cadastro, consulta, edição, exclusão e validação.
- `view`: janela, formulário e tabela.
- `Main.java`: prepara os setores e controllers e inicia a aplicação.

A View apresenta a interface, o Model contém os dados e comportamentos das entidades e os Controllers executam as operações do sistema.

## Conceitos de orientação a objetos

- **Encapsulamento:** atributos privados, acessados por getters e setters.
- **Construtores:** `Funcionario` tem um construtor vazio e outro com parâmetros.
- **Sobrecarga:** `exibirResumo()` tem uma versão simples e outra que recebe um booleano para incluir os dados completos.
- **Associação:** cada funcionário guarda uma referência ao seu setor.
- **Herança:** `Gerente` estende `Funcionario`.
- **Sobrescrita:** `Gerente` implementa seu próprio cálculo em `calcularBonus()`.
- **Polimorfismo:** a lista do controller armazena funcionários e gerentes; o cálculo do bônus depende do tipo do objeto.

## Uso do sistema

Na aba **Cadastro**, informe nome, idade, salário e setor. Para cadastrar um gerente, escolha esse tipo e preencha o percentual de bônus. Clique em **Cadastrar** para salvar.

Na aba **Consulta**, clique em **Atualizar consulta** para carregar a lista. Selecione uma linha para abrir os dados no formulário. Use **Atualizar** para salvar alterações, **Excluir** para remover o registro após confirmar e **Limpar** para preparar um novo cadastro.

O sistema valida nome, idade entre 18 e 120 anos, salário e percentual de bônus entre 0% e 100%. Os identificadores são gerados automaticamente.
