package com.gymcheckin.app.data;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile UserDao _userDao;

  private volatile CheckinDao _checkinDao;

  private volatile BodyMetricDao _bodyMetricDao;

  private volatile FitnessGoalDao _fitnessGoalDao;

  private volatile UserProfileDao _userProfileDao;

  private volatile WeeklyWorkoutPlanDao _weeklyWorkoutPlanDao;

  private volatile DailyWorkoutDao _dailyWorkoutDao;

  private volatile CustomExerciseDao _customExerciseDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(8) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `users` (`email` TEXT NOT NULL, `nome` TEXT NOT NULL, `senhaHash` TEXT NOT NULL, `senhaSalt` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`email`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `checkins` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `placeId` TEXT NOT NULL, `academiaNome` TEXT NOT NULL, `endereco` TEXT, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `distanciaMetros` REAL NOT NULL, `status` TEXT NOT NULL, `origem` TEXT NOT NULL, `dayKey` TEXT NOT NULL, `detectedAt` INTEGER NOT NULL, `suggestedAt` INTEGER, `confirmedAt` INTEGER, `createdAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `body_metrics` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `heightMeters` REAL NOT NULL, `weightKg` REAL NOT NULL, `bmi` REAL NOT NULL, `category` TEXT NOT NULL, `createdAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `fitness_goals` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `monthlyCheckinGoal` INTEGER NOT NULL, `weeklyCheckinGoal` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `user_profile` (`id` INTEGER NOT NULL, `idade` INTEGER, `genero` TEXT NOT NULL, `nivelAtividade` TEXT NOT NULL, `objetivoPrincipal` TEXT NOT NULL, `pesoMetaKg` REAL, `profilePhotoUri` TEXT, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `weekly_workout_plan` (`id` INTEGER NOT NULL, `segunda` TEXT NOT NULL, `terca` TEXT NOT NULL, `quarta` TEXT NOT NULL, `quinta` TEXT NOT NULL, `sexta` TEXT NOT NULL, `sabado` TEXT NOT NULL, `domingo` TEXT NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `daily_workouts` (`dateKey` TEXT NOT NULL, `cardioDone` INTEGER NOT NULL, `strengthDone` INTEGER NOT NULL, `waterGoalDone` INTEGER NOT NULL, `waterMlConsumed` INTEGER NOT NULL, `workoutNotes` TEXT NOT NULL, `photoUri` TEXT, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`dateKey`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `custom_exercises` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `diaSemana` TEXT NOT NULL, `nome` TEXT NOT NULL, `series` INTEGER NOT NULL, `repeticoes` TEXT NOT NULL, `createdAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'ecc1bb9c3f3f784ded897774957aee99')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `users`");
        db.execSQL("DROP TABLE IF EXISTS `checkins`");
        db.execSQL("DROP TABLE IF EXISTS `body_metrics`");
        db.execSQL("DROP TABLE IF EXISTS `fitness_goals`");
        db.execSQL("DROP TABLE IF EXISTS `user_profile`");
        db.execSQL("DROP TABLE IF EXISTS `weekly_workout_plan`");
        db.execSQL("DROP TABLE IF EXISTS `daily_workouts`");
        db.execSQL("DROP TABLE IF EXISTS `custom_exercises`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsUsers = new HashMap<String, TableInfo.Column>(5);
        _columnsUsers.put("email", new TableInfo.Column("email", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("nome", new TableInfo.Column("nome", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("senhaHash", new TableInfo.Column("senhaHash", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("senhaSalt", new TableInfo.Column("senhaSalt", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUsers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUsers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUsers = new TableInfo("users", _columnsUsers, _foreignKeysUsers, _indicesUsers);
        final TableInfo _existingUsers = TableInfo.read(db, "users");
        if (!_infoUsers.equals(_existingUsers)) {
          return new RoomOpenHelper.ValidationResult(false, "users(com.gymcheckin.app.data.UserEntity).\n"
                  + " Expected:\n" + _infoUsers + "\n"
                  + " Found:\n" + _existingUsers);
        }
        final HashMap<String, TableInfo.Column> _columnsCheckins = new HashMap<String, TableInfo.Column>(14);
        _columnsCheckins.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckins.put("placeId", new TableInfo.Column("placeId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckins.put("academiaNome", new TableInfo.Column("academiaNome", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckins.put("endereco", new TableInfo.Column("endereco", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckins.put("latitude", new TableInfo.Column("latitude", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckins.put("longitude", new TableInfo.Column("longitude", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckins.put("distanciaMetros", new TableInfo.Column("distanciaMetros", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckins.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckins.put("origem", new TableInfo.Column("origem", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckins.put("dayKey", new TableInfo.Column("dayKey", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckins.put("detectedAt", new TableInfo.Column("detectedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckins.put("suggestedAt", new TableInfo.Column("suggestedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckins.put("confirmedAt", new TableInfo.Column("confirmedAt", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCheckins.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCheckins = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCheckins = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCheckins = new TableInfo("checkins", _columnsCheckins, _foreignKeysCheckins, _indicesCheckins);
        final TableInfo _existingCheckins = TableInfo.read(db, "checkins");
        if (!_infoCheckins.equals(_existingCheckins)) {
          return new RoomOpenHelper.ValidationResult(false, "checkins(com.gymcheckin.app.data.CheckinEntity).\n"
                  + " Expected:\n" + _infoCheckins + "\n"
                  + " Found:\n" + _existingCheckins);
        }
        final HashMap<String, TableInfo.Column> _columnsBodyMetrics = new HashMap<String, TableInfo.Column>(6);
        _columnsBodyMetrics.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBodyMetrics.put("heightMeters", new TableInfo.Column("heightMeters", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBodyMetrics.put("weightKg", new TableInfo.Column("weightKg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBodyMetrics.put("bmi", new TableInfo.Column("bmi", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBodyMetrics.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBodyMetrics.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBodyMetrics = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesBodyMetrics = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoBodyMetrics = new TableInfo("body_metrics", _columnsBodyMetrics, _foreignKeysBodyMetrics, _indicesBodyMetrics);
        final TableInfo _existingBodyMetrics = TableInfo.read(db, "body_metrics");
        if (!_infoBodyMetrics.equals(_existingBodyMetrics)) {
          return new RoomOpenHelper.ValidationResult(false, "body_metrics(com.gymcheckin.app.data.BodyMetricEntity).\n"
                  + " Expected:\n" + _infoBodyMetrics + "\n"
                  + " Found:\n" + _existingBodyMetrics);
        }
        final HashMap<String, TableInfo.Column> _columnsFitnessGoals = new HashMap<String, TableInfo.Column>(4);
        _columnsFitnessGoals.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFitnessGoals.put("monthlyCheckinGoal", new TableInfo.Column("monthlyCheckinGoal", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFitnessGoals.put("weeklyCheckinGoal", new TableInfo.Column("weeklyCheckinGoal", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsFitnessGoals.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysFitnessGoals = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesFitnessGoals = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoFitnessGoals = new TableInfo("fitness_goals", _columnsFitnessGoals, _foreignKeysFitnessGoals, _indicesFitnessGoals);
        final TableInfo _existingFitnessGoals = TableInfo.read(db, "fitness_goals");
        if (!_infoFitnessGoals.equals(_existingFitnessGoals)) {
          return new RoomOpenHelper.ValidationResult(false, "fitness_goals(com.gymcheckin.app.data.FitnessGoalEntity).\n"
                  + " Expected:\n" + _infoFitnessGoals + "\n"
                  + " Found:\n" + _existingFitnessGoals);
        }
        final HashMap<String, TableInfo.Column> _columnsUserProfile = new HashMap<String, TableInfo.Column>(8);
        _columnsUserProfile.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("idade", new TableInfo.Column("idade", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("genero", new TableInfo.Column("genero", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("nivelAtividade", new TableInfo.Column("nivelAtividade", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("objetivoPrincipal", new TableInfo.Column("objetivoPrincipal", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("pesoMetaKg", new TableInfo.Column("pesoMetaKg", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("profilePhotoUri", new TableInfo.Column("profilePhotoUri", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUserProfile = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUserProfile = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUserProfile = new TableInfo("user_profile", _columnsUserProfile, _foreignKeysUserProfile, _indicesUserProfile);
        final TableInfo _existingUserProfile = TableInfo.read(db, "user_profile");
        if (!_infoUserProfile.equals(_existingUserProfile)) {
          return new RoomOpenHelper.ValidationResult(false, "user_profile(com.gymcheckin.app.data.UserProfileEntity).\n"
                  + " Expected:\n" + _infoUserProfile + "\n"
                  + " Found:\n" + _existingUserProfile);
        }
        final HashMap<String, TableInfo.Column> _columnsWeeklyWorkoutPlan = new HashMap<String, TableInfo.Column>(9);
        _columnsWeeklyWorkoutPlan.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWeeklyWorkoutPlan.put("segunda", new TableInfo.Column("segunda", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWeeklyWorkoutPlan.put("terca", new TableInfo.Column("terca", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWeeklyWorkoutPlan.put("quarta", new TableInfo.Column("quarta", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWeeklyWorkoutPlan.put("quinta", new TableInfo.Column("quinta", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWeeklyWorkoutPlan.put("sexta", new TableInfo.Column("sexta", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWeeklyWorkoutPlan.put("sabado", new TableInfo.Column("sabado", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWeeklyWorkoutPlan.put("domingo", new TableInfo.Column("domingo", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWeeklyWorkoutPlan.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWeeklyWorkoutPlan = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWeeklyWorkoutPlan = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoWeeklyWorkoutPlan = new TableInfo("weekly_workout_plan", _columnsWeeklyWorkoutPlan, _foreignKeysWeeklyWorkoutPlan, _indicesWeeklyWorkoutPlan);
        final TableInfo _existingWeeklyWorkoutPlan = TableInfo.read(db, "weekly_workout_plan");
        if (!_infoWeeklyWorkoutPlan.equals(_existingWeeklyWorkoutPlan)) {
          return new RoomOpenHelper.ValidationResult(false, "weekly_workout_plan(com.gymcheckin.app.data.WeeklyWorkoutPlanEntity).\n"
                  + " Expected:\n" + _infoWeeklyWorkoutPlan + "\n"
                  + " Found:\n" + _existingWeeklyWorkoutPlan);
        }
        final HashMap<String, TableInfo.Column> _columnsDailyWorkouts = new HashMap<String, TableInfo.Column>(8);
        _columnsDailyWorkouts.put("dateKey", new TableInfo.Column("dateKey", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyWorkouts.put("cardioDone", new TableInfo.Column("cardioDone", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyWorkouts.put("strengthDone", new TableInfo.Column("strengthDone", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyWorkouts.put("waterGoalDone", new TableInfo.Column("waterGoalDone", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyWorkouts.put("waterMlConsumed", new TableInfo.Column("waterMlConsumed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyWorkouts.put("workoutNotes", new TableInfo.Column("workoutNotes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyWorkouts.put("photoUri", new TableInfo.Column("photoUri", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDailyWorkouts.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDailyWorkouts = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDailyWorkouts = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDailyWorkouts = new TableInfo("daily_workouts", _columnsDailyWorkouts, _foreignKeysDailyWorkouts, _indicesDailyWorkouts);
        final TableInfo _existingDailyWorkouts = TableInfo.read(db, "daily_workouts");
        if (!_infoDailyWorkouts.equals(_existingDailyWorkouts)) {
          return new RoomOpenHelper.ValidationResult(false, "daily_workouts(com.gymcheckin.app.data.DailyWorkoutEntity).\n"
                  + " Expected:\n" + _infoDailyWorkouts + "\n"
                  + " Found:\n" + _existingDailyWorkouts);
        }
        final HashMap<String, TableInfo.Column> _columnsCustomExercises = new HashMap<String, TableInfo.Column>(6);
        _columnsCustomExercises.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomExercises.put("diaSemana", new TableInfo.Column("diaSemana", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomExercises.put("nome", new TableInfo.Column("nome", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomExercises.put("series", new TableInfo.Column("series", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomExercises.put("repeticoes", new TableInfo.Column("repeticoes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCustomExercises.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCustomExercises = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCustomExercises = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCustomExercises = new TableInfo("custom_exercises", _columnsCustomExercises, _foreignKeysCustomExercises, _indicesCustomExercises);
        final TableInfo _existingCustomExercises = TableInfo.read(db, "custom_exercises");
        if (!_infoCustomExercises.equals(_existingCustomExercises)) {
          return new RoomOpenHelper.ValidationResult(false, "custom_exercises(com.gymcheckin.app.data.CustomExerciseEntity).\n"
                  + " Expected:\n" + _infoCustomExercises + "\n"
                  + " Found:\n" + _existingCustomExercises);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "ecc1bb9c3f3f784ded897774957aee99", "b0125c8984733e6e28f3470ad3138fb1");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "users","checkins","body_metrics","fitness_goals","user_profile","weekly_workout_plan","daily_workouts","custom_exercises");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `users`");
      _db.execSQL("DELETE FROM `checkins`");
      _db.execSQL("DELETE FROM `body_metrics`");
      _db.execSQL("DELETE FROM `fitness_goals`");
      _db.execSQL("DELETE FROM `user_profile`");
      _db.execSQL("DELETE FROM `weekly_workout_plan`");
      _db.execSQL("DELETE FROM `daily_workouts`");
      _db.execSQL("DELETE FROM `custom_exercises`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(UserDao.class, UserDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CheckinDao.class, CheckinDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(BodyMetricDao.class, BodyMetricDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(FitnessGoalDao.class, FitnessGoalDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(UserProfileDao.class, UserProfileDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(WeeklyWorkoutPlanDao.class, WeeklyWorkoutPlanDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(DailyWorkoutDao.class, DailyWorkoutDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CustomExerciseDao.class, CustomExerciseDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public UserDao userDao() {
    if (_userDao != null) {
      return _userDao;
    } else {
      synchronized(this) {
        if(_userDao == null) {
          _userDao = new UserDao_Impl(this);
        }
        return _userDao;
      }
    }
  }

  @Override
  public CheckinDao checkinDao() {
    if (_checkinDao != null) {
      return _checkinDao;
    } else {
      synchronized(this) {
        if(_checkinDao == null) {
          _checkinDao = new CheckinDao_Impl(this);
        }
        return _checkinDao;
      }
    }
  }

  @Override
  public BodyMetricDao bodyMetricDao() {
    if (_bodyMetricDao != null) {
      return _bodyMetricDao;
    } else {
      synchronized(this) {
        if(_bodyMetricDao == null) {
          _bodyMetricDao = new BodyMetricDao_Impl(this);
        }
        return _bodyMetricDao;
      }
    }
  }

  @Override
  public FitnessGoalDao fitnessGoalDao() {
    if (_fitnessGoalDao != null) {
      return _fitnessGoalDao;
    } else {
      synchronized(this) {
        if(_fitnessGoalDao == null) {
          _fitnessGoalDao = new FitnessGoalDao_Impl(this);
        }
        return _fitnessGoalDao;
      }
    }
  }

  @Override
  public UserProfileDao userProfileDao() {
    if (_userProfileDao != null) {
      return _userProfileDao;
    } else {
      synchronized(this) {
        if(_userProfileDao == null) {
          _userProfileDao = new UserProfileDao_Impl(this);
        }
        return _userProfileDao;
      }
    }
  }

  @Override
  public WeeklyWorkoutPlanDao weeklyWorkoutPlanDao() {
    if (_weeklyWorkoutPlanDao != null) {
      return _weeklyWorkoutPlanDao;
    } else {
      synchronized(this) {
        if(_weeklyWorkoutPlanDao == null) {
          _weeklyWorkoutPlanDao = new WeeklyWorkoutPlanDao_Impl(this);
        }
        return _weeklyWorkoutPlanDao;
      }
    }
  }

  @Override
  public DailyWorkoutDao dailyWorkoutDao() {
    if (_dailyWorkoutDao != null) {
      return _dailyWorkoutDao;
    } else {
      synchronized(this) {
        if(_dailyWorkoutDao == null) {
          _dailyWorkoutDao = new DailyWorkoutDao_Impl(this);
        }
        return _dailyWorkoutDao;
      }
    }
  }

  @Override
  public CustomExerciseDao customExerciseDao() {
    if (_customExerciseDao != null) {
      return _customExerciseDao;
    } else {
      synchronized(this) {
        if(_customExerciseDao == null) {
          _customExerciseDao = new CustomExerciseDao_Impl(this);
        }
        return _customExerciseDao;
      }
    }
  }
}
