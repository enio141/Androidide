# 📚 Documentação Técnica - Scaner

Guia técnico detalhado para desenvolvedores.

---

## 📑 Índice

1. [Diagrama de Classes](#diagrama-de-classes)
2. [Fluxo de Dados](#fluxo-de-dados)
3. [API Reference](#api-reference)
4. [Google Vision Integration](#google-vision-integration)
5. [SQLite Implementation](#sqlite-implementation)
6. [Security Considerations](#security-considerations)
7. [Performance Optimization](#performance-optimization)
8. [Testing Guide](#testing-guide)

---

## 🏛️ Diagrama de Classes

```
┌─────────────────────────────────────────────────────────────────┐
│                      MainActivity                               │
├─────────────────────────────────────────────────────────────────┤
│ - etCodigo: EditText                                           │
│ - etTipo: EditText                                             │
│ - etData: EditText                                             │
│ - etBuscar: EditText                                           │
│ - btnScan: Button                                              │
│ - btnSalvar: Button                                            │
│ - btnBuscar: Button                                            │
│ - btnImg: Button                                               │
│ - imgPreview: ImageView                                        │
│ - listaResultados: ListView                                    │
│ - db: DatabaseHelper                                           │
│ - caminhoImagemSalva: String                                   │
├─────────────────────────────────────────────────────────────────┤
│ + onCreate(savedInstanceState: Bundle): void                   │
│ + onActivityResult(requestCode, resultCode, data): void        │
│ + onRequestPermissionsResult(...): void                        │
│ - checkStoragePermission(): boolean                            │
│ - requestStoragePermission(): void                             │
│ - salvarImagemNoStorage(uri: Uri): String                      │
│ - atualizarLista(termo: String): void                          │
│ - limparCampos(): void                                         │
└─────────────────────────────────────────────────────────────────┘
                              │
                              │ usa
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                     ScannerActivity                             │
├─────────────────────────────────────────────────────────────────┤
│ - REQUEST_CODE_PERMISSIONS: int                                │
│ - REQUEST_IMAGE_CAPTURE: int                                   │
│ - imageView: ImageView                                         │
│ - textView: TextView                                           │
│ - btnClose: Button                                             │
├─────────────────────────────────────────────────────────────────┤
│ + onCreate(savedInstanceState: Bundle): void                   │
│ + onActivityResult(requestCode, resultCode, data): void        │
│ + onRequestPermissionsResult(...): void                        │
│ - abrirCamera(): void                                          │
│ - detectarCodigo(bitmap: Bitmap): void                         │
└─────────────────────────────────────────────────────────────────┘
                              │
                              │ usa
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                     DatabaseHelper                              │
├─────────────────────────────────────────────────────────────────┤
│ - DB_NAME: String = "produtos.db"                              │
│ - DB_VERSION: int = 1                                          │
│ - TABLE_NAME: String = "produtos"                              │
│ - COL_ID: String = "id"                                        │
│ - COL_CODIGO: String = "codigo"                                │
│ - COL_TIPO: String = "tipo"                                    │
│ - COL_DATA: String = "data"                                    │
│ - COL_IMAGEM: String = "caminho_imagem"                        │
├─────────────────────────────────────────────────────────────────┤
│ + constructor(context: Context)                                │
│ + onCreate(db: SQLiteDatabase): void                           │
│ + onUpgrade(db, oldVersion, newVersion): void                  │
│ + addProduto(...): boolean                                     │
│ + searchProduto(codigo: String): Cursor                        │
│ + getAllProdutos(): Cursor                                     │
└─────────────────────────────────────────────────────────────────┘
```

---

## 🔄 Fluxo de Dados

### 1. Fluxo Principal (MainActivity)

```
┌─────────┐     ┌──────────────┐     ┌──────────────┐
│  Start  │────▶│   onCreate   │────▶│  Load Layout │
└─────────┘     └──────────────┘     └──────────────┘
                                           │
                                           ▼
                                    ┌──────────────┐
                                    │ Init Database│
                                    └──────────────┘
                                           │
                                           ▼
                                    ┌──────────────┐
                                    │ Bind Views   │
                                    └──────────────┘
                                           │
                    ┌──────────────────────┼──────────────────────┐
                    ▼                      ▼                      ▼
             ┌─────────────┐       ┌─────────────┐       ┌─────────────┐
             │ Click Scan  │       │Click Salvar │       │Click Buscar │
             └─────────────┘       └─────────────┘       └─────────────┘
                    │                      │                      │
                    ▼                      ▼                      ▼
             ┌─────────────┐       ┌─────────────┐       ┌─────────────┐
             │ScannerActivity│      │addProduto() │       │searchProduto│
             └─────────────┘       └─────────────┘       └─────────────┘
```

### 2. Fluxo do Scanner

```
┌─────────┐     ┌──────────────┐     ┌──────────────┐
│  Start  │────▶│ Check Camera │────▶│ Request Perm │
└─────────┘     │   Permission │     └──────────────┘
                └──────────────┘            │
                                           ▼
                                    ┌──────────────┐
                                    │ Open Camera  │
                                    └──────────────┘
                                           │
                                           ▼
                                    ┌──────────────┐
                                    │ Capture Image│
                                    └──────────────┘
                                           │
                                           ▼
                                    ┌──────────────┐
                                    │Detect Barcode│
                                    └──────────────┘
                                           │
                          ┌────────────────┴────────────────┐
                          ▼                                 ▼
                   ┌─────────────┐                  ┌─────────────┐
                   │   Success   │                  │    Fail     │
                   └─────────────┘                  └─────────────┘
                          │                                 │
                          ▼                                 ▼
                   ┌─────────────┐                  ┌─────────────┐
                   │Return Result│                  │ Show Error  │
                   └─────────────┘                  └─────────────┘
```

### 3. Fluxo do Banco de Dados

```
┌─────────────┐     ┌──────────────┐     ┌──────────────┐
│ addProduto  │────▶│ getWritableDatabase│──▶│ ContentValues│
└─────────────┘     └──────────────┘     └──────────────┘
                                                │
                                                ▼
                                         ┌──────────────┐
                                         │  db.insert() │
                                         └──────────────┘
                                                │
                          ┌─────────────────────┴─────────────────────┐
                          ▼                                           ▼
                   ┌─────────────┐                           ┌─────────────┐
                   │ Success (>0)│                           │  Fail (-1)  │
                   └─────────────┘                           └─────────────┘
```

---

## 📖 API Reference

### MainActivity

#### Campos Privados
| Tipo | Nome | Descrição |
|------|------|-----------|
| EditText | etCodigo | Campo de código do produto |
| EditText | etTipo | Campo de tipo de mercadoria |
| EditText | etData | Campo de data |
| EditText | etBuscar | Campo de busca |
| Button | btnScan | Botão de scanner |
| Button | btnSalvar | Botão de salvar |
| Button | btnBuscar | Botão de buscar |
| Button | btnImg | Botão de imagem |
| ImageView | imgPreview | Preview da imagem |
| ListView | listaResultados | Lista de resultados |
| DatabaseHelper | db | Instância do banco de dados |
| String | caminhoImagemSalva | Path da imagem salva |

#### Métodos Públicos
| Método | Parâmetros | Retorno | Descrição |
|--------|-----------|---------|-----------|
| onCreate | Bundle | void | Inicialização da activity |
| onActivityResult | int, int, Intent | void | Processa resultados |
| onRequestPermissionsResult | String[], int[] | void | Resultado de permissões |

#### Métodos Privados
| Método | Parâmetros | Retorno | Descrição |
|--------|-----------|---------|-----------|
| checkStoragePermission | - | boolean | Verifica permissão de storage |
| requestStoragePermission | - | void | Solicita permissão |
| salvarImagemNoStorage | Uri | String | Salva imagem e retorna path |
| atualizarLista | String | void | Atualiza ListView |
| limparCampos | - | void | Limpa campos do formulário |

---

### ScannerActivity

#### Constantes
| Nome | Tipo | Valor | Descrição |
|------|------|-------|-----------|
| REQUEST_CODE_PERMISSIONS | int | 10 | Request code para permissões |
| REQUEST_IMAGE_CAPTURE | int | 11 | Request code para captura |

#### Métodos Principais

| Método | Parâmetros | Retorno | Descrição |
|--------|-----------|---------|-----------|
| abrirCamera | - | void | Abre câmera para captura |
| detectarCodigo | Bitmap | void | Processa imagem e detecta código |

---

### DatabaseHelper

#### Constantes de Banco de Dados
| Nome | Valor | Descrição |
|------|-------|-----------|
| DB_NAME | "produtos.db" | Nome do arquivo |
| DB_VERSION | 1 | Versão do schema |
| TABLE_NAME | "produtos" | Nome da tabela |

#### Métodos Públicos

| Método | Parâmetros | Retorno | Descrição |
|--------|-----------|---------|-----------|
| addProduto | String, String, String, String | boolean | Insere produto |
| searchProduto | String | Cursor | Busca produto |
| getAllProdutos | - | Cursor | Lista todos |

---

## 👁️ Google Vision Integration

### Configuração

```gradle
implementation 'com.google.android.gms:play-services-vision:20.1.3'
```

### Manifest Metadata
```xml
<meta-data 
    android:name="com.google.android.gms.vision.DEPENDENCIES" 
    android:value="barcode" />
```

### Detector Setup
```java
BarcodeDetector detector = new BarcodeDetector.Builder(context)
    .setBarcodeFormats(Barcode.ALL_FORMATS)
    .build();

if (!detector.isOperational()) {
    // Detector não disponível (download pendente)
    return;
}
```

### Formatos Suportados
- EAN-13
- EAN-8
- QR Code
- Code 39
- Code 93
- Code 128
- ITF
- UPC-A
- UPC-E
- PDF417
- AZTEC
- DATA_MATRIX

### Processamento de Frame
```java
Frame frame = new Frame.Builder()
    .setBitmap(bitmap)
    .build();

SparseArray<Barcode> barcodes = detector.detect(frame);

for (int i = 0; i < barcodes.size(); i++) {
    Barcode barcode = barcodes.valueAt(i);
    String value = barcode.displayValue;
    int format = barcode.format;
}
```

---

## 💾 SQLite Implementation

### Criação da Tabela

```java
@Override
public void onCreate(SQLiteDatabase db) {
    String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
            COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_CODIGO + " TEXT, " +
            COL_TIPO + " TEXT, " +
            COL_DATA + " TEXT, " +
            COL_IMAGEM + " TEXT)";
    db.execSQL(createTable);
}
```

### Insert Operation

```java
public boolean addProduto(String codigo, String tipo, String data, String imagemPath) {
    SQLiteDatabase db = this.getWritableDatabase();
    ContentValues contentValues = new ContentValues();
    contentValues.put(COL_CODIGO, codigo);
    contentValues.put(COL_TIPO, tipo);
    contentValues.put(COL_DATA, data);
    contentValues.put(COL_IMAGEM, imagemPath);
    
    long result = db.insert(TABLE_NAME, null, contentValues);
    return result != -1; // true se sucesso
}
```

### Query Operation

```java
public Cursor searchProduto(String codigo) {
    SQLiteDatabase db = this.getReadableDatabase();
    return db.rawQuery(
        "SELECT * FROM " + TABLE_NAME + " WHERE codigo LIKE ?", 
        new String[]{"%" + codigo + "%"}
    );
}
```

### Best Practices Implementadas
- ✅ Uso de ContentValues para inserts
- ✅ Prepared statements (evita SQL injection)
- ✅ Try-catch para tratamento de erros
- ✅ Logging de operações
- ✅ Fechamento adequado de recursos

---

## 🔒 Security Considerations

### 1. Permissões

O app solicita apenas permissões necessárias:
- `CAMERA` - Para scanner
- `READ_EXTERNAL_STORAGE` - Para selecionar imagens
- `WRITE_EXTERNAL_STORAGE` - Para salvar imagens

### 2. Storage

Imagens são salvas em:
```
/storage/emulated/0/Pictures/MeusProdutos/
```

### 3. Dados Sensíveis

- ✅ Nenhum dado sensível é armazenado
- ✅ Banco de dados local (não sincronizado)
- ✅ Sem comunicação de rede
- ✅ Sem chaves de API expostas

### 4. Input Validation

```java
if (codigo.isEmpty() || tipo.isEmpty()) {
    Toast.makeText(this, "Preencha código e tipo", Toast.LENGTH_SHORT).show();
    return;
}
```

---

## ⚡ Performance Optimization

### 1. Database

- Índices automáticos em PRIMARY KEY
- Queries otimizadas com WHERE
- Cursor management adequado

### 2. Memory

- Bitmap compression (90% JPEG)
- ImageView com dimensões fixas
- Recycling de recursos

### 3. UI Thread

- Operações de I/O em background
- Toast para feedback rápido
- ListView com ArrayAdapter simples

### 4. Build

```properties
org.gradle.daemon=true
org.gradle.parallel=true
org.gradle.caching=true
android.enableBuildCache=true
```

---

## 🧪 Testing Guide

### Testes Unitários

Localização: `app/src/test/java/`

```java
@Test
public void exemploTeste() {
    // Arrange
    DatabaseHelper db = new DatabaseHelper(context);
    
    // Act
    boolean result = db.addProduto("123", "Tipo A", "01/01/2024", "");
    
    // Assert
    assertTrue(result);
}
```

### Testes Instrumentados

Localização: `app/src/androidTest/java/`

```java
@RunWith(AndroidJUnit4.class)
public class ExampleInstrumentedTest {
    @Test
    public void useAppContext() {
        Context appContext = InstrumentationRegistry.getInstrumentation().getTargetContext();
        assertEquals("com.jrcomputergraf.scaner", appContext.getPackageName());
    }
}
```

### Comandos de Teste

```bash
# Rodar testes unitários
./gradlew test

# Rodar testes instrumentados
./gradlew connectedAndroidTest

# Rodar todos os testes
./gradlew test connectedAndroidTest
```

---

## 🐛 Debugging Tips

### 1. Logcat Filters

```bash
# Filtrar por app
adb logcat --pid=$(adb shell pidof -s com.jrcomputergraf.scaner)

# Filtrar por tag
adb logcat -s MainActivity DatabaseHelper ScannerActivity

# Nível de erro
adb logcat *:E

# Salvar log
adb logcat -d > crash_log.txt
```

### 2. Database Inspection

```bash
# Acessar database
adb shell
run-as com.jrcomputergraf.scaner
cd databases
sqlite3 produtos.db

# Comandos SQLite
SELECT * FROM produtos;
.schema produtos;
```

### 3. Layout Inspector

No Android Studio:
```
Tools → Layout Inspector
```

---

## 📊 Code Metrics

| Metrica | Valor |
|---------|-------|
| Total Classes | 3 |
| Total Methods | ~20 |
| Lines of Code | ~400 |
| Min SDK | 23 |
| Target SDK | 29 |
| Compile SDK | 29 |

---

<div align="center">

**Documentação Técnica Scaner v1.0**

Última atualização: 2024

</div>
