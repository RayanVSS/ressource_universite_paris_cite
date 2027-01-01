package fr.irif.zielonka.exemenjanvier2018gr1exo3;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * Created by zielonka on 06/01/2018.
 */


public class Annuaire extends SQLiteOpenHelper {
    //nom de table
    public static final String annuaire = "annuaire";
    //public static final String tel = "telephone";
    //noms de  colonnes
    public static final String nom = "nom";
    public static final String prenom = "prenom";
    public static final String pseudo = "pseudo";


    public static final String numero = "numero";
    public static final String note = "note";


    private String create = "create table " + annuaire + " ( " +
            "_id INTEGER PRIMARY KEY," +
            nom + " TEXT," +
            prenom + " TEXT ," +
            pseudo + " TEXT," +
            numero + " VARCHAR NOT NULL," +
            note + " VARCHAR," +
            "CHECK( nom IS NOT NULL OR prenom IS NOT NULL" +
            " OR pseudo IS NOT NULL )" +
            ");";
    /*
    private String create2 = "create table" + tel + "(" +
            "_id INTEGER PRIMARY KEY," +
            numero + " VARCHAR NOT NULL," +
            note + " VARCHAR," +
            "id_pers integer FOREIGN KEY REFERENCES " + personne +
            ");";
*/
    // le constructeur, seulement le Context et version sont petinents
    public Annuaire(Context context, int version) {
        super(context, "Annuaire", null, version);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL(create);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        if(i == i1)
            return;
        sqLiteDatabase.execSQL("drop table if exists " + annuaire + ";");
        onCreate(sqLiteDatabase);
    }
}
