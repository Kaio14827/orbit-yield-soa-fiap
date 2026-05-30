# 🛰️ API de Monitoramento Agrícola por Satélites
*Solução de monitoramento agrícola via satélite para produtividade e redução de perdas.*

Este projeto é uma **API RESTful** de alta performance, desenvolvida seguindo os princípios de **Arquitetura Orientada a Serviços (SOA) e Cibersegurança**. O foco central é o processamento de dados de sensoriamento remoto (via satélite) para entregar *insights* sobre safras, garantindo que o agricultor possa tomar decisões baseadas em dados para reduzir prejuízos e otimizar o rendimento das colheitas.

## 👥️ Desenvolvedores
- Gustavo Viega Lopes Martins **RM555885**
- Gustavo Yuji Osugi **RM555034**
- Kaio Drago Lima Souza **RM556095**
- Otávio Santos de Lima Ferrão **RM556452**
- Vitor Rivas Cardoso **RM556404**

## 🚀 Tecnologias Utilizadas
- **Java 17 | Spring Boot 3.5**
- **Spring Security** (Proteção e Auth)
- **OpenAPI/Swagger** (Documentação Interativa)
- **Lombok** (Produtividade de código)
- **Maven** (Gerenciamento de dependências)

## 🏗️ **Arquitetura do Sistema**
A solução foi desenhada para ser modular, desacoplada e interoperável, seguindo padrões de arquitetura corporativa:

- **Arquitetura RESTful:** API baseada em recursos, utilizando métodos HTTP padrão `(GET, POST)` e formato JSON para integração eficiente com outros ecossistemas (ERPs, sensores de solo, sistemas de colheita).
- **SOA (Service-Oriented Architecture):** O módulo *OrbitYield* atua como um serviço independente e reutilizável, facilitando a orquestração com outros microserviços em um ambiente de Global Solutions.
- **Camada de Persistência:** Utilização de *Spring Data JPA* com banco de dados em memória H2 para alta performance em ambiente de desenvolvimento, facilmente extensível para bancos relacionais corporativos.

## 🛡️ **Camada de Segurança e Governança**
A segurança foi tratada como um pilar fundamental e não como um componente adicional.

### 1. Controles de Acesso
- **Autenticação Obrigatória:** Implementação de `SecurityFilterChain` com padrão `Basic Auth`. Todos os endpoints da API estão protegidos por padrão (bloqueio de acesso anônimo).
- **Princípio de Privilégio Mínimo:** Apenas usuários autenticados possuem acesso aos recursos de monitoramento e análise de safra.
- **Segurança de Identidade:** Uso de `BCryptPasswordEncoder` para hashing de credenciais, garantindo que nenhuma senha sensível seja armazenada em formato legível.

### 2. Governança e Compliance
- **Alinhamento ISO 27001:** O sistema atende aos requisitos de Controle de Acesso *(Anexo A.9)*, garantindo autenticação robusta para todos os ativos de informação.
- **Privacidade (LGPD):** Implementamos práticas de proteção de dados que garantem a rastreabilidade de quem acessa as informações de monitoramento agrícola, assegurando o uso ético e controlado dos dados.

## ⚠️ **Plano de Resposta a Incidentes (NIST SP 800-61)**
O sistema conta com diretrizes para manutenção da continuidade:

- **Contenção:** Bloqueio imediato de contas suspeitas e isolamento de tráfego na rede da API.
- **Erradicação:** Auditoria de logs do *Spring Boot* para identificar vetores de ataque, seguido de correção de vulnerabilidades *(patching)*.
- **Recuperação:** Restauração do serviço a partir de snapshots validados com verificação de integridade pós-incidente.

## 🛠️ **Como Testar**
Para validar a segurança e a funcionalidade da API:

### 1. Validação da Segurança *(401 Unauthorized)*
Tente acessar os dados sem autenticação via terminal:
```bash
curl -v http://localhost:8080/api/safra
```
O sistema deve retornar obrigatoriamente 401 Unauthorized.

### 2. Validação Funcional *(200 OK)*
1. Acesse o Swagger UI: 
```bash
http://localhost:8080/swagger-ui/index.html
```

2. Clique no botão **Authorize**.
3. Insira as credenciais (`admin` / `admin123`).
4. Execute o `GET /api/safra` para visualizar os dados de produtividade protegidos.

### 3. Acesso ao Banco de Dados:
Para visualizar a estrutura e os dados armazenados em memória durante a execução da aplicação, utilize o console administrativo:

#### URL de Acesso:
```bash
http://localhost:8080/h2-console
```

#### Configurações de Conexão:
- JDBC URL:
```bash
jdbc:h2:mem:monitoramentodb
```
- Username:
```bash
sa
```
- Password:
```bash
password
```

**Nota de Segurança:** O acesso ao console do banco de dados é restrito e gerenciado pelas políticas de segurança definidas no `SecurityConfig`, garantindo que apenas usuários autorizados tenham visibilidade sobre os dados sensíveis da safra.

*Projeto desenvolvido como parte da iniciativa de Global Solutions Space Connect da FIAP.*
