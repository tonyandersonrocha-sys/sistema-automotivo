🚗 Sistema Automotivo — Gestão de Estoque de Veículos

Projeto acadêmico | Análise e Desenvolvimento de Sistemas | Programação Orientada a Objetos

📌 Sobre o projeto

O Sistema Automotivo — Gestão de Estoque de Veículos é uma aplicação desenvolvida com o objetivo de facilitar o gerenciamento de veículos em estoque, permitindo o cadastro, a consulta, a atualização e a exclusão de informações de marcas, modelos e veículos.

A proposta é aplicar, na prática, os conceitos de Programação Orientada a Objetos, desenvolvimento de aplicações web, integração com banco de dados e construção de APIs REST.

O sistema foi desenvolvido utilizando Java e Spring Boot no backend, MySQL para persistência dos dados e HTML, CSS e JavaScript na interface web.

🎯 Objetivo

Desenvolver uma solução que permita organizar e administrar o estoque de veículos de maneira estruturada, proporcionando maior controle das informações e facilitando a consulta dos registros.

O projeto também tem como finalidade consolidar conhecimentos técnicos adquiridos durante a formação acadêmica, especialmente em orientação a objetos, arquitetura de software, integração entre aplicações e gerenciamento de banco de dados.

⚙️ Funcionalidades implementadas

* Gestão de marcas: cadastro, consulta, atualização e exclusão de marcas.
* Gestão de modelos: cadastro e gerenciamento de modelos vinculados às respectivas marcas.
* Gestão de veículos: registro, consulta, atualização e exclusão de veículos.
* Relacionamento entre entidades: associação entre marcas, modelos e veículos.
* Controle de estoque: identificação da situação de cada veículo por meio dos status disponível, vendido e descontinuado.
* Filtros de pesquisa: consulta de veículos por marca, modelo, ano, status e faixa de preço.
* Interface web: painel administrativo para visualização e gerenciamento dos registros.

🧰 Tecnologias utilizadas

Tecnologia	Aplicação no projeto
Java 21	Linguagem de programação
Spring Boot	Estrutura principal da aplicação
Spring Web	Desenvolvimento dos endpoints REST
Spring Data JPA	Persistência e acesso aos dados
MySQL 8	Banco de dados relacional
Maven	Gerenciamento de dependências e build
HTML5	Estrutura da interface
CSS3	Estilização da interface
JavaScript	Interatividade e comunicação com a API
Git e GitHub	Versionamento e hospedagem do código

🏗️ Estrutura e organização

O projeto foi organizado em camadas, separando as responsabilidades de controle, representação dos dados e acesso ao banco de dados.

sistema-automotivo/
├── src/
│   └── main/
│       ├── java/
│       │   └── br/com/tony/sistemaautomotivo/
│       │       ├── controller/
│       │       ├── model/
│       │       ├── repository/
│       │       └── SistemaAutomotivoApplication.java
│       │
│       └── resources/
│           ├── static/
│           │   ├── index.html
│           │   ├── script.js
│           │   └── style.css
│           └── application.properties
│
├── pom.xml
└── README.md

Organização das responsabilidades

* Controller: recebe as requisições HTTP e disponibiliza os endpoints da API.
* Model: representa as entidades e estruturas de dados do sistema.
* Repository: realiza a comunicação com o banco de dados por meio do Spring Data JPA.
* Static: contém os arquivos responsáveis pela interface web.
* SistemaAutomotivoApplication: classe principal responsável por iniciar a aplicação.

🧠 Conceitos de Programação Orientada a Objetos

Durante o desenvolvimento, foram aplicados conceitos fundamentais de orientação a objetos:

* Classes e objetos: representação das entidades Marca, Modelo e Veículo.
* Atributos: definição das características de cada entidade.
* Encapsulamento: organização e proteção dos dados por meio da estrutura das classes.
* Associação entre objetos: relacionamento entre marcas, modelos e veículos.
* Enumerações (Enum): definição dos estados possíveis de um veículo por meio de StatusVeiculo.

A estrutura foi desenvolvida de acordo com as necessidades do domínio do sistema, priorizando a organização e a separação de responsabilidades.

🔌 API REST

A aplicação disponibiliza endpoints para operações de gerenciamento dos dados.

Recurso	Endpoint
Marcas	/api/marcas
Modelos	/api/modelos
Veículos	/api/veiculos

As operações utilizam os métodos HTTP correspondentes às ações de consulta, criação, atualização e exclusão.

Também foram implementados parâmetros de consulta para filtrar os veículos de acordo com diferentes critérios, como marca, modelo, ano, status e preço.

🗄️ Banco de dados

O projeto utiliza o MySQL para armazenar as informações de forma persistente.

As principais entidades são:

* Marca: armazena as informações das marcas cadastradas.
* Modelo: armazena os modelos e sua associação com as marcas.
* Veículo: reúne os dados dos veículos, incluindo ano, cor, preço, quilometragem e situação no estoque.

Essa estrutura permite manter os relacionamentos entre os registros e organizar as informações de maneira consistente.

▶️ Como executar o projeto

Pré-requisitos

* Java JDK 21.
* MySQL 8.
* Maven.
* Git.

1. Clonar o repositório

git clone https://github.com/tonyandersonrocha-sys/sistema-automotivo.git

2. Acessar a pasta

cd sistema-automotivo

3. Configurar o banco de dados

Crie o banco de dados sistema_automotivo no MySQL e configure as credenciais de conexão no arquivo application.properties.

A senha deve ser fornecida por uma variável de ambiente chamada DB_PASSWORD, conforme a configuração do projeto.

4. Executar a aplicação

No macOS ou Linux:

export DB_PASSWORD='SUA_SENHA'
./mvnw spring-boot:run

No Windows, utilize o mvnw.cmd para executar a aplicação.

5. Acessar o sistema

Após iniciar a aplicação, acesse:

http://localhost:8080

📸 Demonstração

O sistema conta com uma interface administrativa para gerenciamento do estoque, permitindo visualizar os veículos cadastrados e acompanhar suas informações.

Vídeo de apresentação do projeto:
https://youtu.be/h2JQUIBfWPg

Apresentação profissional e portfólio:
https://www.linkedin.com/feed/update/urn:li:activity:7537709181219446784/

🤝 Agradecimentos

A realização deste projeto representa uma etapa importante do meu desenvolvimento acadêmico e profissional.

Agradeço ao professor Vitor de Jesus, pelas orientações e pelo direcionamento durante a disciplina, e à tutora Patrícia Ampese, pelo acompanhamento e suporte ao longo das atividades.

Deixo também meu agradecimento ao grupo Código Café, pela colaboração, troca de conhecimentos e contribuição durante essa jornada de aprendizagem.

A construção deste projeto foi uma oportunidade de transformar conceitos estudados em uma aplicação funcional, enfrentando desafios de desenvolvimento, integração, organização de código e persistência de dados.

👨‍💻 Autor

Tony Anderson Rocha Diniz

Estudante de Análise e Desenvolvimento de Sistemas, com interesse em desenvolvimento de software, tecnologia, programação e construção de soluções práticas.

⸻

Projeto desenvolvido para fins acadêmicos — Programação Orientada a Objetos.

Tecnologia, aprendizado e evolução contínua.
