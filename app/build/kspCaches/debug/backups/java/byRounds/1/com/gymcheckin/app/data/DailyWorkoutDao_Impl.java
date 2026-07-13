package com.gymcheckin.app.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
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
public final class DailyWorkoutDao_Impl implements DailyWorkoutDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<DailyWorkoutEntity> __insertionAdapterOfDailyWorkoutEntity;

  public DailyWorkoutDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfDailyWorkoutEntity = new EntityInsertionAdapter<DailyWorkoutEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `daily_workouts` (`dateKey`,`cardioDone`,`strengthDone`,`waterGoalDone`,`waterMlConsumed`,`workoutNotes`,`photoUri`,`updatedAt`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DailyWorkoutEntity entity) {
        statement.bindString(1, entity.getDateKey());
        final int _tmp = entity.getCardioDone() ? 1 : 0;
        statement.bindLong(2, _tmp);
        final int _tmp_1 = entity.getStrengthDone() ? 1 : 0;
        statement.bindLong(3, _tmp_1);
        final int _tmp_2 = entity.getWaterGoalDone() ? 1 : 0;
        statement.bindLong(4, _tmp_2);
        statement.bindLong(5, entity.getWaterMlConsumed());
        statement.bindString(6, entity.getWorkoutNotes());
        if (entity.getPhotoUri() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getPhotoUri());
        }
        statement.bindLong(8, entity.getUpdatedAt());
      }
    };
  }

  @Override
  public Object upsert(final DailyWorkoutEntity entity,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfDailyWorkoutEntity.insert(entity);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<DailyWorkoutEntity>> observeAll() {
    final String _sql = "SELECT * FROM daily_workouts ORDER BY dateKey DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"daily_workouts"}, new Callable<List<DailyWorkoutEntity>>() {
      @Override
      @NonNull
      public List<DailyWorkoutEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDateKey = CursorUtil.getColumnIndexOrThrow(_cursor, "dateKey");
          final int _cursorIndexOfCardioDone = CursorUtil.getColumnIndexOrThrow(_cursor, "cardioDone");
          final int _cursorIndexOfStrengthDone = CursorUtil.getColumnIndexOrThrow(_cursor, "strengthDone");
          final int _cursorIndexOfWaterGoalDone = CursorUtil.getColumnIndexOrThrow(_cursor, "waterGoalDone");
          final int _cursorIndexOfWaterMlConsumed = CursorUtil.getColumnIndexOrThrow(_cursor, "waterMlConsumed");
          final int _cursorIndexOfWorkoutNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "workoutNotes");
          final int _cursorIndexOfPhotoUri = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUri");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<DailyWorkoutEntity> _result = new ArrayList<DailyWorkoutEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DailyWorkoutEntity _item;
            final String _tmpDateKey;
            _tmpDateKey = _cursor.getString(_cursorIndexOfDateKey);
            final boolean _tmpCardioDone;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfCardioDone);
            _tmpCardioDone = _tmp != 0;
            final boolean _tmpStrengthDone;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfStrengthDone);
            _tmpStrengthDone = _tmp_1 != 0;
            final boolean _tmpWaterGoalDone;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfWaterGoalDone);
            _tmpWaterGoalDone = _tmp_2 != 0;
            final int _tmpWaterMlConsumed;
            _tmpWaterMlConsumed = _cursor.getInt(_cursorIndexOfWaterMlConsumed);
            final String _tmpWorkoutNotes;
            _tmpWorkoutNotes = _cursor.getString(_cursorIndexOfWorkoutNotes);
            final String _tmpPhotoUri;
            if (_cursor.isNull(_cursorIndexOfPhotoUri)) {
              _tmpPhotoUri = null;
            } else {
              _tmpPhotoUri = _cursor.getString(_cursorIndexOfPhotoUri);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item = new DailyWorkoutEntity(_tmpDateKey,_tmpCardioDone,_tmpStrengthDone,_tmpWaterGoalDone,_tmpWaterMlConsumed,_tmpWorkoutNotes,_tmpPhotoUri,_tmpUpdatedAt);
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
  public Object findByDate(final String dateKey,
      final Continuation<? super DailyWorkoutEntity> $completion) {
    final String _sql = "SELECT * FROM daily_workouts WHERE dateKey = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, dateKey);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<DailyWorkoutEntity>() {
      @Override
      @Nullable
      public DailyWorkoutEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDateKey = CursorUtil.getColumnIndexOrThrow(_cursor, "dateKey");
          final int _cursorIndexOfCardioDone = CursorUtil.getColumnIndexOrThrow(_cursor, "cardioDone");
          final int _cursorIndexOfStrengthDone = CursorUtil.getColumnIndexOrThrow(_cursor, "strengthDone");
          final int _cursorIndexOfWaterGoalDone = CursorUtil.getColumnIndexOrThrow(_cursor, "waterGoalDone");
          final int _cursorIndexOfWaterMlConsumed = CursorUtil.getColumnIndexOrThrow(_cursor, "waterMlConsumed");
          final int _cursorIndexOfWorkoutNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "workoutNotes");
          final int _cursorIndexOfPhotoUri = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUri");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final DailyWorkoutEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpDateKey;
            _tmpDateKey = _cursor.getString(_cursorIndexOfDateKey);
            final boolean _tmpCardioDone;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfCardioDone);
            _tmpCardioDone = _tmp != 0;
            final boolean _tmpStrengthDone;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfStrengthDone);
            _tmpStrengthDone = _tmp_1 != 0;
            final boolean _tmpWaterGoalDone;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfWaterGoalDone);
            _tmpWaterGoalDone = _tmp_2 != 0;
            final int _tmpWaterMlConsumed;
            _tmpWaterMlConsumed = _cursor.getInt(_cursorIndexOfWaterMlConsumed);
            final String _tmpWorkoutNotes;
            _tmpWorkoutNotes = _cursor.getString(_cursorIndexOfWorkoutNotes);
            final String _tmpPhotoUri;
            if (_cursor.isNull(_cursorIndexOfPhotoUri)) {
              _tmpPhotoUri = null;
            } else {
              _tmpPhotoUri = _cursor.getString(_cursorIndexOfPhotoUri);
            }
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _result = new DailyWorkoutEntity(_tmpDateKey,_tmpCardioDone,_tmpStrengthDone,_tmpWaterGoalDone,_tmpWaterMlConsumed,_tmpWorkoutNotes,_tmpPhotoUri,_tmpUpdatedAt);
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
