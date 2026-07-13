package com.gymcheckin.app.data;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.EntityUpsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class UserProfileDao_Impl implements UserProfileDao {
  private final RoomDatabase __db;

  private final EntityUpsertionAdapter<UserProfileEntity> __upsertionAdapterOfUserProfileEntity;

  public UserProfileDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__upsertionAdapterOfUserProfileEntity = new EntityUpsertionAdapter<UserProfileEntity>(new EntityInsertionAdapter<UserProfileEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `user_profile` (`id`,`idade`,`genero`,`nivelAtividade`,`objetivoPrincipal`,`pesoMetaKg`,`profilePhotoUri`,`updatedAt`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserProfileEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getIdade() == null) {
          statement.bindNull(2);
        } else {
          statement.bindLong(2, entity.getIdade());
        }
        statement.bindString(3, entity.getGenero());
        statement.bindString(4, entity.getNivelAtividade());
        statement.bindString(5, entity.getObjetivoPrincipal());
        if (entity.getPesoMetaKg() == null) {
          statement.bindNull(6);
        } else {
          statement.bindDouble(6, entity.getPesoMetaKg());
        }
        if (entity.getProfilePhotoUri() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getProfilePhotoUri());
        }
        statement.bindLong(8, entity.getUpdatedAt());
      }
    }, new EntityDeletionOrUpdateAdapter<UserProfileEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `user_profile` SET `id` = ?,`idade` = ?,`genero` = ?,`nivelAtividade` = ?,`objetivoPrincipal` = ?,`pesoMetaKg` = ?,`profilePhotoUri` = ?,`updatedAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserProfileEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getIdade() == null) {
          statement.bindNull(2);
        } else {
          statement.bindLong(2, entity.getIdade());
        }
        statement.bindString(3, entity.getGenero());
        statement.bindString(4, entity.getNivelAtividade());
        statement.bindString(5, entity.getObjetivoPrincipal());
        if (entity.getPesoMetaKg() == null) {
          statement.bindNull(6);
        } else {
          statement.bindDouble(6, entity.getPesoMetaKg());
        }
        if (entity.getProfilePhotoUri() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getProfilePhotoUri());
        }
        statement.bindLong(8, entity.getUpdatedAt());
        statement.bindLong(9, entity.getId());
      }
    });
  }

  @Override
  public Object upsert(final UserProfileEntity profile,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __upsertionAdapterOfUserProfileEntity.upsert(profile);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<UserProfileEntity> observeProfile() {
    final String _sql = "SELECT * FROM user_profile WHERE id = 1 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"user_profile"}, new Callable<UserProfileEntity>() {
      @Override
      @Nullable
      public UserProfileEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfIdade = CursorUtil.getColumnIndexOrThrow(_cursor, "idade");
          final int _cursorIndexOfGenero = CursorUtil.getColumnIndexOrThrow(_cursor, "genero");
          final int _cursorIndexOfNivelAtividade = CursorUtil.getColumnIndexOrThrow(_cursor, "nivelAtividade");
          final int _cursorIndexOfObjetivoPrincipal = CursorUtil.getColumnIndexOrThrow(_cursor, "objetivoPrincipal");
          final int _cursorIndexOfPesoMetaKg = CursorUtil.getColumnIndexOrThrow(_cursor, "pesoMetaKg");
          final int _cursorIndexOfProfilePhotoUri = CursorUtil.getColumnIndexOrThrow(_cursor, "profilePhotoUri");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final UserProfileEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final Integer _tmpIdade;
            if (_cursor.isNull(_cursorIndexOfIdade)) {
              _tmpIdade = null;
            } else {
              _tmpIdade = _cursor.getInt(_cursorIndexOfIdade);
            }
            final String _tmpGenero;
            _tmpGenero = _cursor.getString(_cursorIndexOfGenero);
            final String _tmpNivelAtividade;
            _tmpNivelAtividade = _cursor.getString(_cursorIndexOfNivelAtividade);
            final String _tmpObjetivoPrincipal;
            _tmpObjetivoPrincipal = _cursor.getString(_cursorIndexOfObjetivoPrincipal);
            final Double _tmpPesoMetaKg;
            if (_cursor.isNull(_cursorIndexOfPesoMetaKg)) {
              _tmpPesoMetaKg = null;
            } else {
              _tmpPesoMetaKg = _cursor.getDouble(_cursorIndexOfPesoMetaKg);
            }
            final String _tmpProfilePhotoUri;
            if (_cursor.isNull(_cursorIndexOfProfilePhotoUri)) {
              _tmpProfilePhotoUri = null;
            } else {
              _tmpProfilePhotoUri = _cursor.getString(_cursorIndexOfProfilePhotoUri);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _result = new UserProfileEntity(_tmpId,_tmpIdade,_tmpGenero,_tmpNivelAtividade,_tmpObjetivoPrincipal,_tmpPesoMetaKg,_tmpProfilePhotoUri,_tmpUpdatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
