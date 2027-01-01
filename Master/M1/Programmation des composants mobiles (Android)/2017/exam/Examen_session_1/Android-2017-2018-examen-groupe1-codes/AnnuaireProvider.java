package fr.irif.zielonka.exemenjanvier2018gr1exo3;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Log;

/**
 * Created by zielonka on 06/01/2018.
 */

public class AnnuaireProvider extends ContentProvider {
    Annuaire annuaire;

    // mettre dans les strings.xml un string de votre choix dont le nom
    // est authority
    //String authority;

    @Override
    public boolean onCreate() {
        annuaire = new Annuaire(getContext(), 2);
        //authority = getContext().getResources().getString(R.string.authority);
        return true;
    }

    @Nullable
    @Override
    public Cursor query(@NonNull Uri uri, @Nullable String[] columns,
                        @Nullable String selection, @Nullable String[] selectionArgs,
                        @Nullable String sortOrder) {
        SQLiteDatabase bd = annuaire.getReadableDatabase();
        return bd.query(Annuaire.annuaire, columns, selection, selectionArgs,
                null, null, null);
    }

    @Nullable
    @Override
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Nullable
    @Override
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        SQLiteDatabase bd = annuaire.getWritableDatabase();
        long l = bd.insert(Annuaire.annuaire, null, contentValues);
        Log.d("AnnuaireProvide", "insert = " + l);
        return null;
    }

    @Override
    public int delete(@NonNull Uri uri, @Nullable String s, @Nullable String[] strings) {
        return 0;
    }

    @Override
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String s, @Nullable String[] strings) {
        return 0;
    }
}
