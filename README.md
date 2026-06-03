# 🛰️ API de Monitoramento Agrícola por Satélites para Produtividade e Redução de Perdas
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

- **Arquitetura RESTful:** API baseada em recursos, utilizando métodos HTTP padrão `(GET, GET{ID}, POST, PUT, DELETE )` e formato JSON para integração eficiente com outros ecossistemas (ERPs, sensores de solo, sistemas de colheita).
- **SOA (Service-Oriented Architecture):** O módulo *OrbitYield* atua como um serviço independente e reutilizável, facilitando a orquestração com outros microserviços em um ambiente de Global Solutions.
- **Camada de Persistência:** Utilização de *Spring Data JPA* com banco de dados em memória H2 para alta performance em ambiente de desenvolvimento, facilmente extensível para bancos relacionais corporativos.

## Diagrama de Classes
```mermaid
graph TD
    %% Estilos dos componentes
    classDef main fill:#f4f4f4,stroke:#333,stroke-width:1px;
    classDef controller fill:#d1e7dd,stroke:#0f5132,stroke-width:2px;
    classDef service fill:#fff3cd,stroke:#856404,stroke-width:2px;
    classDef repo fill:#cce5ff,stroke:#004085,stroke-width:2px;
    classDef db fill:#f8d7da,stroke:#721c24,stroke-width:2px;
    classDef csv fill:#e2e3e5,stroke:#383d41,stroke-width:1px,stroke-dasharray: 5 5;

    %% Entrada do Sistema
    User((Usuário / Cliente)) -->|HTTP Request| Controller

    subgraph Camada_API [Camada de Controllers]
        Controller[MonitoramentoController / SafraController]:::controller
    end

    subgraph Camada_Servico [Camada de Serviços]
        Service[MonitoramentoService / SafraService]:::service
        LeituraService[LeituraDadosService]:::service
    end

    subgraph Camada_Dados [Persistência]
        Repo[MonitoramentoRepository / SafraRepository]:::repo
        DB[(Banco de Dados H2/MySQL)]:::db
    end

    subgraph Recursos [Pasta Resources]
        CSV1[timun_akhir.csv]:::csv
        CSV2[yield_df.csv]:::csv
    end

    %% Conexões do Fluxo
    Controller -->|Chama Métodos| Service
    Service -->|Utiliza| Repo
    Repo -->|CRUD| DB
    
    %% Fluxo de processamento de arquivos
    CSV1 -->|Leitura de Dados| LeituraService
    CSV2 -->|Leitura de Dados| LeituraService
    LeituraService -->|Persiste via| Service

    %% Notas Adicionais
    note1[Configurações: OpenApiConfig, SecurityConfig]
```
O sistema segue uma arquitetura em camadas **(Layered Architecture)**, garantindo a separação entre a exposição de dados e a lógica de persistência. O fluxo inicia-se nos *Controllers*, responsáveis pelo recebimento de requisições, e delega o processamento de regras de negócio aos *Services*. Um diferencial desta solução é o ```LeituraDadosService```, que integra os arquivos **CSV** da pasta resources ao fluxo de dados. A persistência é gerenciada via Repositories, utilizando ```DTOs``` para o tráfego seguro de informações entre as camadas e as Entidades para o mapeamento eficiente com o banco de dados.

## 🛡️ **Camada de Segurança e Governança**
A segurança foi tratada como um pilar fundamental e não como um componente adicional.

### 1. Análise de Riscos e Ameaças
- **Inteligência Agrícola:** Dados de telemetria e sensoriamento via satélite.
- **Dados de Produção:** Métricas de produtividade, histórico de safras e indicadores de perdas com os datasets (*timun_akhir.csv e yield_df.csv*).
- **Identidade:** Credenciais de usuários `(admin)` protegidas por *hashing* `(BCrypt)`.

### 2. Controles de Acesso
- **Autenticação Obrigatória:** Implementação de `SecurityFilterChain` com padrão `Basic Auth` em todos os endpoints.
<img width="953" height="404" alt="Screenshot 2026-06-03 135411" src="https://github.com/user-attachments/assets/7b13a2e9-7e4f-4b1b-938e-f0262133a680" />
<img width="1897" height="857" alt="Screenshot 2026-06-03 135256" src="https://github.com/user-attachments/assets/0bd4e48b-f136-4a8b-aa92-812c15c21239" />

- **Princípio de Privilégio Mínimo:** Acesso restrito a recursos da API apenas para usuários autenticados.
- **Segurança de Identidade:** Uso de `BCryptPasswordEncoder` para *hashing* de credenciais, garantindo que nenhuma senha sensível seja armazenada em formato legível.
<img width="802" height="311" alt="Screenshot 2026-06-03 135746" src="https://github.com/user-attachments/assets/f8e38c44-f714-4323-ab86-e8d96dab6a62" />

### 3. Governança e Compliance
- **Alinhamento ISO 27001:** O sistema atende com autenticação robusta para todos os ativos de informação.
- **Privacidade (LGPD):** Implementamos práticas de proteção de dados que garantem a rastreabilidade de quem acessa as informações de monitoramento agrícola, assegurando o uso ético e controlado dos dados.

### 4. Plano de Resposta a Incidentes (NIST SP 800-61)
O sistema conta com diretrizes para manutenção da continuidade:

- **Contenção:** Bloqueio imediato de acessos suspeitos e isolamento da rede.
- **Erradicação:** Auditoria de logs, identificação de vetores e aplicação de *patches*.
- **Recuperação:** Restauração via *snapshots* com verificação de integridade pós-incidente.

## 🛠️ **Como Testar**
Para validar a segurança e a funcionalidade da API:

### 🔗 Links de Acesso da API
1. Acesso ao **Swagger UI**:
```bash
http://localhost:8080/swagger-ui/index.html
```
2. Acesso ao **H2 Database** *(In-Memory)*:
```bash
http://localhost:8080/h2-console
```
Configurações de conexão com o banco:
- JDBC URL: `jdbc:h2:mem:monitoramentodb`
- Username: `sa`
- Password: `password`

### 1. Validação da Segurança (401 Unauthorized)
No **Swagger UI**, tente acessar os dados sem autenticação via método `GET/api/safra`, em que o servidor deverá retornar obrigatoriamente o *Erro 401 Unauthorized*, assim como mostra a imagem abaixo:

<img width="1267" height="493" alt="Screenshot 2026-06-01 143257" src="https://github.com/user-attachments/assets/d7e6db01-5d7d-4f6b-86d3-f2ecf8700fd3" />

### 2. Validação Funcional (200 OK)
Para acessar os dados com autenticação, clique no botão **Authorize**, e depois insira as credencias (`admin` / `admin123`) e por fim, execute o `GET /api/safra` para visualizar os dados de produtividade protegidos, assim como mostra a imagem abaixo:

<img width="1276" height="858" alt="Screenshot 2026-06-01 145419" src="https://github.com/user-attachments/assets/158d56d3-6f63-41c6-b5ff-4a076dc2d46f" />

**Nota de Segurança:** O acesso ao console do banco de dados é restrito e gerenciado pelas políticas de segurança definidas no `SecurityConfig`, garantindo que apenas usuários autorizados tenham visibilidade sobre os dados sensíveis da safra.


"*Desenvolvido sob o escopo da iniciativa ***Global Solutions | Space Connect da FIAP***, este trabalho é o resultado de uma imersão técnica voltada ao fomento de soluções sustentáveis para o setor espacial e agrícola.*"
