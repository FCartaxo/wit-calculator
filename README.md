Wit Calculator

------------------------------------------------------------------------------

Projeto de calculadora distribuída que usa Spring Boot, Apache Kafka e Docker.

Suporta operações aritméticas básicas (soma, subtração, multiplicação, divisão) com precisão arbitrária.

------------------------------------------------------------------------------

Estrutura do Projeto

calculator: módulo que realiza os cálculos (sum, sub, mul, div) com precisão arbitrária.

rest: módulo que expõe os endpoints REST e envia mensagens via Kafka.

docker-compose.yml: configuração de containers para Kafka, Zookeeper, calculator e rest.

------------------------------------------------------------------------------

Requisitos

Java 17

Maven 3.8+

Docker e Docker Compose

------------------------------------------------------------------------------

Build do Projeto

Na raiz do projeto, execute o seguinte comando:

mvn clean install -DskipTests

Isso compila todos os módulos (calculator e rest) e instala os artefatos localmente.

------------------------------------------------------------------------------

Execução

Para subir todos os serviços via Docker:

docker-compose up --build


Kafka: broker de mensagens

Zookeeper: necessário para Kafka

Calculator: serviço de cálculo

REST: expõe a API


Após isto, a API REST estará disponível em:

http://localhost:8080

------------------------------------------------------------------------------

Endpoints REST

Operação	    Endpoint   Parâmetros (query)	Exemplo Request	    Exemplo Response

Soma	          /sum	          a, b	          /sum?a=10&b=5	     {"requestId":"...", "message":"Sent to calculator via Kafka"}
Subtração	      /sub	          a, b	          /sub?a=10&b=5	         idem
Multiplicação	  /mul	          a, b	          /mul?a=10&b=5	         idem
Divisão	          /div	          a, b	          /div?a=10&b=5	         idem

------

Notas:

Divisão por zero será enviada para o serviço, mas o resultado devolve uma mensagem de timeout ou erro.

Apenas suportado 2 operandos (a e b).

Números com precisão arbitrária (BigDecimal) são suportados.

------------------------------------------------------------------------------

Testes Unitários

Executa todos os testes:

mvn test


Existem testes para cada operação no módulo calculator.

Recomenda-se testar operações normais e cenários de erro (ex.: divisão por zero).

------------------------------------------------------------------------------

Configuração

application.properties (Spring Boot) define portas, Kafka, tópicos, etc.

Kafka usa tópicos:

calculator-requests → mensagens enviadas pelo REST

calculator-responses → mensagens processadas pelo módulo calculator (opcional para bónus)

Dockerfiles configuram a imagem Java para cada módulo.

docker-compose.yml configura Zookeeper, Kafka, REST e Calculator com rede interna.

------------------------------------------------------------------------------

Notas Importantes

Comunicação assíncrona via Kafka.

API REST apenas envia a operação e o requestId; resultado real é processado pelo módulo calculator.

Para desenvolvimento local, usar localhost e portas padrão (8080 para REST, 9092 para Kafka).

------------------------------------------------------------------------------

Git

O projeto deve ser versionado com Git. Exemplo de comandos básicos:

git init
git add .
git commit -m "Initial commit"