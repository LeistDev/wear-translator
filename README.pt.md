# Wear Translator

[English](README.md) | [Русский](README.ru.md) | [Español](README.es.md) | [Deutsch](README.de.md) | [Français](README.fr.md) | [Italiano](README.it.md) | **Português** | [中文](README.zh.md) | [日本語](README.ja.md) | [한국어](README.ko.md) | [Türkçe](README.tr.md) | [Українська](README.uk.md) | [Polski](README.pl.md) | [Bahasa Indonesia](README.id.md)

Wear Translator é um tradutor gratuito e de código aberto para smartwatches com Wear OS (requer Wear OS 3 ou mais recente). Ele funciona inteiramente no relógio: sem app no celular, sem conta, sem anúncios e sem análises. Escolha um par de idiomas, digite o texto no teclado do relógio ou dite por voz, toque em **Traduzir** e ouça o texto ou a tradução com a saída de voz do relógio.

A tradução é feita pelo Google ML Kit direto no relógio. Depois que os modelos de idioma são baixados, o app funciona sem internet.

## Capturas de tela

| Tela principal | Tradução | Configurações |
|---|---|---|
| ![Tela principal](docs/screenshots/main.png) | ![Tradução](docs/screenshots/translation.png) | ![Configurações](docs/screenshots/settings.png) |

## Recursos

- Tradução no dispositivo com Google ML Kit Translate: 59 idiomas, sem serviço na nuvem.
- Qualquer par de idiomas. As seções Favoritos e Recentes ficam no topo da lista, o botão ⇄ troca os idiomas e o idioma de origem pode ser definido como Detectar idioma (ML Kit Language Identification no dispositivo).
- Entrada de texto pelo teclado do relógio com um botão para limpar rápido, além de entrada de voz pelo reconhecimento de fala do sistema. A opção Traduzir automaticamente (desativada por padrão) manda a fala reconhecida direto para a tradução.
- A leitura em voz alta (TTS) lê o texto digitado no idioma de origem e a tradução no idioma de destino. Toque no botão de alto-falante para ouvir e de novo para parar. Trocar para o outro alto-falante substitui a reprodução; mudar o texto ou o par de idiomas, ou sair do app, interrompe a leitura.
- O modo Diálogo é uma tela separada com um botão grande para cada idioma: toque em um, fale, e a tradução aparece e é lida em voz alta automaticamente. O botão de diálogo da tela principal pode ser ocultado em Configurações.
- O histórico guarda as últimas 30 traduções bem-sucedidas no relógio. Toque em uma entrada para restaurar o par de idiomas, o texto e o resultado. A estrela salva a entrada em Traduções favoritas, e todo o histórico é apagado com um botão.
- A visualização em tela cheia mostra a tradução grande e centralizada para você mostrar a alguém.
- Os modelos de tradução são baixados automaticamente no primeiro uso (~30 MB por idioma, em qualquer rede) ou com antecedência em Configurações. Lá você pode excluir um modelo ou todos de uma vez, com confirmação. O inglês é integrado ao ML Kit. A leitura usa o sintetizador de voz do sistema e não armazena modelos no app.
- Bloco do Wear OS com dois atalhos: Traduzir (tela principal) e Diálogo.
- Retorno tátil nas ações principais (traduzir, trocar, selecionar, favoritos, leitura, erros), com chave liga/desliga e três níveis de intensidade em Configurações.
- 14 idiomas de interface: inglês, russo, espanhol, alemão, francês, italiano, português, chinês simplificado, japonês, coreano, turco, ucraniano, polonês e indonésio. Por padrão o app segue o idioma do relógio; você também pode escolher qualquer um em Configurações, e a mudança vale na hora.
- Configurações, pares de idiomas, idiomas recentes e favoritos e o histórico ficam salvos no relógio.

## Primeiros passos

1. Na tela principal, toque no idioma de origem ou de destino para escolher o par. O botão ⇄ troca os dois.
2. Digite o texto no teclado do relógio ou toque no microfone e diga uma frase.
3. Toque em Traduzir. A primeira tradução para um idioma novo baixa o modelo dele (~30 MB por idioma). Enquanto isso, aparece um indicador sem porcentagem.
4. Quando a tradução aparecer, use o botão de alto-falante para ouvir, a estrela para salvar nos favoritos ou o botão de tela cheia para ver em tamanho grande.

## Configurações

| Configuração | O que faz | Padrão |
|---|---|---|
| Botão do microfone | Mostra ou oculta o microfone na tela principal | Ativado |
| Botão de diálogo | Mostra ou oculta o botão Diálogo na tela principal | Ativado |
| Retorno tátil | Vibração curta nas ações principais | Ativado |
| Intensidade da vibração | Leve, Média ou Forte | Média |
| Traduzir automaticamente | Inicia a tradução logo após a entrada de voz | Desativado |
| Botão de leitura | Onde mostrar os alto-falantes: Entrada e tradução, Apenas entrada, Apenas tradução ou Ocultar | Entrada e tradução |
| Idioma da interface | Como no sistema ou qualquer um dos 14 idiomas; vale na hora | Como no sistema |
| Modelos baixados | Lista dos modelos baixados; permite baixar antes ou excluir | — |
| Sobre | Versão do app, privacidade, licenças e link para o código-fonte | — |

Todas as mudanças são salvas na hora.

## Modelos de tradução

