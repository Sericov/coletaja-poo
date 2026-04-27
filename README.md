# Coleta Ja

Projeto em Java orientado a objetos para cadastrar materiais reciclaveis, registrar pontos de coleta, buscar locais por endereco e avaliar os pontos cadastrados.

## Objetivo

O sistema foi desenvolvido para praticar conceitos de programacao orientada a objetos com Java, incluindo:

- organizacao em pacotes
- encapsulamento com atributos privados
- construtores
- getters e setters
- sobrescrita do metodo `toString()`
- uso de `ArrayList` para armazenar objetos

## Funcionalidades

- cadastrar ponto de coleta
- cadastrar material reciclavel
- buscar ponto de coleta por endereco
- avaliar ponto de coleta com notas de 1 a 5

## Estrutura do projeto

```text
src/
└─ br/com/coletaja/
   ├─ app/
   │  └─ Main.java
   ├─ model/
   │  ├─ Material.java
   │  └─ PontoColeta.java
   ├─ service/
   │  └─ SistemaColetaJa.java
   └─ view/
      └─ MenuView.java
```

## Pacotes

- `br.com.coletaja.app`: ponto de entrada da aplicacao
- `br.com.coletaja.model`: classes de modelo do sistema
- `br.com.coletaja.service`: regras de negocio e listas de objetos
- `br.com.coletaja.view`: interacao com o usuario no console

## Tecnologias utilizadas

- Java 21
- `ArrayList`
- `Scanner`

## Como executar no PowerShell

1. Compile os arquivos:

```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -d out (Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
```

2. Execute a aplicacao:

```powershell
java -cp out br.com.coletaja.app.Main
```

## Exemplo de uso

1. Cadastrar um ponto de coleta
2. Cadastrar um material
3. Buscar o ponto pelo endereco
4. Avaliar o ponto cadastrado

## Autor

Projeto desenvolvido para fins academicos e de aprendizado em Java.
