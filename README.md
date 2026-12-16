# 📱 Scaner - Gerenciador de Produtos com Scanner de Código de Barras

Aplicativo Android para gerenciamento de produtos com leitura de códigos de barras e QR Codes utilizando a câmera do dispositivo.

![Versão](https://img.shields.io/badge/versão-1.0-blue)
![SDK Mínima](https://img.shields.io/badge/minSDK-23-green)
![SDK Alvo](https://img.shields.io/badge/targetSDK-29-orange)
![Android](https://img.shields.io/badge/Android-3DDC84?logo=android&logoColor=white)

---

## 📋 Índice

- [Visão Geral](#visão-geral)
- [Funcionalidades](#funcionalidades)
- [Requisitos](#requisitos)
- [Arquitetura do Projeto](#arquitetura-do-projeto)
- [Estrutura de Pastas](#estrutura-de-pastas)
- [Configuração do Ambiente](#configuração-do-ambiente)
- [Build e Compilação](#build-e-compilação)
- [Uso da Aplicação](#uso-da-aplicação)
- [Banco de Dados](#banco-de-dados)
- [Permissões](#permissões)
- [Dependências](#dependências)
- [Solução de Problemas](#solução-de-problemas)
- [Licença](#licença)

---

## 👁️ Visão Geral

O **Scaner** é um aplicativo Android desenvolvido para facilitar o cadastro e gerenciamento de produtos através da leitura de códigos de barras e QR Codes. O app permite:

- Escanear códigos usando a câmera
- Cadastrar produtos com informações completas
- Armazenar imagens dos produtos
- Buscar e listar produtos cadastrados
- Exportar dados para planilhas

---

## ✨ Funcionalidades

### Principais
- 📷 **Scanner de Código de Barras/QR Code** - Leitura em tempo real usando Google Vision API
- 📝 **Cadastro de Produtos** - Registro com código, tipo, data e imagem
- 💾 **Armazenamento Local** - Banco de dados SQLite para persistência
- 🔍 **Busca de Produtos** - Pesquisa por código ou tipo
- 🖼️ **Preview de Imagem** - Visualização de fotos dos produtos
- 📊 **Lista de Produtos** - Exibição de todos os itens cadastrados

### Secundárias
- Data automática de cadastro
- Validação de campos obrigatórios
- Feedback visual com Toast messages
- Interface simples e intuitiva

---

## 📋 Requisitos

### Para Desenvolvimento
| Componente | Versão Mínima |
|------------|--------------|
| Android Studio | 3.5+ |
| JDK | 1.8+ |
| Gradle | 6.1.1 |
| Android SDK | 23+ |

### Para Execução
- **Android 6.0 (API 23)** ou superior
- **Câmera** funcional (para scanner)
- **Armazenamento** disponível

---

## 🏗️ Arquitetura do Projeto

O aplicativo segue o padrão **MVC (Model-View-Controller)** nativo do Android:

```
┌─────────────────────────────────────────────────────┐
│                    View (XML)                       │
│  • activity_main.xml                                │
│  • activity_scanner.xml                             │
│  • layouts, drawables, values                       │
└─────────────────────────────────────────────────────┘
                          ↕
┌─────────────────────────────────────────────────────┐
│              Controller (Activities)                │
│  • MainActivity.java - Tela principal               │
│  • ScannerActivity.java - Leitura de códigos        │
└─────────────────────────────────────────────────────┘
                          ↕
┌─────────────────────────────────────────────────────┐
│                 Model (Data)                        │
│  • DatabaseHelper.java - SQLiteOpenHelper           │
│  • Produto (dados)                                  │
└─────────────────────────────────────────────────────┘
```

---

## 📁 Estrutura de Pastas

```
Scaner/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/jrcomputergraf/scaner/
│   │   │   │   ├── MainActivity.java         # Tela principal
│   │   │   │   ├── ScannerActivity.java      # Scanner de códigos
│   │   │   │   └── DatabaseHelper.java       # Banco de dados
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   ├── activity_main.xml     # Layout principal
│   │   │   │   │   └── activity_scanner.xml  # Layout scanner
│   │   │   │   ├── drawable/                 # Recursos gráficos
│   │   │   │   ├── mipmap-*/                 # Ícones do app
│   │   │   │   └── values/
│   │   │   │       ├── colors.xml            # Cores do tema
│   │   │   │       ├── strings.xml           # Strings
│   │   │   │       └── styles.xml            # Estilos
│   │   │   └── AndroidManifest.xml           # Configurações do app
│   │   ├── test/                             # Testes unitários
│   │   └── androidTest/                      # Testes instrumentados
│   └── build.gradle                          # Dependências do app
├── gradle/
│   └── wrapper/                              # Gradle wrapper
├── build.gradle                              # Configuração do projeto
├── settings.gradle                           # Módulos do projeto
├── gradle.properties                         # Propriedades Gradle
└── README.md                                 # Esta documentação
```

---

## ⚙️ Configuração do Ambiente

### 1. Instalar Android Studio
Baixe em: [https://developer.android.com/studio](https://developer.android.com/studio)

### 2. Configurar SDK
```
File → Settings → Appearance & Behavior → System Settings → Android SDK
```
- Marque: **Android SDK Platform 29**
- Marque: **Android SDK Build-Tools**
- Marque: **Android Emulator** (opcional)

### 3. Importar Projeto
```
File → Open → Selecione a pasta /Scaner
```

### 4. Sync Gradle
Aguarde o Gradle sincronizar as dependências automaticamente.

---

## 🔨 Build e Compilação

### Via Android Studio
```
Build → Make Project
```
ou
```
Build → Build Bundle(s) / APK(s) → Build APK(s)
```

### Via Linha de Comando

```bash
# Navegue até a pasta do projeto
cd /storage/internal_new/project/Scaner

# Configure o Java (se necessário)
export JAVA_HOME=/opt/java/jdk1.8.0_212

# Build debug
./gradlew assembleDebug

# Build limpo
./gradlew clean assembleDebug

# Build release (requer assinatura)
./gradlew assembleRelease
```

### Saída do Build
- **Debug APK:** `app/build/outputs/apk/debug/app-debug.apk`
- **Release APK:** `app/build/outputs/apk/release/app-release.apk`

---

## 📖 Uso da Aplicação

### Tela Principal

```
┌────────────────────────────────────┐
│     Gerenciador de Produtos        │
├────────────────────────────────────┤
│  ┌──────────────────────────────┐  │
│  │ Novo Produto                 │  │
│  │                              │  │
│  │ Código: [________] [Scan]    │  │
│  │                              │  │
│  │ Tipo: [__________________]   │  │
│  │                              │  │
│  │ [Adicionar Foto]             │  │
│  │        [📷]                  │  │
│  │                              │  │
│  │ [Salvar Produto]             │  │
│  └──────────────────────────────┘  │
│                                    │
│  Buscar: [________] [Buscar]       │
│  ┌──────────────────────────────┐  │
│  │ • [COD] Tipo - Data          │  │
│  │ • [COD] Tipo - Data          │  │
│  └──────────────────────────────┘  │
└────────────────────────────────────┘
```

### Passo a Passo

#### 1. Cadastrar Produto
1. Abra o aplicativo
2. Toque em **"Scan"** para ler código OU digite manualmente
3. Preencha o **Tipo de Mercadoria**
4. (Opcional) Toque em **"Adicionar Foto"**
5. Toque em **"Salvar Produto"**

#### 2. Escanear Código
1. Toque em **"Scan"** na tela principal
2. Aponte a câmera para o código de barras/QR Code
3. O código será lido automaticamente
4. Toque em **"Fechar"** para retornar

#### 3. Buscar Produto
1. Digite o código ou parte dele no campo de busca
2. Toque em **"Buscar"**
3. Os resultados aparecerão na lista abaixo

#### 4. Visualizar Lista
- A lista mostra todos os produtos cadastrados
- Formato: `[CÓDIGO] Tipo - Data`

---

## 💾 Banco de Dados

### SQLite - `produtos.db`

#### Tabela: `produtos`

| Coluna | Tipo | Descrição |
|--------|------|-----------|
| `id` | INTEGER | Chave primária (auto incremento) |
| `codigo` | TEXT | Código do produto (lido ou manual) |
| `tipo` | TEXT | Tipo de mercadoria |
| `data` | TEXT | Data de cadastro (dd/MM/yyyy) |
| `caminho_imagem` | TEXT | Path da imagem no storage |

#### Schema SQL
```sql
CREATE TABLE produtos (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    codigo TEXT,
    tipo TEXT,
    data TEXT,
    caminho_imagem TEXT
);
```

### Localização do Banco
```
/data/data/com.jrcomputergraf.scaner/databases/produtos.db
```

### Métodos do DatabaseHelper

| Método | Descrição |
|--------|-----------|
| `addProduto(codigo, tipo, data, imagemPath)` | Insere novo produto |
| `searchProduto(codigo)` | Busca por código (LIKE) |
| `getAllProdutos()` | Retorna todos os produtos |

---

## 🔐 Permissões

O aplicativo requer as seguintes permissões no `AndroidManifest.xml`:

```xml
<!-- Câmera para scanner -->
<uses-permission android:name="android.permission.CAMERA" />
<uses-feature android:name="android.hardware.camera" android:required="false" />

<!-- Armazenamento para imagens -->
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />
```

### Permissões em Runtime (Android 6.0+)
O app solicita permissões de armazenamento dinamicamente quando necessário.

---

## 📦 Dependências

### Principais
```gradle
// AndroidX
implementation 'androidx.appcompat:appcompat:1.1.0'
implementation 'com.google.android.material:material:1.1.0'

// Google Vision API - Barcode Scanner
implementation 'com.google.android.gms:play-services-vision:20.1.3'
```

### Testes
```gradle
testImplementation 'junit:junit:4.+'
androidTestImplementation 'androidx.test.ext:junit:1.1.1'
androidTestImplementation 'androidx.test.espresso:espresso-core:3.2.0'
```

### Configurações de Compilação
```gradle
compileSdkVersion 29
minSdkVersion 23
targetSdkVersion 29

compileOptions {
    sourceCompatibility JavaVersion.VERSION_1_8
    targetCompatibility JavaVersion.VERSION_1_8
}
```

---

## 🔧 Solução de Problemas

### App fecha ao abrir

**Problema:** Crash imediato na inicialização

**Soluções:**
1. Verifique os logs:
   ```bash
   adb logcat | grep -i "scaner\|FATAL\|CRASH"
   ```

2. Limpe o build:
   ```bash
   ./gradlew clean
   ```

3. Reinstale o app:
   ```bash
   ./gradlew uninstallAll
   ./gradlew installDebug
   ```

4. Verifique se o tema no `AndroidManifest.xml` é:
   ```xml
   android:theme="@style/Theme.AppCompat.Light.DarkActionBar"
   ```

### Scanner não funciona

**Causas possíveis:**
- Google Vision API não disponível
- Permissão de câmera negada
- Hardware de câmera indisponível

**Solução:**
```bash
adb shell pm list packages | grep google.android.gms
```

### Banco de dados corrompido

**Solução:** Limpar dados do app
```
Configurações → Apps → Scaner → Armazenamento → Limpar Dados
```

### Erro de build - MaxPermSize

**Problema:** Incompatibilidade Java 17+

**Solução:** Use Java 8
```bash
export JAVA_HOME=/opt/java/jdk1.8.0_212
```

---

## 📝 Logs e Debug

O aplicativo possui logs em pontos estratégicos:

```java
Log.d("MainActivity", "Layout carregado com sucesso");
Log.d("DatabaseHelper", "Criando tabela...");
Log.e("ScannerActivity", "Erro detectar", e);
```

### Visualizar Logs
```bash
# Todos os logs
adb logcat

# Filtrar por tag
adb logcat -s MainActivity
adb logcat -s DatabaseHelper
adb logcat -s ScannerActivity

# Salvar logs
adb logcat -d > logs.txt
```

---

## 🚀 Melhorias Futuras

- [ ] Exportar para CSV/Excel
- [ ] Edição de produtos
- [ ] Exclusão de produtos
- [ ] Relatórios e estatísticas
- [ ] Backup na nuvem
- [ ] Múltiplos usuários
- [ ] Modo offline aprimorado
- [ ] Integração com APIs externas

---

## 📄 Licença

Este projeto foi desenvolvido para fins educacionais/comerciais internos.

---

## 👨‍💻 Desenvolvedor

**JR Computergraf**

---

## 📞 Suporte

Para dúvidas ou problemas, consulte a documentação ou verifique os logs do aplicativo.

---

## 🔄 Histórico de Versões

| Versão | Data | Mudanças |
|--------|------|----------|
| 1.0 | 2024 | Lançamento inicial |
| | | - Scanner de código de barras |
| | | - Cadastro de produtos |
| | | - Banco de dados local |
| | | - Busca e listagem |

---

<div align="center">

**Scaner v1.0** - Gerenciador de Produtos

Desenvolvido com ❤️ para Android

</div>

## Arquivos pesados (Google Drive + rclone)

Codigo e controle de versoes ficam aqui no GitHub; arquivo pesado
(ZIP, APK, video, banco) fica no Google Drive, em
`Projetos/Androidide/arquivos-pesados`, sincronizado com rclone.

Primeira vez (Termux): `pkg install rclone git`, depois `rclone config`
criando o remoto com o nome `gdrive`, e nesta pasta `chmod +x pesados.sh .githooks/pre-push && ./pesados.sh instalar`
para ativar o hook que sobe os pesados antes de cada push.

- `./pesados.sh baixar` — traz os pesados do Drive e coloca cada um no lugar
- `./pesados.sh subir` — manda os pesados novos/alterados para o Drive
- `./pesados.sh status` — lista o que esta em `arquivos-pesados/`

A lista do que esta no Drive fica em `pesados-manifest.txt` (esse arquivo
vai para o GitHub). Nada e apagado automaticamente de nenhum lado.
