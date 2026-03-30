package com.jrcomputergraf.scaner;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.vision.Frame;
import com.google.android.gms.vision.barcode.Barcode;
import com.google.android.gms.vision.barcode.BarcodeDetector;

public class ScannerActivity extends AppCompatActivity {

    private static final int REQUEST_CODE_PERMISSIONS = 10;
    private static final int REQUEST_IMAGE_CAPTURE = 11;
    
    private ImageView imageView;
    private TextView textView;
    private Button btnClose;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        imageView = new ImageView(this);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setBackgroundColor(0xFF333333);
        
        textView = new TextView(this);
        textView.setTextColor(0xFF00FF00);
        textView.setTextSize(18);
        textView.setPadding(16, 16, 16, 16);
        
        btnClose = new Button(this);
        btnClose.setText("Fechar");
        btnClose.setOnClickListener(v -> finish());
        
        android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.addView(imageView, new android.widget.LinearLayout.LayoutParams(
                android.widget.LinearLayout.LayoutParams.MATCH_PARENT, 400));
        layout.addView(textView);
        layout.addView(btnClose);
        
        setContentView(layout);

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            abrirCamera();
        } else {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, REQUEST_CODE_PERMISSIONS);
        }
    }

    private void abrirCamera() {
        try {
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            startActivityForResult(intent, REQUEST_IMAGE_CAPTURE);
        } catch (Exception e) {
            Toast.makeText(this, "Câmera não disponível", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        
        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == RESULT_OK && data != null) {
            Bundle extras = data.getExtras();
            Bitmap imageBitmap = (Bitmap) extras.get("data");
            imageView.setImageBitmap(imageBitmap);
            
            if (imageBitmap != null) {
                detectarCodigo(imageBitmap);
            }
        }
    }

    private void detectarCodigo(Bitmap bitmap) {
        try {
            BarcodeDetector detector = new BarcodeDetector.Builder(this)
                    .setBarcodeFormats(Barcode.ALL_FORMATS)
                    .build();
            
            if (!detector.isOperational()) {
                textView.setText("Baixando detector... Aguarde e tente novamente.");
                return;
            }
            
            Frame frame = new Frame.Builder().setBitmap(bitmap).build();
            SparseArray<Barcode> barcodes = detector.detect(frame);
            
            if (barcodes.size() > 0 && barcodes.valueAt(0).displayValue != null) {
                String valor = barcodes.valueAt(0).displayValue;
                textView.setText("Lido: " + valor);
                
                Intent result = new Intent();
                result.putExtra("SCAN_RESULT", valor);
                setResult(RESULT_OK, result);
                finish();
            } else {
                textView.setText("Nenhum código detectado. Toque em Scan novamente.");
            }
            detector.release();
        } catch (Exception e) {
            Log.e("ScannerActivity", "Erro detectar", e);
            textView.setText("Erro: " + e.getMessage());
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CODE_PERMISSIONS && grantResults.length > 0 && 
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            abrirCamera();
        } else {
            Toast.makeText(this, "Permissão negada", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}
