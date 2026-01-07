# 📱 UML iPhone Interfaces

Este projeto foi desenvolvido como parte de um desafio de Programação Orientada a Objetos (POO) em Java.  
O objetivo é modelar, diagramar e implementar as funcionalidades apresentadas no lançamento do iPhone em 2007, conforme vídeo oficial da Apple.

---

## 🎯 Objetivo
Criar um diagrama UML que represente o componente **iPhone**, abrangendo suas funcionalidades como:
- **Reprodutor Musical**
- **Aparelho Telefônico**
- **Navegador na Internet**

Em seguida, implementar as classes e interfaces correspondentes em Java.

---

## 🧩 Funcionalidades

### Reprodutor Musical
- `tocar()`
- `pausar()`
- `selecionarMusica(String musica)`

### Aparelho Telefônico
- `ligar(String numero)`
- `atender()`
- `iniciarCorreioVoz()`

### Navegador na Internet
- `exibirPagina(String url)`
- `adicionarNovaAba()`
- `atualizarPagina()`

---

## 📐 Diagrama UML

O diagrama UML mostra a classe `iPhone` implementando três interfaces:

- `ReprodutorMusical`
- `AparelhoTelefonico`
- `NavegadorInternet`

Cada interface define os métodos que devem ser implementados pela classe `iPhone`.

---

## 💻 Estrutura do Código

- `ReprodutorMusical.java` → Interface para funções de música  
- `AparelhoTelefonico.java` → Interface para funções de telefone  
- `NavegadorInternet.java` → Interface para funções de navegador  
- `iPhone.java` → Classe que implementa todas as interfaces  
- `Main.java` → Classe de teste para executar as funcionalidades

     UML

  +-------------------+
|   <<interface>>   |
| ReprodutorMusical |
+-------------------+
| +tocar()          |
| +pausar()         |
| +selecionarMusica(musica:String) |
+-------------------+

+-------------------+
|   <<interface>>   |
| AparelhoTelefonico|
+-------------------+
| +ligar(numero:String) |
| +atender()            |
| +iniciarCorreioVoz()  |
+-------------------+

+-------------------+
|   <<interface>>   |
| NavegadorInternet |
+-------------------+
| +exibirPagina(url:String) |
| +adicionarNovaAba()       |
| +atualizarPagina()        |
+-------------------+

+-------------------+
|      iPhone       |
+-------------------+
| +tocar()          |
| +pausar()         |
| +selecionarMusica(musica:String) |
| +ligar(numero:String) |
| +atender()        |
| +iniciarCorreioVoz() |
| +exibirPagina(url:String) |
| +adicionarNovaAba() |
| +atualizarPagina() |
+-------------------+
| implements ReprodutorMusical, AparelhoTelefonico, NavegadorInternet |
+-------------------+
