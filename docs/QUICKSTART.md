# 🚀 Quick Start Guide - Scaner

Guia rápido para começar a usar o aplicativo em 5 minutos.

---

## ⚡ Instalação Rápida

### Opção 1: APK Direto (Recomendado)

```bash
# 1. Compile o APK
cd /storage/internal_new/project/Scaner
export JAVA_HOME=/opt/java/jdk1.8.0_212
./gradlew assembleDebug

# 2. Instale no dispositivo
adb install app/build/outputs/apk/debug/app-debug.apk

# 3. Abra o app
adb shell am start -n com.jrcomputergraf.scaner/.MainActivity
```

### Opção 2: Android Studio

1. Abra o projeto no Android Studio
2. Conecte seu dispositivo ou inicie o emulador
3. Clique em **Run** (▶️) ou pressione `Shift + F10`

---

## 📱 Primeiro Uso

### Passo 1: Abrir o App
- Toque no ícone **Produtos Scanner**

### Passo 2: Cadastrar Primeiro Produto

```
┌─────────────────────────────────┐
│  1. Toque em "Scan"            │
│  2. Aponte para código de barras│
│  3. Preencha "Tipo de Mercadoria"│
│  4. Toque em "Salvar Produto"   │
└─────────────────────────────────┘
```

### Passo 3: Visualizar Lista
- O produto salvo aparecerá na lista abaixo

---

## 🎯 Funcionalidades Básicas

| Ação | Como Fazer |
|------|-----------|
| **Escanear código** | Toque em "Scan" |
| **Adicionar foto** | Toque em "Adicionar Foto" |
| **Salvar produto** | Preencha campos e toque em "Salvar Produto" |
| **Buscar produto** | Digite no campo e toque em "Buscar" |
| **Limpar campos** | Após salvar, campos são limpos automaticamente |

---

## 🔧 Configuração do Ambiente de Desenvolvimento

### Pré-requisitos

```bash
# Verificar Java
java -version
# Deve mostrar Java 1.8.x

# Verificar Android SDK
echo $ANDROID_HOME
```

### Variáveis de Ambiente

Adicione ao seu `~/.bashrc` ou `~/.zshrc`:

```bash
export JAVA_HOME=/opt/java/jdk1.8.0_212
export ANDROID_HOME=/opt/android-sdk
export PATH=$PATH:$JAVA_HOME/bin:$ANDROID_HOME/tools:$ANDROID_HOME/platform-tools
```

---

## 📦 Comandos Úteis

### Build

```bash
# Build debug
./gradlew assembleDebug

# Build limpo
./gradlew clean assembleDebug

# Build release
./gradlew assembleRelease
```

### Instalação

```bash
# Instalar debug
adb install app/build/outputs/apk/debug/app-debug.apk

# Instalar release
adb install app/build/outputs/apk/release/app-release.apk

# Reinstalar (atualizar)
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

### Desinstalação

```bash
# Desinstalar
adb uninstall com.jrcomputergraf.scaner

# Limpar dados
adb shell pm clear com.jrcomputergraf.scaner
```

### Logs

```bash
# Ver logs em tempo real
adb logcat

# Filtrar por app
adb logcat --pid=$(adb shell pidof -s com.jrcomputergraf.scaner)

# Salvar logs
adb logcat -d > logs.txt
```

---

## 🐛 Problemas Comuns

### "App fecha ao abrir"

```bash
# 1. Limpar dados do app
adb shell pm clear com.jrcomputergraf.scaner

# 2. Reinstalar
./gradlew clean installDebug
```

### "Java não encontrado"

```bash
# Configurar JAVA_HOME
export JAVA_HOME=/opt/java/jdk1.8.0_212

# Verificar
java -version
```

### "Gradle build lento"

```bash
# Usar daemon e cache
./gradlew assembleDebug --daemon --build-cache

# Ou editar gradle.properties
org.gradle.daemon=true
org.gradle.parallel=true
org.gradle.caching=true
```

### "Dispositivo não detectado"

```bash
# Verificar dispositivos conectados
adb devices

# Reiniciar adb
adb kill-server
adb start-server
adb devices
```

---

## 📁 Estrutura de Arquivos Importantes

```
/storage/internal_new/project/Scaner/
├── app/
│   ├── build/outputs/apk/debug/    # APK gerado
│   ├── src/main/java/.../          # Código fonte
│   └── src/main/res/               # Recursos (layouts, strings)
├── build.gradle                     # Configuração do projeto
├── app/build.gradle                 # Configuração do app
└── README.md                        # Documentação completa
```

---

## 🎓 Próximos Passos

1. ✅ Leia o [README.md](../README.md) para visão geral
2. ✅ Consulte [TECHNICAL_DOCS.md](./TECHNICAL_DOCS.md) para detalhes técnicos
3. ✅ Explore o código em `app/src/main/java/`
4. ✅ Modifique e teste suas próprias funcionalidades

---

## 📞 Suporte Rápido

| Problema | Solução |
|----------|---------|
| Build falha | `./gradlew clean` |
| App crasha | Verifique `adb logcat` |
| Scanner não funciona | Verifique permissão de câmera |
| Banco de dados erro | Limpe dados do app |

---

<div align="center">

**Quick Start - Scaner v1.0**

Tempo estimado: 5 minutos

</div>
