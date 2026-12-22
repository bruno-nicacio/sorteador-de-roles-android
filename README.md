# Sorteador de Rolês (Android)

App Android em Kotlin que sorteia uma atividade para quando bate o tédio.
Toque em **Qualquer um**, **Em casa**, **Na rua** ou **Social**.
A mesma atividade não sai duas vezes seguidas.

## Requisitos

- Android Studio Ladybug (2024.2.1) ou mais recente
- Android SDK 35
- Celular ou emulador com Android 7.0 (API 24) ou mais recente
- Internet na primeira abertura, para baixar as dependências

## Como executar

1. Descompacte o arquivo.
2. No Android Studio, escolha **Open** e selecione a pasta `sorteador-de-roles-android`.
3. Aguarde a sincronização do Gradle. Se o Studio sugerir atualizar o plugin, pode ignorar.
4. Selecione um emulador ou conecte o celular com a depuração USB ativada.
5. Clique em **Run**.

## Gerar o APK

No menu, use **Build > Build App Bundle(s) / APK(s) > Build APK(s)**.
O arquivo fica em `app/build/outputs/apk/debug/app-debug.apk`.

## Estrutura

| Arquivo | Conteúdo |
|---------|----------|
| `app/src/main/java/.../Roles.kt` | Lista de atividades e sorteio |
| `app/src/main/java/.../MainActivity.kt` | Tela e botões |
| `app/src/main/res/layout/activity_main.xml` | Layout |

Para adicionar atividades, edite a lista `roles` em `Roles.kt`.
