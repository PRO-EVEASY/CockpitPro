package com.cockpitpro.app.data;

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
public final class CarSettingsDao_Impl implements CarSettingsDao {
  private final RoomDatabase __db;

  private final EntityUpsertionAdapter<CarSettings> __upsertionAdapterOfCarSettings;

  public CarSettingsDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__upsertionAdapterOfCarSettings = new EntityUpsertionAdapter<CarSettings>(new EntityInsertionAdapter<CarSettings>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `car_settings` (`driverId`,`acTempCelsius`,`fanSpeed`,`rearAcLocked`,`seatHeatLevel`,`seatVentilationLevel`,`steeringWheelHeat`,`sunroofOpen`,`phevMode`,`laneDepartureWarning`,`updatedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CarSettings entity) {
        statement.bindLong(1, entity.getDriverId());
        statement.bindLong(2, entity.getAcTempCelsius());
        statement.bindLong(3, entity.getFanSpeed());
        final int _tmp = entity.getRearAcLocked() ? 1 : 0;
        statement.bindLong(4, _tmp);
        statement.bindLong(5, entity.getSeatHeatLevel());
        statement.bindLong(6, entity.getSeatVentilationLevel());
        final int _tmp_1 = entity.getSteeringWheelHeat() ? 1 : 0;
        statement.bindLong(7, _tmp_1);
        final int _tmp_2 = entity.getSunroofOpen() ? 1 : 0;
        statement.bindLong(8, _tmp_2);
        statement.bindString(9, entity.getPhevMode());
        final int _tmp_3 = entity.getLaneDepartureWarning() ? 1 : 0;
        statement.bindLong(10, _tmp_3);
        statement.bindLong(11, entity.getUpdatedAt());
      }
    }, new EntityDeletionOrUpdateAdapter<CarSettings>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `car_settings` SET `driverId` = ?,`acTempCelsius` = ?,`fanSpeed` = ?,`rearAcLocked` = ?,`seatHeatLevel` = ?,`seatVentilationLevel` = ?,`steeringWheelHeat` = ?,`sunroofOpen` = ?,`phevMode` = ?,`laneDepartureWarning` = ?,`updatedAt` = ? WHERE `driverId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CarSettings entity) {
        statement.bindLong(1, entity.getDriverId());
        statement.bindLong(2, entity.getAcTempCelsius());
        statement.bindLong(3, entity.getFanSpeed());
        final int _tmp = entity.getRearAcLocked() ? 1 : 0;
        statement.bindLong(4, _tmp);
        statement.bindLong(5, entity.getSeatHeatLevel());
        statement.bindLong(6, entity.getSeatVentilationLevel());
        final int _tmp_1 = entity.getSteeringWheelHeat() ? 1 : 0;
        statement.bindLong(7, _tmp_1);
        final int _tmp_2 = entity.getSunroofOpen() ? 1 : 0;
        statement.bindLong(8, _tmp_2);
        statement.bindString(9, entity.getPhevMode());
        final int _tmp_3 = entity.getLaneDepartureWarning() ? 1 : 0;
        statement.bindLong(10, _tmp_3);
        statement.bindLong(11, entity.getUpdatedAt());
        statement.bindLong(12, entity.getDriverId());
      }
    });
  }

  @Override
  public Object upsert(final CarSettings settings, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __upsertionAdapterOfCarSettings.upsert(settings);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<CarSettings> observe(final long driverId) {
    final String _sql = "SELECT * FROM car_settings WHERE driverId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, driverId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"car_settings"}, new Callable<CarSettings>() {
      @Override
      @Nullable
      public CarSettings call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDriverId = CursorUtil.getColumnIndexOrThrow(_cursor, "driverId");
          final int _cursorIndexOfAcTempCelsius = CursorUtil.getColumnIndexOrThrow(_cursor, "acTempCelsius");
          final int _cursorIndexOfFanSpeed = CursorUtil.getColumnIndexOrThrow(_cursor, "fanSpeed");
          final int _cursorIndexOfRearAcLocked = CursorUtil.getColumnIndexOrThrow(_cursor, "rearAcLocked");
          final int _cursorIndexOfSeatHeatLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "seatHeatLevel");
          final int _cursorIndexOfSeatVentilationLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "seatVentilationLevel");
          final int _cursorIndexOfSteeringWheelHeat = CursorUtil.getColumnIndexOrThrow(_cursor, "steeringWheelHeat");
          final int _cursorIndexOfSunroofOpen = CursorUtil.getColumnIndexOrThrow(_cursor, "sunroofOpen");
          final int _cursorIndexOfPhevMode = CursorUtil.getColumnIndexOrThrow(_cursor, "phevMode");
          final int _cursorIndexOfLaneDepartureWarning = CursorUtil.getColumnIndexOrThrow(_cursor, "laneDepartureWarning");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final CarSettings _result;
          if (_cursor.moveToFirst()) {
            final long _tmpDriverId;
            _tmpDriverId = _cursor.getLong(_cursorIndexOfDriverId);
            final int _tmpAcTempCelsius;
            _tmpAcTempCelsius = _cursor.getInt(_cursorIndexOfAcTempCelsius);
            final int _tmpFanSpeed;
            _tmpFanSpeed = _cursor.getInt(_cursorIndexOfFanSpeed);
            final boolean _tmpRearAcLocked;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfRearAcLocked);
            _tmpRearAcLocked = _tmp != 0;
            final int _tmpSeatHeatLevel;
            _tmpSeatHeatLevel = _cursor.getInt(_cursorIndexOfSeatHeatLevel);
            final int _tmpSeatVentilationLevel;
            _tmpSeatVentilationLevel = _cursor.getInt(_cursorIndexOfSeatVentilationLevel);
            final boolean _tmpSteeringWheelHeat;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfSteeringWheelHeat);
            _tmpSteeringWheelHeat = _tmp_1 != 0;
            final boolean _tmpSunroofOpen;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfSunroofOpen);
            _tmpSunroofOpen = _tmp_2 != 0;
            final String _tmpPhevMode;
            _tmpPhevMode = _cursor.getString(_cursorIndexOfPhevMode);
            final boolean _tmpLaneDepartureWarning;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfLaneDepartureWarning);
            _tmpLaneDepartureWarning = _tmp_3 != 0;
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _result = new CarSettings(_tmpDriverId,_tmpAcTempCelsius,_tmpFanSpeed,_tmpRearAcLocked,_tmpSeatHeatLevel,_tmpSeatVentilationLevel,_tmpSteeringWheelHeat,_tmpSunroofOpen,_tmpPhevMode,_tmpLaneDepartureWarning,_tmpUpdatedAt);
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
