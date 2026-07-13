# Gym Check-In - Starter Corrigido

Projeto Android em Kotlin/Jetpack Compose para validar o MVP do app **Gym Check-In**.

## Correção desta versão

Esta versão foi ajustada para ambientes que estão usando **Gradle 8.2**, evitando o erro:

```text
Minimum supported Gradle version is 8.9. Current version is 8.2
```

Alterações aplicadas:

- Android Gradle Plugin: `8.2.2`
- Kotlin: `1.9.22`
- KSP: `1.9.22-1.0.17`
- Compose Compiler: `1.5.10`
- Leitura da `PLACES_API_KEY` pelo `local.properties`
- Imagem de abertura incluída em `drawable-nodpi/gym_checkin_hero.png`

## O que já existe

- Nome do app: **Gym Check-In**
- Tela inicial/login com a imagem enviada
- Cadastro com nome, e-mail e senha
- Login com e-mail e senha
- Senha salva como hash local para MVP
- Acesso com biometria após sessão salva
- Botão visual para cadastro com Google
- Tela principal com monitoramento por localização
- Busca automática da academia próxima via Google Places
- Permanência mínima de 10 minutos
- Notificação para confirmar ou ignorar check-in
- Histórico local com Room Database

## Como abrir

1. Extraia o ZIP em uma pasta nova.
2. Não copie por cima da pasta antiga.
3. Abra o Android Studio.
4. Clique em **File > Open**.
5. Selecione a pasta raiz `Gym_CheckIn_Starter_Corrigido`.
6. Clique em **Trust Project**.
7. Aguarde o Gradle Sync.

## Configurar Places API

Na raiz do projeto, crie ou edite o arquivo `local.properties`.

Se o Android Studio já criou uma linha `sdk.dir`, mantenha essa linha e adicione abaixo:

```properties
PLACES_API_KEY=SUA_CHAVE_GOOGLE_PLACES
```

No Google Cloud, a chave precisa ter a **Places API (New)** habilitada.

## Observações

- O botão Google está preparado visualmente. A autenticação real com Google precisa de Firebase Authentication ou Credential Manager.
- Este app não faz check-in oficial no Wellhub.
- Ele registra um check-in pessoal confirmado pelo usuário, baseado em localização.


## Atualização da tela de login

- Tela de login simplificada e menos poluída
- Visual inspirado na referência enviada pelo usuário
- Ícones modernos com Material Icons
- Sessão do usuário permanece salva no aparelho
- Se o usuário já estiver autenticado, o app abre direto na tela principal


## Atualização do login e dashboard

- Tela de login focada apenas em acesso
- Botão separado para **Cadastrar**
- Botão **Cadastrar com Google** com ícone visual
- Sessão do usuário permanece salva
- Dashboard com gráfico de rosca em percentual
- Percentual calculado por **dias com check-in confirmado / total de dias do mês atual**
- Cards com visualização de check-ins **semanais** e **mensais**


## Atualização visual e nova tela de IMC

- Login com botões menores e alinhados à paleta azul/roxo
- Inclusão do ícone visual do app na interface
- Dashboard redesenhado com a mesma identidade do login
- Removida a área textual de permissões e API do dashboard
- Inclusão de dados fictícios para o layout inicial do dashboard
- Gráfico de rosca, gráfico de linha e gráfico de barras
- Nova tela **Meu IMC**
- Cadastro de altura e peso
- Cálculo do IMC
- Exibição da classificação e data do registro
- Histórico local das medições


## Próxima versão entregue

Esta versão adiciona:

- Tela de abertura do app com animação simples
- Logo visual do Gym Check-In na interface
- Ícone vetorial do aplicativo
- Dashboard com navegação inferior profissional
- Separação das áreas: Dashboard, Meu IMC e Histórico
- Editor de metas semanais e mensais
- Indicadores fictícios para deixar o layout mais completo
- Progresso mensal considerando a meta definida pelo usuário
- Melhor organização visual dos cards


## Correção aplicada

Corrigido erro de compilação:

```text
Unresolved reference: weight
```

O problema ocorria porque `Modifier.weight(1f)` estava dentro da função `MetricInfoCard`, fora do escopo direto de um `Row`.  
Agora o `Modifier.weight(1f)` é passado pela chamada da função, dentro do `Row`, e a função recebe `modifier: Modifier = Modifier`.


## Correção RegisterScreen

Corrigido erro de compilação:

```text
Unresolved reference: width
```

Causa:
faltava o import:

```kotlin
import androidx.compose.foundation.layout.width
```


## Dashboard V2

Melhorias aplicadas:

- Removida exibição de "Welcome back" e botão "Sair" no topo do dashboard.
- Card do mês agora exibe o mês atual e a quantidade total de dias.
- Card da semana agora exibe a quantidade de semanas do mês atual.
- Progresso de meta usa check-ins realizados no mês atual x dias totais do mês.
- Sequência exibe a quantidade de check-ins consecutivos.
- Botão de configuração no topo para abrir perfil do usuário, IMC e metas.
- Perfil exibe último IMC, classificação, altura, peso e data de atualização.
- Card de Cardio com ícone de corrida e gráfico; ao tocar, exibe os dias de cardio.
- Card de Força com percentual de musculação x dias de check-in.
- Check-ins da semana com gráfico da semana atual e filtro para semanas anteriores.
