Documento de Descrição do Sistema: FortalMed
Disciplina: Análise e Desenvolvimento de Sistemas
Equipe: Gabriel Damasceno Venancio e Enzo Linhares Brasil

1. Propósito do Sistema
O FortalMed nasceu da necessidade de simplificar a gestão de dados essenciais em ambientes hospitalares e clínicas médicas de pequeno e médio porte em Fortaleza. O objetivo central é oferecer uma interface ágil para o controle de dois pilares fundamentais da saúde: o corpo clínico (Médicos) e o registro de usuários (Pacientes).

Diferente de sistemas legados complexos, o FortalMed foca na integridade dos dados e na facilidade de navegação, permitindo que recepcionistas e administradores realizem operações de CRUD (Criação, Consulta, Atualização e Deleção) de forma segura e intuitiva.

2. Principais Funcionalidades
O sistema foi estruturado em módulos independentes, mas integrados, oferecendo:
    • Gestão de Pacientes: Cadastro completo utilizando o CPF como identificador único, garantindo que não haja duplicidade de registros.
    • Gestão de Médicos: Controle de profissionais por CRM e Especialidade, permitindo a rápida localização de especialistas dentro da unidade.
    • Persistência em Nuvem: Integração direta com banco de dados PostgreSQL (via Supabase), garantindo que os dados não fiquem restritos a uma máquina local, simulando um ambiente de produção real.
    • Navegação Integrada: Sistema de troca de contexto entre telas que otimiza o fluxo de trabalho do usuário.

3. Principais Usuários
    1. Recepcionistas: Responsáveis pela entrada de novos pacientes e consulta rápida de registros existentes.
    2. Administradores Hospitalares: Atuam na manutenção do cadastro de médicos, atualizando especialidades ou removendo registros quando necessário.

4. Justificativa Técnica (Padrões de Projeto)

Para garantir a qualidade de software exigida, aplicamos os seguintes padrões:

4.1 Padrões GRASP
    • Controller: Implementado através das classes MedicoController e PacienteController. Elas funcionam como intermediárias, recebendo os eventos da interface Swing e coordenando a lógica de negócio antes de enviar para o banco.
    • Creator: Os Controllers assumem a responsabilidade de instanciar os objetos de modelo (Medico e Paciente), pois possuem os dados necessários vindos da View para a inicialização correta desses objetos.
4.2 Padrões GoF (Gang of Four)
    • Singleton: Aplicado na classe ConexaoBanco. Como o sistema utiliza um banco em nuvem (Supabase), é vital garantir que exista apenas uma única instância de conexão ativa para evitar consumo excessivo de recursos e latência desnecessária.
    • Facade: A classe FortalMedFacade serve como uma interface simplificada para o subsistema de dados. Os controladores não precisam conhecer as queries SQL ou as regras do JDBC; eles apenas solicitam a operação à Fachada, que resolve a complexidade interna.

5. Conclusão
O FortalMed não é apenas um exercício acadêmico de CRUD, mas um estudo prático de como padrões de projeto consagrados (GoF e GRASP) podem ser aplicados para criar um software robusto, escalável e de fácil manutenção, preparado para integração com tecnologias modernas de banco de dados em nuvem.
