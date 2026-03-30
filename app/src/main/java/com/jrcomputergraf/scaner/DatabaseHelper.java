package com.jrcomputergraf.scaner;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "produtos.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE_NAME = "produtos";

    // Colunas
    private static final String COL_ID = "id";
    private static final String COL_CODIGO = "codigo";
    private static final String COL_TIPO = "tipo";
    private static final String COL_DATA = "data";
    private static final String COL_IMAGEM = "caminho_imagem";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
        Log.d("DatabaseHelper", "Construtor chamado");
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        Log.d("DatabaseHelper", "Criando tabela...");
        try {
            String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                    COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COL_CODIGO + " TEXT, " +
                    COL_TIPO + " TEXT, " +
                    COL_DATA + " TEXT, " +
                    COL_IMAGEM + " TEXT)";
            db.execSQL(createTable);
            Log.d("DatabaseHelper", "Tabela criada com sucesso");
        } catch (Exception e) {
            Log.e("DatabaseHelper", "Erro ao criar tabela: " + e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Log.d("DatabaseHelper", "Upgrading database from version " + oldVersion + " to " + newVersion);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // Método para adicionar produto
    public boolean addProduto(String codigo, String tipo, String data, String imagemPath) {
        try {
            SQLiteDatabase db = this.getWritableDatabase();
            Log.d("DatabaseHelper", "Database writable: " + (db != null));
            ContentValues contentValues = new ContentValues();
            contentValues.put(COL_CODIGO, codigo);
            contentValues.put(COL_TIPO, tipo);
            contentValues.put(COL_DATA, data);
            contentValues.put(COL_IMAGEM, imagemPath);

            long result = db.insert(TABLE_NAME, null, contentValues);
            Log.d("DatabaseHelper", "Insert result: " + result);
            return result != -1;
        } catch (Exception e) {
            Log.e("DatabaseHelper", "Erro addProduto: " + e.getMessage(), e);
            return false;
        }
    }

    // Método para buscar produto pelo código
    public Cursor searchProduto(String codigo) {
        try {
            SQLiteDatabase db = this.getReadableDatabase();
            return db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE codigo LIKE ?", new String[]{"%" + codigo + "%"});
        } catch (Exception e) {
            Log.e("DatabaseHelper", "Erro searchProduto: " + e.getMessage(), e);
            return null;
        }
    }

    // Método para listar tudo
    public Cursor getAllProdutos() {
        try {
            SQLiteDatabase db = this.getReadableDatabase();
            return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
        } catch (Exception e) {
            Log.e("DatabaseHelper", "Erro getAllProdutos: " + e.getMessage(), e);
            return null;
        }
    }
}