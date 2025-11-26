Que ótimo! Parabéns pelo projeto e pelo nome criativo! "Oráculo Senna" é uma excelente referência que combina com o propósito de "prever" ou sugerir números com base em dados históricos.

Um bom README.md no GitHub é a porta de entrada para o seu projeto, explicando o que ele faz, como usá-lo e como contribuir.

Aqui está uma sugestão de texto para o README.md, estruturado com seções claras e profissionais:

🔮 Oráculo Senna | Mega da Virada Predictor API
🌟 Visão Geral
O Oráculo Senna é uma API REST desenvolvida em Spring Boot que fornece análises estatísticas e sugestões de números para a Mega da Virada com base em todo o histórico de sorteios passados.

A aplicação simula um "oráculo" que, através da análise de frequência, sugere uma combinação de 6 números, além de identificar tendências e números nunca sorteados.

🚀 Tecnologias
Linguagem: Java (JDK 17+)

Framework: Spring Boot (com Spring Web)

Controle de Versão: Git/GitHub

Build Tool: Maven (ou Gradle, dependendo da sua escolha)

🛠️ Estratégia de Sugestão (O Cálculo do Oráculo)
A sugestão de 6 números (o "cálculo" principal) é baseada em uma estratégia balanceada que combina tendências opostas:

3 Números "Atrasados": São selecionados os três números com a menor frequência de sorteio no histórico (baseado na teoria de que números "atrasados" podem cair).

3 Números "Quentes": São selecionados os três números com a maior frequência de sorteio no histórico (baseado na teoria da repetição de tendências).

A lista final é ordenada e retornada como a sugestão do Oráculo Senna.

⚙️ Como Executar Localmente
Para rodar a API em sua máquina local, siga os passos abaixo:

1. Pré-requisitos
Java Development Kit (JDK) 17 ou superior.

Maven ou Gradle (se usar a IDE, geralmente já vem configurado)

git clone https://github.com/Seu-Usuario/Oraculo-Senna.git
cd Oraculo-Senna

3. Executar o Projeto com Maven
Se você estiver usando Maven, utilize o comando spring-boot:run:

./mvnw spring-boot:run

