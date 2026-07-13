package com.cockpitpro.app.data;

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
  private volatile DriverDao _driverDao;

  private volatile CarSettingsDao _carSettingsDao;

  private volatile GestureDao _gestureDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `drivers` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `colorHex` TEXT NOT NULL, `avatarEmoji` TEXT NOT NULL, `isActive` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `car_settings` (`driverId` INTEGER NOT NULL, `acTempCelsius` INTEGER NOT NULL, `fanSpeed` INTEGER NOT NULL, `rearAcLocked` INTEGER NOT NULL, `seatHeatLevel` INTEGER NOT NULL, `seatVentilationLevel` INTEGER NOT NULL, `steeringWheelHeat` INTEGER NOT NULL, `sunroofOpen` INTEGER NOT NULL, `phevMode` TEXT NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`driverId`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `gesture_mappings` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `fingerCount` INTEGER NOT NULL, `direction` TEXT NOT NULL, `action` TEXT NOT NULL, `targetPackage` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '159caaa8fc4d01fc5662457d3bf77124')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `drivers`");
        db.execSQL("DROP TABLE IF EXISTS `car_settings`");
        db.execSQL("DROP TABLE IF EXISTS `gesture_mappings`");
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
        final HashMap<String, TableInfo.Column> _columnsDrivers = new HashMap<String, TableInfo.Column>(6);
        _columnsDrivers.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDrivers.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDrivers.put("colorHex", new TableInfo.Column("colorHex", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDrivers.put("avatarEmoji", new TableInfo.Column("avatarEmoji", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDrivers.put("isActive", new TableInfo.Column("isActive", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDrivers.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDrivers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDrivers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDrivers = new TableInfo("drivers", _columnsDrivers, _foreignKeysDrivers, _indicesDrivers);
        final TableInfo _existingDrivers = TableInfo.read(db, "drivers");
        if (!_infoDrivers.equals(_existingDrivers)) {
          return new RoomOpenHelper.ValidationResult(false, "drivers(com.cockpitpro.app.data.Driver).\n"
                  + " Expected:\n" + _infoDrivers + "\n"
                  + " Found:\n" + _existingDrivers);
        }
        final HashMap<String, TableInfo.Column> _columnsCarSettings = new HashMap<String, TableInfo.Column>(10);
        _columnsCarSettings.put("driverId", new TableInfo.Column("driverId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarSettings.put("acTempCelsius", new TableInfo.Column("acTempCelsius", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarSettings.put("fanSpeed", new TableInfo.Column("fanSpeed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarSettings.put("rearAcLocked", new TableInfo.Column("rearAcLocked", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarSettings.put("seatHeatLevel", new TableInfo.Column("seatHeatLevel", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarSettings.put("seatVentilationLevel", new TableInfo.Column("seatVentilationLevel", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarSettings.put("steeringWheelHeat", new TableInfo.Column("steeringWheelHeat", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarSettings.put("sunroofOpen", new TableInfo.Column("sunroofOpen", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarSettings.put("phevMode", new TableInfo.Column("phevMode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCarSettings.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCarSettings = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCarSettings = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCarSettings = new TableInfo("car_settings", _columnsCarSettings, _foreignKeysCarSettings, _indicesCarSettings);
        final TableInfo _existingCarSettings = TableInfo.read(db, "car_settings");
        if (!_infoCarSettings.equals(_existingCarSettings)) {
          return new RoomOpenHelper.ValidationResult(false, "car_settings(com.cockpitpro.app.data.CarSettings).\n"
                  + " Expected:\n" + _infoCarSettings + "\n"
                  + " Found:\n" + _existingCarSettings);
        }
        final HashMap<String, TableInfo.Column> _columnsGestureMappings = new HashMap<String, TableInfo.Column>(5);
        _columnsGestureMappings.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGestureMappings.put("fingerCount", new TableInfo.Column("fingerCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGestureMappings.put("direction", new TableInfo.Column("direction", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGestureMappings.put("action", new TableInfo.Column("action", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGestureMappings.put("targetPackage", new TableInfo.Column("targetPackage", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysGestureMappings = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesGestureMappings = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoGestureMappings = new TableInfo("gesture_mappings", _columnsGestureMappings, _foreignKeysGestureMappings, _indicesGestureMappings);
        final TableInfo _existingGestureMappings = TableInfo.read(db, "gesture_mappings");
        if (!_infoGestureMappings.equals(_existingGestureMappings)) {
          return new RoomOpenHelper.ValidationResult(false, "gesture_mappings(com.cockpitpro.app.data.GestureMapping).\n"
                  + " Expected:\n" + _infoGestureMappings + "\n"
                  + " Found:\n" + _existingGestureMappings);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "159caaa8fc4d01fc5662457d3bf77124", "6143709e61dded0fb1a547d58d4c8442");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "drivers","car_settings","gesture_mappings");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `drivers`");
      _db.execSQL("DELETE FROM `car_settings`");
      _db.execSQL("DELETE FROM `gesture_mappings`");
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
    _typeConvertersMap.put(DriverDao.class, DriverDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CarSettingsDao.class, CarSettingsDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(GestureDao.class, GestureDao_Impl.getRequiredConverters());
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
  public DriverDao driverDao() {
    if (_driverDao != null) {
      return _driverDao;
    } else {
      synchronized(this) {
        if(_driverDao == null) {
          _driverDao = new DriverDao_Impl(this);
        }
        return _driverDao;
      }
    }
  }

  @Override
  public CarSettingsDao carSettingsDao() {
    if (_carSettingsDao != null) {
      return _carSettingsDao;
    } else {
      synchronized(this) {
        if(_carSettingsDao == null) {
          _carSettingsDao = new CarSettingsDao_Impl(this);
        }
        return _carSettingsDao;
      }
    }
  }

  @Override
  public GestureDao gestureDao() {
    if (_gestureDao != null) {
      return _gestureDao;
    } else {
      synchronized(this) {
        if(_gestureDao == null) {
          _gestureDao = new GestureDao_Impl(this);
        }
        return _gestureDao;
      }
    }
  }
}
