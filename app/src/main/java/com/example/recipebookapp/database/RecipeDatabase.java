package com.example.recipebookapp.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.example.recipebookapp.category.CategoryDao;
import com.example.recipebookapp.conventer.IngredientsConverter;
import com.example.recipebookapp.database.favorite.Favorite;
import com.example.recipebookapp.database.favorite.FavoriteDao;

@Database(entities = {Recipe.class, Favorite.class}, version = 3, exportSchema = false)
@TypeConverters({IngredientsConverter.class})
public abstract class RecipeDatabase extends RoomDatabase {

    private static final Migration MIGRATION_1_3 = new Migration(1, 3) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            // Tworzenie nowej tabeli `favorites`
            database.execSQL("CREATE TABLE IF NOT EXISTS `favorites` (`userId` TEXT NOT NULL, `idMeal` INTEGER NOT NULL, PRIMARY KEY(`userId`, `idMeal`), FOREIGN KEY(`idMeal`) REFERENCES `recipes`(`idMeal`) ON DELETE CASCADE)");

            // Dodajemy indeks dla tabeli `favorites`
            database.execSQL("CREATE INDEX IF NOT EXISTS `index_favorites_userId_idMeal` ON `favorites` (`userId`, `idMeal`)");
        }
    };


    public abstract RecipeDao recipeDao();
    public abstract CategoryDao categoryDao();
    public abstract FavoriteDao favoriteDao();
    private static RecipeDatabase INSTANCE;

//    public static synchronized RecipeDatabase getDatabase(final Context context) {
//        if (INSTANCE == null) {
//            byte[] passphrase = SQLiteDatabase.getBytes("wL^xoJx@F9}qQAFdCYK.f2x;0-b9H".toCharArray());
//            SupportFactory factory = new SupportFactory(passphrase);
//
//            INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
//                            RecipeDatabase.class, "database.db")
//                    .createFromAsset("database.db")
//                    .addMigrations(MIGRATION_1_3)
//                    .openHelperFactory(factory)
//                    .build();
//
//        }
//        return INSTANCE;
//    }
    public static synchronized RecipeDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {

            INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            RecipeDatabase.class, "database.db")
                    .createFromAsset("database.db")
                    .addMigrations(MIGRATION_1_3)
                    .build();

        }
        return INSTANCE;
    }

//    public static synchronized RecipeDatabase getDatabase(final Context context) {
//        if (INSTANCE == null) {
//            byte[] passphrase = SQLiteDatabase.getBytes("wL^xoJx@F9}qQAFdCYK.f2x;0-b9H".toCharArray());
//            SupportFactory factory = new SupportFactory(passphrase);
//
//            // Migracja danych
//            File unencryptedDB = context.getDatabasePath("database.db");
//            File encryptedDB = context.getDatabasePath("database_encrypted.db");
//
//            if (unencryptedDB.exists()) {
//                try {
//                    SQLiteDatabase db = SQLiteDatabase.openDatabase(unencryptedDB.getAbsolutePath(), "", null, SQLiteDatabase.OPEN_READWRITE);
//                    db.rawExecSQL("ATTACH DATABASE '" + encryptedDB.getAbsolutePath() + "' AS encrypted KEY '" + new String(passphrase) + "';");
//                    db.rawExecSQL("SELECT sqlcipher_export('encrypted')");
//                    db.rawExecSQL("DETACH DATABASE encrypted;");
//
//                    db.close();
//
//                    // Usunięcie starej, nieszyfrowanej bazy danych
//                    if (!unencryptedDB.delete()) {
//                        Log.e("DatabaseMigration", "Failed to delete old database");
//                    }
//                } catch (Exception e) {
//                    Log.e("DatabaseMigration", "Error during database migration", e);
//                }
//            }
//
//            // Korzystanie z nowej, szyfrowanej bazy danych
//            INSTANCE = Room.databaseBuilder(context.getApplicationContext(), RecipeDatabase.class, encryptedDB.getName())
//                    .openHelperFactory(factory)
//                    .addMigrations(MIGRATION_1_3)
//                    .build();
//        }
//        return INSTANCE;
//    }


}
