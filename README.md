# Challenge - Conversor de Moedas em Java

Este projeto consiste no desafio da trilha **Java Back-End** do programa ONE (*Oracle Next Education*) promovido pela **Oracle** em parceria com a **Alura**, e trata-se de uma aplicação Java em que o usuário pode escolher a conversão de moedas, entre 6 opções. Para isso, está sendo consumida a API [ExchangeRate](https://www.exchangerate-api.com/), a qual fornece dados atualizados de taxas da câmbio, com suporte para 165 moedas.

![Logo da API ExchangeRate](assets/img/api-logo.png)

## 🛠️ Tecnologias Utilizadas

- Java & JDK (17+) - Linguagem de Programação e Kit de Desenvolvimento;
- Gson (2.11.0) - Biblioteca para serialização de JSON;
- HttpClient, HttpRequest & HttpResponse - Biblioteca Java (`java.net.http`) para requisições HTTP;
- ExchangeRateAPI - API que fornece as taxas de câmbio atualizadas.
- Git & GitHub - Versionamento de Código.

## ▶️ Como Utilizar

Ao executar a aplicação, será inicialmente mostrado um menu com todas as opções de conversão disponíveis e uma mensagem informando ao usuário para digitar o número da opção que ele deseja realizar a conversão:

![Menu com Opções de Conversão](assets/img/Menu.png)

Caso o usuário digite um valor de opção inválido, será apresentado uma mensagem de aviso "Opção inválida!" e o menu será reapresentado com a entrada para o usuário digitar a opção que ele deseja:

![Mensagem de Aviso para Opções Inválidas](assets/img/MensagemDeAviso.png)

Ao inserir uma opção válida, o programa solicita ao usuário que informe o valor da moeda base que ele deseja converter e após informado, o programa retorna o resultado da conversão e reapresenta o menu de opções de conversão para que o usuário informe outra opção ou caso ele deseje encerrar a aplicação:

![Opção válida e resultado da conversão](assets/img/OpcaoValida.png)

Por fim, caso o usuário deseje encerrar a aplicação, basta digitar o número 7:

![Encerrando o Programa](assets/img/EncerrandoPrograma.png)

## 🧑‍💻 Autor

![Foto do Autor](assets/img/Junior.jpeg)

[José Júnior](https://github.com/josec-junior)