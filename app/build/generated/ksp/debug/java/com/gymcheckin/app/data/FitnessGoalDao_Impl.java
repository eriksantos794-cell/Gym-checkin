package com.gymcheckin.app.data;

import android.database.Cursor;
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
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class FitnessGoalDao_Impl implements FitnessGoalDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<FitnessGoalEntity> __insertionAdapterOfFitnessGoalEntity;

  public FitnessGoalDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfFitnessGoalEntity = new EntityInsertionAdapter<FitnessGoalEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `fitness_goals` (`id`,`monthlyCheckinGoal`,`weeklyCheckinGoal`,`createdAt`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final FitnessGoalEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getMonthlyCheckinGoal());
        statement.bindLong(3, entity.getWeeklyCheckinGoal());
        statement.bindLong(4, entity.getCreatedAt());
      }
    };
  }

  @Override
  public Object insert(final FitnessGoalEntity goal, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfFitnessGoalEntity.insert(goal);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<FitnessGoalEntity> observeLatest() {
    final String _sql = "SELECT * FROM fitness_goals ORDER BY createdAt DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"fitness_goals"}, new Callable<FitnessGoalEntity>() {
      @Override
      @Nullable
      public FitnessGoalEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfMonthlyCheckinGoal = CursorUtil.getColumnIndexOrThrow(_cursor, "monthlyCheckinGoal");
          final int _cursorIndexOfWeeklyCheckinGoal = CursorUtil.getColumnIndexOrThrow(_cursor, "weeklyCheckinGoal");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final FitnessGoalEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final int _tmpMonthlyCheckinGoal;
            _tmpMonthlyCheckinGoal = _cursor.getInt(_cursorIndexOfMonthlyCheckinGoal);
            final int _tmpWeeklyCheckinGoal;
            _tmpWeeklyCheckinGoal = _cursor.getInt(_cursorIndexOfWeeklyCheckinGoal);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new FitnessGoalEntity(_tmpId,_tmpMonthlyCheckinGoal,_tmpWeeklyCheckinGoal,_tmpCreatedAt);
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
