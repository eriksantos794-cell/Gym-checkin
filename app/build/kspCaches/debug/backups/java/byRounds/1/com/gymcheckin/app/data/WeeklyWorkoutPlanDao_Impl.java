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
public final class WeeklyWorkoutPlanDao_Impl implements WeeklyWorkoutPlanDao {
  private final RoomDatabase __db;

  private final EntityUpsertionAdapter<WeeklyWorkoutPlanEntity> __upsertionAdapterOfWeeklyWorkoutPlanEntity;

  public WeeklyWorkoutPlanDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__upsertionAdapterOfWeeklyWorkoutPlanEntity = new EntityUpsertionAdapter<WeeklyWorkoutPlanEntity>(new EntityInsertionAdapter<WeeklyWorkoutPlanEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `weekly_workout_plan` (`id`,`segunda`,`terca`,`quarta`,`quinta`,`sexta`,`sabado`,`domingo`,`updatedAt`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final WeeklyWorkoutPlanEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getSegunda());
        statement.bindString(3, entity.getTerca());
        statement.bindString(4, entity.getQuarta());
        statement.bindString(5, entity.getQuinta());
        statement.bindString(6, entity.getSexta());
        statement.bindString(7, entity.getSabado());
        statement.bindString(8, entity.getDomingo());
        statement.bindLong(9, entity.getUpdatedAt());
      }
    }, new EntityDeletionOrUpdateAdapter<WeeklyWorkoutPlanEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `weekly_workout_plan` SET `id` = ?,`segunda` = ?,`terca` = ?,`quarta` = ?,`quinta` = ?,`sexta` = ?,`sabado` = ?,`domingo` = ?,`updatedAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final WeeklyWorkoutPlanEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getSegunda());
        statement.bindString(3, entity.getTerca());
        statement.bindString(4, entity.getQuarta());
        statement.bindString(5, entity.getQuinta());
        statement.bindString(6, entity.getSexta());
        statement.bindString(7, entity.getSabado());
        statement.bindString(8, entity.getDomingo());
        statement.bindLong(9, entity.getUpdatedAt());
        statement.bindLong(10, entity.getId());
      }
    });
  }

  @Override
  public Object upsert(final WeeklyWorkoutPlanEntity plan,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __upsertionAdapterOfWeeklyWorkoutPlanEntity.upsert(plan);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<WeeklyWorkoutPlanEntity> observePlan() {
    final String _sql = "SELECT * FROM weekly_workout_plan WHERE id = 1 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"weekly_workout_plan"}, new Callable<WeeklyWorkoutPlanEntity>() {
      @Override
      @Nullable
      public WeeklyWorkoutPlanEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSegunda = CursorUtil.getColumnIndexOrThrow(_cursor, "segunda");
          final int _cursorIndexOfTerca = CursorUtil.getColumnIndexOrThrow(_cursor, "terca");
          final int _cursorIndexOfQuarta = CursorUtil.getColumnIndexOrThrow(_cursor, "quarta");
          final int _cursorIndexOfQuinta = CursorUtil.getColumnIndexOrThrow(_cursor, "quinta");
          final int _cursorIndexOfSexta = CursorUtil.getColumnIndexOrThrow(_cursor, "sexta");
          final int _cursorIndexOfSabado = CursorUtil.getColumnIndexOrThrow(_cursor, "sabado");
          final int _cursorIndexOfDomingo = CursorUtil.getColumnIndexOrThrow(_cursor, "domingo");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final WeeklyWorkoutPlanEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpSegunda;
            _tmpSegunda = _cursor.getString(_cursorIndexOfSegunda);
            final String _tmpTerca;
            _tmpTerca = _cursor.getString(_cursorIndexOfTerca);
            final String _tmpQuarta;
            _tmpQuarta = _cursor.getString(_cursorIndexOfQuarta);
            final String _tmpQuinta;
            _tmpQuinta = _cursor.getString(_cursorIndexOfQuinta);
            final String _tmpSexta;
            _tmpSexta = _cursor.getString(_cursorIndexOfSexta);
            final String _tmpSabado;
            _tmpSabado = _cursor.getString(_cursorIndexOfSabado);
            final String _tmpDomingo;
            _tmpDomingo = _cursor.getString(_cursorIndexOfDomingo);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _result = new WeeklyWorkoutPlanEntity(_tmpId,_tmpSegunda,_tmpTerca,_tmpQuarta,_tmpQuinta,_tmpSexta,_tmpSabado,_tmpDomingo,_tmpUpdatedAt);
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
