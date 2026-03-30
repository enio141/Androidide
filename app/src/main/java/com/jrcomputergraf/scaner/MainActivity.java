package com.jrcomputergraf.scaner;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etCodigo, etTipo, etData, etBuscar;
    private Button btnScan, btnSalvar, btnBuscar, btnImg;
    private ImageView imgPreview;
    private ListView listaResultados;
    private DatabaseHelper db;
    private String caminhoImagemSalva = "";
    private static final int REQUEST_SCAN = 100;
    private static final int REQUEST_GALLERY = 101;
    private static final int REQUEST_PERMISSIONS = 102;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            setContentView(R.layout.activity_main);
            Log.d("MainActivity", "Layout carregado com sucesso");

            // Inicializa Banco de Dados
            db = new DatabaseHelper(this);
            Log.d("MainActivity", "Database inicializado");

            // Vincular elementos
            etCodigo = findViewById(R.id.etCodigo);
            etTipo = findViewById(R.id.etTipo);
            etData = findViewById(R.id.etData);
            etBuscar = findViewById(R.id.etBuscar);
            btnScan = findViewById(R.id.btnScan);
            btnSalvar = findViewById(R.id.btnSalvar);
            btnBuscar = findViewById(R.id.btnBuscar);
            btnImg = findViewById(R.id.btnImg);
            imgPreview = findViewById(R.id.imgPreview);
            listaResultados = findViewById(R.id.listaResultados);
            Log.d("MainActivity", "Views vinculadas");

            // Data de hoje
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            etData.setText(sdf.format(new Date()));
            Log.d("MainActivity", "Data definida");

            // Botão Scanner
            btnScan.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, ScannerActivity.class);
                startActivityForResult(intent, REQUEST_SCAN);
            });

            // Botão Imagem
            btnImg.setOnClickListener(v -> {
                if (checkStoragePermission()) {
                    Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    startActivityForResult(intent, REQUEST_GALLERY);
                } else {
                    requestStoragePermission();
                }
            });

            // Botão Salvar
            btnSalvar.setOnClickListener(v -> {
                String codigo = etCodigo.getText().toString();
                String tipo = etTipo.getText().toString();
                String data = etData.getText().toString();

                if (codigo.isEmpty() || tipo.isEmpty()) {
                    Toast.makeText(this, "Preencha código e tipo", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean sucesso = db.addProduto(codigo, tipo, data, caminhoImagemSalva);
                if (sucesso) {
                    Toast.makeText(this, "Produto Salvo!", Toast.LENGTH_SHORT).show();
                    limparCampos();
                    atualizarLista("");
                } else {
                    Toast.makeText(this, "Erro ao salvar", Toast.LENGTH_SHORT).show();
                }
            });

            // Botão Buscar
            btnBuscar.setOnClickListener(v -> {
                String termo = etBuscar.getText().toString();
                atualizarLista(termo);
            });

            Log.d("MainActivity", "onComplete concluído");

        } catch (Exception e) {
            Log.e("MainActivity", "Erro onCreate: " + e.getMessage(), e);
            Toast.makeText(this, "Erro ao iniciar: " + e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }

    private boolean checkStoragePermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            return true; // Android 10+ não precisa de permissão
        }
        return ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) 
                == PackageManager.PERMISSION_GRANTED;
    }

    private void requestStoragePermission() {
        ActivityCompat.requestPermissions(this, 
            new String[]{Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE},
            REQUEST_PERMISSIONS);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_PERMISSIONS) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Permissão concedida", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Permissão negada", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_SCAN && resultCode == RESULT_OK) {
            String conteudo = data.getStringExtra("SCAN_RESULT");
            if (conteudo != null) {
                etCodigo.setText(conteudo);
            }
        } else if (requestCode == REQUEST_GALLERY && resultCode == RESULT_OK && data != null) {
            Uri selectedImage = data.getData();
            imgPreview.setImageURI(selectedImage);
            caminhoImagemSalva = salvarImagemNoStorage(selectedImage);
        }
    }

    private String salvarImagemNoStorage(Uri uri) {
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), uri);
            File storageDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "MeusProdutos");
            if (!storageDir.exists()) storageDir.mkdirs();

            String fileName = "IMG_" + System.currentTimeMillis() + ".jpg";
            File file = new File(storageDir, fileName);
            FileOutputStream out = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, out);
            out.flush();
            out.close();
            return file.getAbsolutePath();
        } catch (Exception e) {
            Log.e("MainActivity", "Erro salvar imagem", e);
            return "";
        }
    }

    private void atualizarLista(String termo) {
        try {
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1);
            
            if (db != null) {
                Cursor cursor = db.searchProduto(termo);
                if (cursor != null) {
                    if (cursor.moveToFirst()) {
                        do {
                            String tipo = cursor.getString(cursor.getColumnIndex("tipo"));
                            String cod = cursor.getString(cursor.getColumnIndex("codigo"));
                            String data = cursor.getString(cursor.getColumnIndex("data"));
                            adapter.add("[" + cod + "] " + tipo + " - " + data);
                        } while (cursor.moveToNext());
                    }
                    cursor.close();
                }
            }
            listaResultados.setAdapter(adapter);
        } catch (Exception e) {
            Log.e("MainActivity", "Erro atualizarLista", e);
        }
    }

    private void limparCampos() {
        etCodigo.setText("");
        etTipo.setText("");
        imgPreview.setImageResource(android.R.color.transparent);
        caminhoImagemSalva = "";
    }
}
