# Microservice Implementation
Explicacao de cada camada de implementacao aplicada, desde os simples CRUD's à intercomunicacao entre servicos.

## CRUD Microservices
Para cada servico, menos o gateway, foram implementados apenas CRUD's basicos para manipulacao das nossas entidades. As nossa estrutura base foi definida como contendo:

- **Model**

    Para definicao da estrutura das nossas entidades.

- **Repository**

    Onde iremos implementar os methods que irao interagir diretamente com o banco, realizando selects, inserts e deletes nas tabelas de cada entidade. 
    
    Claro que neste caso, por estarmos utlizando o conjunto de Interfaces do Java Persistence API (JPA) junto do Framework Hibernate, nós pulamos a parte de ter que desenhar cada method e query na mao, e estendemos os methods simples oferecidos pelo JPA e executados pelo Hibernate.

- **Service** 

    No service nós realizamos a especializacao dos methods oferecidos pelo JPA. No caso, para cada method generico oferecido pelo JPA, nós realizamos pequenas referencias para que ele entenda o tipo de dados que ele ira manipular, como quando, por exemplo, nós informamos o Return Type como sendo uma `List<Users>`para lista de usuarios ou entao apenas um objeto `Users`.

- **Controller**

    Após a estruturacao dos nosso servicos que teremos disponives para uso, nós utilizamos o controller como ponto de comunicacao com o "mundo exterior", como um controle de video game que te oferece um numero limitado de botoes para interagir com o console.
    
    Aqui nós iremos estruturar as informacoes necessarias para cada requisicao, replicando os parametros o que haviamos sido definido no service.

- **Config**

    Por fim, nós temos o config. Porém o config só será implementado nos servicoes que necessitam de implementacao de segurancas ou methods que nao se encaixam nas nas funcionalidades das outras pastas.


## Gateway - Implementação dos Serviços

- **Model**

    No gateway os Models de cada servico foram implementados de forma mais simples e com um objetivo um pouco diferente, basicamente ele funciona como o reandoly do TypeScript, onde eu defino como se fosse um molde dos dados que eu vou receber.

- **Repository**

    Devido o gateway ser apenas o ponto de comunicação entre os serviços, eu não preciso de repository, a final os nossos serviços já possuiem as queries implementadas através do nosso JPA com Hibernate.

- **apiService**

    No service, a lógica segue muito parecida com o que já é implementado normalmente no service. A diferenca é que agora nós estamos colocando outras camadas a mais no caminho até a execução dos métodos que serão executados e devido o serviço em si já ter sido extruturado nós apenas referenciamos a chamada e preparamos a estrutura que precisamos ter para receber a reposta.
    Entao eu tenho o meu RestClient que é uma ferramenta do Spring criada justitamente para realizar as requisições para outros serviços de API's. Eu vou criar um method em cima de cada endpoint disponibilizado pelos serviços.

## Gateway.AuthController & Users.Verify
    
- **AuthController**

    Como nós estamos trabalhando com microservicos, nós não acessas todos os serviços separadamente. Nós acessamos o gateway e o gateway realiza a mediação de acordo com os serviços que queremos utilizar. 
    
    No AuthController, nós temos apenas um Endpoint implementado que é o endpoint de Login. Como o nosso gateway será o nosso ponto de entrada é nele que estão guardada a lógica de controle de acesso. Como funciona: Nós temos a classe UsersAuthApiService, essa classe é onde está implementado o serviço de verificação do nosso serviço Users, a final se nós precisamos nos autenticar para utilizar o servico do gateway e os usuários estão todos armazenados no nosso serviço Users, nós precisamos que o Users faça essa verificação para nós.
