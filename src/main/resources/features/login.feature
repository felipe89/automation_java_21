# language: pt

  Funcionalidade: Acessar Pagina
    Cenario: Login válido no Google
      Dado que estou na página do Google
      Quando eu pesquiso por "Selenium WebDriver"
      Então o resultado contém "Selenium"


      Cenario: Buscar artistas no Youtube
        Dado que eu acesse a pagina do Youtube
        Quando informo no campo de busca o artista "Slipknot"
        Então o resultado contem videos relacionado a busca efetuada
