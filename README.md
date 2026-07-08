# Biblioteca JML MVC

Projeto para a disciplina DIM0505 - Logica Aplicada a Engenharia de Software.

## Tema

Sistema de controle de biblioteca academica com cadastro de livros, emprestimo e devolucao.
O projeto usa a arquitetura Model-View-Controller e especificacoes JML nos principais metodos.

## Estrutura

- `src/br/ufrn/laes/biblioteca/model`: entidades e regras de dominio.
- `src/br/ufrn/laes/biblioteca/controller`: operacoes de caso de uso.
- `src/br/ufrn/laes/biblioteca/view`: interface console.
- `src/br/ufrn/laes/biblioteca/App.java`: ponto de entrada.
- `relatorios`: PDFs finais do estudo de JML/Hoare e da implementacao.

## Relatorios

- `relatorios/relatorio-estudo-jml-abnt.pdf`: relatorio teorico sobre JML e Logica de Hoare.
- `relatorios/relatorio-implementacao-abnt.pdf`: relatorio tecnico da implementacao MVC com JML.

## Como compilar

Requer JDK 17 ou superior no PATH.

```powershell
.\build.ps1
```

O JAR sera gerado em:

```text
dist\biblioteca-jml.jar
```

## Como executar

```powershell
java -jar dist\biblioteca-jml.jar
```

## Como verificar com OpenJML

Com OpenJML instalado e disponivel no PATH:

```powershell
.\verificar-openjml.ps1
```

Caso o executavel nao esteja no PATH, informe o caminho:

```powershell
.\verificar-openjml.ps1 -OpenJmlPath C:\openjml\openjml.bat
```

Tambem e possivel usar verificacao por assercoes em tempo de execucao, conforme a instalacao local do OpenJML.
