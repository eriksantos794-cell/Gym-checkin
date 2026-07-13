package com.gymcheckin.app.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class CheckinDao_Impl implements CheckinDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CheckinEntity> __insertionAdapterOfCheckinEntity;

  private final EntityDeletionOrUpdateAdapter<CheckinEntity> __deletionAdapterOfCheckinEntity;

  private final EntityDeletionOrUpdateAdapter<CheckinEntity> __updateAdapterOfCheckinEntity;

  public CheckinDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCheckinEntity = new EntityInsertionAdapter<CheckinEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `checkins` (`id`,`placeId`,`academiaNome`,`endereco`,`latitude`,`longitude`,`distanciaMetros`,`status`,`origem`,`dayKey`,`detectedAt`,`suggestedAt`,`confirmedAt`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CheckinEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getPlaceId());
        statement.bindString(3, entity.getAcademiaNome());
        if (entity.getEndereco() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getEndereco());
        }
        statement.bindDouble(5, entity.getLatitude());
        statement.bindDouble(6, entity.getLongitude());
        statement.bindDouble(7, entity.getDistanciaMetros());
        statement.bindString(8, entity.getStatus());
        statement.bindString(9, entity.getOrigem());
        statement.bindString(10, entity.getDayKey());
        statement.bindLong(11, entity.getDetectedAt());
        if (entity.getSuggestedAt() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getSuggestedAt());
        }
        if (entity.getConfirmedAt() == null) {
          statement.bindNull(13);
        } else {
          statement.bindLong(13, entity.getConfirmedAt());
        }
        statement.bindLong(14, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfCheckinEntity = new EntityDeletionOrUpdateAdapter<CheckinEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `checkins` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CheckinEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfCheckinEntity = new EntityDeletionOrUpdateAdapter<CheckinEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `checkins` SET `id` = ?,`placeId` = ?,`academiaNome` = ?,`endereco` = ?,`latitude` = ?,`longitude` = ?,`distanciaMetros` = ?,`status` = ?,`origem` = ?,`dayKey` = ?,`detectedAt` = ?,`suggestedAt` = ?,`confirmedAt` = ?,`createdAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CheckinEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getPlaceId());
        statement.bindString(3, entity.getAcademiaNome());
        if (entity.getEndereco() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getEndereco());
        }
        statement.bindDouble(5, entity.getLatitude());
        statement.bindDouble(6, entity.getLongitude());
        statement.bindDouble(7, entity.getDistanciaMetros());
        statement.bindString(8, entity.getStatus());
        statement.bindString(9, entity.getOrigem());
        statement.bindString(10, entity.getDayKey());
        statement.bindLong(11, entity.getDetectedAt());
        if (entity.getSuggestedAt() == null) {
          statement.bindNull(12);
        } else {
          statement.bindLong(12, entity.getSuggestedAt());
        }
        if (entity.getConfirmedAt() == null) {
          statement.bindNull(13);
        } else {
          statement.bindLong(13, entity.getConfirmedAt());
        }
        statement.bindLong(14, entity.getCreatedAt());
        statement.bindLong(15, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final CheckinEntity entity, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfCheckinEntity.insertAndReturnId(entity);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final CheckinEntity entity, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfCheckinEntity.handle(entity);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final CheckinEntity entity, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfCheckinEntity.handle(entity);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<CheckinEntity>> observeAll() {
    final String _sql = "SELECT * FROM checkins ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"checkins"}, new Callable<List<CheckinEntity>>() {
      @Override
      @NonNull
      public List<CheckinEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPlaceId = CursorUtil.getColumnIndexOrThrow(_cursor, "placeId");
          final int _cursorIndexOfAcademiaNome = CursorUtil.getColumnIndexOrThrow(_cursor, "academiaNome");
          final int _cursorIndexOfEndereco = CursorUtil.getColumnIndexOrThrow(_cursor, "endereco");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfDistanciaMetros = CursorUtil.getColumnIndexOrThrow(_cursor, "distanciaMetros");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfOrigem = CursorUtil.getColumnIndexOrThrow(_cursor, "origem");
          final int _cursorIndexOfDayKey = CursorUtil.getColumnIndexOrThrow(_cursor, "dayKey");
          final int _cursorIndexOfDetectedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "detectedAt");
          final int _cursorIndexOfSuggestedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "suggestedAt");
          final int _cursorIndexOfConfirmedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "confirmedAt");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<CheckinEntity> _result = new ArrayList<CheckinEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CheckinEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpPlaceId;
            _tmpPlaceId = _cursor.getString(_cursorIndexOfPlaceId);
            final String _tmpAcademiaNome;
            _tmpAcademiaNome = _cursor.getString(_cursorIndexOfAcademiaNome);
            final String _tmpEndereco;
            if (_cursor.isNull(_cursorIndexOfEndereco)) {
              _tmpEndereco = null;
            } else {
              _tmpEndereco = _cursor.getString(_cursorIndexOfEndereco);
            }
            final double _tmpLatitude;
            _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            final double _tmpLongitude;
            _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            final float _tmpDistanciaMetros;
            _tmpDistanciaMetros = _cursor.getFloat(_cursorIndexOfDistanciaMetros);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpOrigem;
            _tmpOrigem = _cursor.getString(_cursorIndexOfOrigem);
            final String _tmpDayKey;
            _tmpDayKey = _cursor.getString(_cursorIndexOfDayKey);
            final long _tmpDetectedAt;
            _tmpDetectedAt = _cursor.getLong(_cursorIndexOfDetectedAt);
            final Long _tmpSuggestedAt;
            if (_cursor.isNull(_cursorIndexOfSuggestedAt)) {
              _tmpSuggestedAt = null;
            } else {
              _tmpSuggestedAt = _cursor.getLong(_cursorIndexOfSuggestedAt);
            }
            final Long _tmpConfirmedAt;
            if (_cursor.isNull(_cursorIndexOfConfirmedAt)) {
              _tmpConfirmedAt = null;
            } else {
              _tmpConfirmedAt = _cursor.getLong(_cursorIndexOfConfirmedAt);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new CheckinEntity(_tmpId,_tmpPlaceId,_tmpAcademiaNome,_tmpEndereco,_tmpLatitude,_tmpLongitude,_tmpDistanciaMetros,_tmpStatus,_tmpOrigem,_tmpDayKey,_tmpDetectedAt,_tmpSuggestedAt,_tmpConfirmedAt,_tmpCreatedAt);
            _result.add(_item);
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

  @Override
  public Object findById(final long id, final Continuation<? super CheckinEntity> $completion) {
    final String _sql = "SELECT * FROM checkins WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<CheckinEntity>() {
      @Override
      @Nullable
      public CheckinEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPlaceId = CursorUtil.getColumnIndexOrThrow(_cursor, "placeId");
          final int _cursorIndexOfAcademiaNome = CursorUtil.getColumnIndexOrThrow(_cursor, "academiaNome");
          final int _cursorIndexOfEndereco = CursorUtil.getColumnIndexOrThrow(_cursor, "endereco");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfDistanciaMetros = CursorUtil.getColumnIndexOrThrow(_cursor, "distanciaMetros");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfOrigem = CursorUtil.getColumnIndexOrThrow(_cursor, "origem");
          final int _cursorIndexOfDayKey = CursorUtil.getColumnIndexOrThrow(_cursor, "dayKey");
          final int _cursorIndexOfDetectedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "detectedAt");
          final int _cursorIndexOfSuggestedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "suggestedAt");
          final int _cursorIndexOfConfirmedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "confirmedAt");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final CheckinEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpPlaceId;
            _tmpPlaceId = _cursor.getString(_cursorIndexOfPlaceId);
            final String _tmpAcademiaNome;
            _tmpAcademiaNome = _cursor.getString(_cursorIndexOfAcademiaNome);
            final String _tmpEndereco;
            if (_cursor.isNull(_cursorIndexOfEndereco)) {
              _tmpEndereco = null;
            } else {
              _tmpEndereco = _cursor.getString(_cursorIndexOfEndereco);
            }
            final double _tmpLatitude;
            _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            final double _tmpLongitude;
            _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            final float _tmpDistanciaMetros;
            _tmpDistanciaMetros = _cursor.getFloat(_cursorIndexOfDistanciaMetros);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpOrigem;
            _tmpOrigem = _cursor.getString(_cursorIndexOfOrigem);
            final String _tmpDayKey;
            _tmpDayKey = _cursor.getString(_cursorIndexOfDayKey);
            final long _tmpDetectedAt;
            _tmpDetectedAt = _cursor.getLong(_cursorIndexOfDetectedAt);
            final Long _tmpSuggestedAt;
            if (_cursor.isNull(_cursorIndexOfSuggestedAt)) {
              _tmpSuggestedAt = null;
            } else {
              _tmpSuggestedAt = _cursor.getLong(_cursorIndexOfSuggestedAt);
            }
            final Long _tmpConfirmedAt;
            if (_cursor.isNull(_cursorIndexOfConfirmedAt)) {
              _tmpConfirmedAt = null;
            } else {
              _tmpConfirmedAt = _cursor.getLong(_cursorIndexOfConfirmedAt);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new CheckinEntity(_tmpId,_tmpPlaceId,_tmpAcademiaNome,_tmpEndereco,_tmpLatitude,_tmpLongitude,_tmpDistanciaMetros,_tmpStatus,_tmpOrigem,_tmpDayKey,_tmpDetectedAt,_tmpSuggestedAt,_tmpConfirmedAt,_tmpCreatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object latestForPlaceDay(final String placeId, final String dayKey,
      final Continuation<? super CheckinEntity> $completion) {
    final String _sql = "SELECT * FROM checkins WHERE placeId = ? AND dayKey = ? ORDER BY createdAt DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, placeId);
    _argIndex = 2;
    _statement.bindString(_argIndex, dayKey);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<CheckinEntity>() {
      @Override
      @Nullable
      public CheckinEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPlaceId = CursorUtil.getColumnIndexOrThrow(_cursor, "placeId");
          final int _cursorIndexOfAcademiaNome = CursorUtil.getColumnIndexOrThrow(_cursor, "academiaNome");
          final int _cursorIndexOfEndereco = CursorUtil.getColumnIndexOrThrow(_cursor, "endereco");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfDistanciaMetros = CursorUtil.getColumnIndexOrThrow(_cursor, "distanciaMetros");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfOrigem = CursorUtil.getColumnIndexOrThrow(_cursor, "origem");
          final int _cursorIndexOfDayKey = CursorUtil.getColumnIndexOrThrow(_cursor, "dayKey");
          final int _cursorIndexOfDetectedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "detectedAt");
          final int _cursorIndexOfSuggestedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "suggestedAt");
          final int _cursorIndexOfConfirmedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "confirmedAt");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final CheckinEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpPlaceId;
            _tmpPlaceId = _cursor.getString(_cursorIndexOfPlaceId);
            final String _tmpAcademiaNome;
            _tmpAcademiaNome = _cursor.getString(_cursorIndexOfAcademiaNome);
            final String _tmpEndereco;
            if (_cursor.isNull(_cursorIndexOfEndereco)) {
              _tmpEndereco = null;
            } else {
              _tmpEndereco = _cursor.getString(_cursorIndexOfEndereco);
            }
            final double _tmpLatitude;
            _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            final double _tmpLongitude;
            _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            final float _tmpDistanciaMetros;
            _tmpDistanciaMetros = _cursor.getFloat(_cursorIndexOfDistanciaMetros);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpOrigem;
            _tmpOrigem = _cursor.getString(_cursorIndexOfOrigem);
            final String _tmpDayKey;
            _tmpDayKey = _cursor.getString(_cursorIndexOfDayKey);
            final long _tmpDetectedAt;
            _tmpDetectedAt = _cursor.getLong(_cursorIndexOfDetectedAt);
            final Long _tmpSuggestedAt;
            if (_cursor.isNull(_cursorIndexOfSuggestedAt)) {
              _tmpSuggestedAt = null;
            } else {
              _tmpSuggestedAt = _cursor.getLong(_cursorIndexOfSuggestedAt);
            }
            final Long _tmpConfirmedAt;
            if (_cursor.isNull(_cursorIndexOfConfirmedAt)) {
              _tmpConfirmedAt = null;
            } else {
              _tmpConfirmedAt = _cursor.getLong(_cursorIndexOfConfirmedAt);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new CheckinEntity(_tmpId,_tmpPlaceId,_tmpAcademiaNome,_tmpEndereco,_tmpLatitude,_tmpLongitude,_tmpDistanciaMetros,_tmpStatus,_tmpOrigem,_tmpDayKey,_tmpDetectedAt,_tmpSuggestedAt,_tmpConfirmedAt,_tmpCreatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object latestConfirmedForDay(final String dayKey,
      final Continuation<? super CheckinEntity> $completion) {
    final String _sql = "SELECT * FROM checkins WHERE dayKey = ? AND status = 'CONFIRMADO' ORDER BY createdAt DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, dayKey);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<CheckinEntity>() {
      @Override
      @Nullable
      public CheckinEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPlaceId = CursorUtil.getColumnIndexOrThrow(_cursor, "placeId");
          final int _cursorIndexOfAcademiaNome = CursorUtil.getColumnIndexOrThrow(_cursor, "academiaNome");
          final int _cursorIndexOfEndereco = CursorUtil.getColumnIndexOrThrow(_cursor, "endereco");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfDistanciaMetros = CursorUtil.getColumnIndexOrThrow(_cursor, "distanciaMetros");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfOrigem = CursorUtil.getColumnIndexOrThrow(_cursor, "origem");
          final int _cursorIndexOfDayKey = CursorUtil.getColumnIndexOrThrow(_cursor, "dayKey");
          final int _cursorIndexOfDetectedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "detectedAt");
          final int _cursorIndexOfSuggestedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "suggestedAt");
          final int _cursorIndexOfConfirmedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "confirmedAt");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final CheckinEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpPlaceId;
            _tmpPlaceId = _cursor.getString(_cursorIndexOfPlaceId);
            final String _tmpAcademiaNome;
            _tmpAcademiaNome = _cursor.getString(_cursorIndexOfAcademiaNome);
            final String _tmpEndereco;
            if (_cursor.isNull(_cursorIndexOfEndereco)) {
              _tmpEndereco = null;
            } else {
              _tmpEndereco = _cursor.getString(_cursorIndexOfEndereco);
            }
            final double _tmpLatitude;
            _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            final double _tmpLongitude;
            _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            final float _tmpDistanciaMetros;
            _tmpDistanciaMetros = _cursor.getFloat(_cursorIndexOfDistanciaMetros);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpOrigem;
            _tmpOrigem = _cursor.getString(_cursorIndexOfOrigem);
            final String _tmpDayKey;
            _tmpDayKey = _cursor.getString(_cursorIndexOfDayKey);
            final long _tmpDetectedAt;
            _tmpDetectedAt = _cursor.getLong(_cursorIndexOfDetectedAt);
            final Long _tmpSuggestedAt;
            if (_cursor.isNull(_cursorIndexOfSuggestedAt)) {
              _tmpSuggestedAt = null;
            } else {
              _tmpSuggestedAt = _cursor.getLong(_cursorIndexOfSuggestedAt);
            }
            final Long _tmpConfirmedAt;
            if (_cursor.isNull(_cursorIndexOfConfirmedAt)) {
              _tmpConfirmedAt = null;
            } else {
              _tmpConfirmedAt = _cursor.getLong(_cursorIndexOfConfirmedAt);
            }
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new CheckinEntity(_tmpId,_tmpPlaceId,_tmpAcademiaNome,_tmpEndereco,_tmpLatitude,_tmpLongitude,_tmpDistanciaMetros,_tmpStatus,_tmpOrigem,_tmpDayKey,_tmpDetectedAt,_tmpSuggestedAt,_tmpConfirmedAt,_tmpCreatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
