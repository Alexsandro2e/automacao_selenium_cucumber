#language:pt
  @geral
Funcionalidade: Automação no ParaBank

  @teste01
  Cenario: 01- Cadastro com sucesso

    Dado que esteja no Para Bank
    E sigo para o cadastro
    Quando fornesso dados validos
    Entao cadastro e efetuado com sucesso

@teste02
  Cenario: 02- Login com sucesso
    Dado que esteja no Para Bank
    E passo usuario cadastrado valido
    Quando clico em LOG IM
    Entao login e efetuado com sucesso

@Teste03
Cenario: 03- Usuario ja cadastrado
  Dado que esteja no Para Bank
  E cliclo em Register
  Mas fornesso dados cadastrado
  Quando clico em REGISTER
  Entao mensagem de erro e apresentada