O ML Kit traduz no dispositivo, então cada idioma além do inglês precisa do próprio modelo, com cerca de 30 MB. O inglês é integrado ao ML Kit e não precisa ser baixado à parte. O app não exige Wi-Fi: os modelos são baixados por Wi-Fi ou pelo roteamento do celular.

Os modelos podem ser baixados na primeira tradução ou com antecedência em Configurações → Modelos baixados. Na mesma tela você pode excluir um modelo ou todos os modelos baixados; a próxima tradução com aquele idioma baixa o modelo de novo. Excluir modelos não mexe nas configurações, no histórico nem nos favoritos.

## Privacidade

- A tradução acontece no relógio. Seu texto não é enviado a nenhum servidor.
- Sem contas, sem anúncios, sem análises e sem relatórios de falhas.
- A internet é usada só para baixar os modelos de idioma do ML Kit.
- A leitura é feita pelo sintetizador de voz do sistema do relógio; o app não envia o texto a lugar nenhum para isso.
- A entrada de voz e a leitura dependem dos serviços de voz do sistema do relógio; funcionar online ou offline depende do relógio e dos apps do sistema.

## Perguntas frequentes

**Funciona sem celular?** Sim. O Wear Translator é um app independente para o relógio e não precisa de app complementar.

**Funciona sem internet?** Sim, depois que os modelos necessários estão baixados. Entrada de voz e leitura são serviços do sistema e podem precisar de conexão, dependendo do relógio.

**Por que a entrada de voz ou a leitura não está disponível?** As duas usam os serviços do sistema do relógio. Se o relógio não tiver reconhecimento de fala ou sintetizador para aquele idioma, o app mostra um erro claro. O botão do microfone pode ser ocultado em Configurações.

**Minhas traduções são enviadas para algum lugar?** Não. A tradução roda no relógio pelo ML Kit, e o histórico e os favoritos ficam no armazenamento local.

## Instalação

Baixe o APK mais recente em [GitHub Releases](../../releases). As builds release são otimizadas com R8 e são bem mais rápidas no relógio do que as builds debug.

### Instalar em um relógio Wear OS via adb

1. Ative no relógio **Opções do desenvolvedor → Depuração ADB → Depuração sem fio**.
2. Pareie o computador com o relógio (uma vez):
   ```powershell
   adb pair WATCH_IP:PAIRING_PORT
   ```
3. Conecte usando o IP e a **porta de conexão** mostrados na Depuração sem fio:
   ```powershell
   adb connect WATCH_IP:CONNECTION_PORT
   adb devices
   ```
4. Instale o APK:
   ```powershell
   adb install -r wear-translator-vX.Y.Z.apk
   ```

O relógio e o computador precisam estar na mesma rede Wi-Fi (ou conectados pelo roteamento de um celular). É necessário Wear OS 3 ou mais recente.

Se o relógio não conectar, veja [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md); o guia passo a passo de depuração sem fio está em russo.

## Compilar do código-fonte

Requisitos: JDK 21 e Android SDK com a plataforma `android-37.1` (compileSdk 37.1).

Windows (PowerShell):
```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

Linux/macOS:
```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

O APK debug é gerado em `app/build/outputs/apk/debug/app-debug.apk`. Ele serve só para desenvolvimento: o Compose em debug fica bem mais lento no relógio, então para uso real e testes de desempenho use uma build release (`./gradlew assembleRelease`, assinada com sua chave de release ou um keystore local temporário).

Mais documentos para desenvolvedores:
- [AGENTS.md](AGENTS.md): especificação do projeto, arquitetura, regras e lista de verificação (em russo).
- [docs/CONNECT_WATCH.md](docs/CONNECT_WATCH.md): como conectar um relógio Wear OS por Wi-Fi (em russo).
- [docs/RELEASING.md](docs/RELEASING.md): segredos de assinatura e publicação de uma versão (em russo).

## Tecnologias

- Kotlin + Jetpack Compose for Wear OS Material 3
- Wear Navigation 3 (`androidx.wear.compose:compose-navigation3`)
- Blocos do Wear OS + ProtoLayout (`androidx.wear.tiles:tiles`, `androidx.wear.protolayout:protolayout`)
- Google ML Kit Translate (modelos no dispositivo) e ML Kit Language Identification (no dispositivo)
- DataStore Preferences para idiomas selecionados, configurações, idiomas recentes e favoritos e histórico com favoritos
- `RecognizerIntent` do sistema para fala em texto
- `TextToSpeech` do Android para leitura em voz alta (sem serviço na nuvem e sem permissões extras)
- `VibratorManager`/`Vibrator` do Android para retorno tátil (com controle de amplitude, se houver)

## Design

A interface usa componentes nativos do Wear OS Material 3 com uma paleta escura de alto contraste, cantos arredondados e uma chave monocromática no estilo OpenCode, inspirada no app OpenCode (fundo `#0C0C0C`, cartões `#161616`, texto `#FAFAFA`, destaque `#6B8FFF`).

Títulos, botões e rótulos usam a fonte oficial **OpenMono** (OpenMono 1.001, criada pela Anomaly a partir da Iosevka, licença SIL Open Font License 1.1). O texto normal e as traduções usam a sans-serif do sistema para que todos os idiomas apareçam direito. A licença da fonte está em [`licenses/OpenMono-OFL.txt`](licenses/OpenMono-OFL.txt) e dentro do APK, em `assets/licenses/`.

## Licença

MIT — veja [LICENSE](LICENSE).
