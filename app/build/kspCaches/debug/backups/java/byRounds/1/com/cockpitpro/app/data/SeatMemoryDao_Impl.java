package com.cockpitpro.app.data;

import android.database.Cursor;
import androidx.annotation.NonNull;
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
public final class SeatMemoryDao_Impl implements SeatMemoryDao {
  private final RoomDatabase __db;

  private final EntityUpsertionAdapter<SeatMemoryPreset> __upsertionAdapterOfSeatMemoryPreset;

  public SeatMemoryDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__upsertionAdapterOfSeatMemoryPreset = new EntityUpsertionAdapter<SeatMemoryPreset>(new EntityInsertionAdapter<SeatMemoryPreset>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT INTO `seat_memory_presets` (`driverId`,`slot`,`acTempCelsius`,`fanSpeed`,`seatHeatLevel`,`seatVentilationLevel`,`steeringWheelHeat`,`savedAt`) VALUES (?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SeatMemoryPreset entity) {
        statement.bindLong(1, entity.getDriverId());
        statement.bindLong(2, entity.getSlot());
        statement.bindLong(3, entity.getAcTempCelsius());
        statement.bindLong(4, entity.getFanSpeed());
        statement.bindLong(5, entity.getSeatHeatLevel());
        statement.bindLong(6, entity.getSeatVentilationLevel());
        final int _tmp = entity.getSteeringWheelHeat() ? 1 : 0;
        statement.bindLong(7, _tmp);
        statement.bindLong(8, entity.getSavedAt());
      }
    }, new EntityDeletionOrUpdateAdapter<SeatMemoryPreset>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE `seat_memory_presets` SET `driverId` = ?,`slot` = ?,`acTempCelsius` = ?,`fanSpeed` = ?,`seatHeatLevel` = ?,`seatVentilationLevel` = ?,`steeringWheelHeat` = ?,`savedAt` = ? WHERE `driverId` = ? AND `slot` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SeatMemoryPreset entity) {
        statement.bindLong(1, entity.getDriverId());
        statement.bindLong(2, entity.getSlot());
        statement.bindLong(3, entity.getAcTempCelsius());
        statement.bindLong(4, entity.getFanSpeed());
        statement.bindLong(5, entity.getSeatHeatLevel());
        statement.bindLong(6, entity.getSeatVentilationLevel());
        final int _tmp = entity.getSteeringWheelHeat() ? 1 : 0;
        statement.bindLong(7, _tmp);
        statement.bindLong(8, entity.getSavedAt());
        statement.bindLong(9, entity.getDriverId());
        statement.bindLong(10, entity.getSlot());
      }
    });
  }

  @Override
  public Object upsert(final SeatMemoryPreset preset,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __upsertionAdapterOfSeatMemoryPreset.upsert(preset);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<SeatMemoryPreset>> observeFor(final long driverId) {
    final String _sql = "SELECT * FROM seat_memory_presets WHERE driverId = ? ORDER BY slot ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, driverId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"seat_memory_presets"}, new Callable<List<SeatMemoryPreset>>() {
      @Override
      @NonNull
      public List<SeatMemoryPreset> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDriverId = CursorUtil.getColumnIndexOrThrow(_cursor, "driverId");
          final int _cursorIndexOfSlot = CursorUtil.getColumnIndexOrThrow(_cursor, "slot");
          final int _cursorIndexOfAcTempCelsius = CursorUtil.getColumnIndexOrThrow(_cursor, "acTempCelsius");
          final int _cursorIndexOfFanSpeed = CursorUtil.getColumnIndexOrThrow(_cursor, "fanSpeed");
          final int _cursorIndexOfSeatHeatLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "seatHeatLevel");
          final int _cursorIndexOfSeatVentilationLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "seatVentilationLevel");
          final int _cursorIndexOfSteeringWheelHeat = CursorUtil.getColumnIndexOrThrow(_cursor, "steeringWheelHeat");
          final int _cursorIndexOfSavedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "savedAt");
          final List<SeatMemoryPreset> _result = new ArrayList<SeatMemoryPreset>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SeatMemoryPreset _item;
            final long _tmpDriverId;
            _tmpDriverId = _cursor.getLong(_cursorIndexOfDriverId);
            final int _tmpSlot;
            _tmpSlot = _cursor.getInt(_cursorIndexOfSlot);
            final int _tmpAcTempCelsius;
            _tmpAcTempCelsius = _cursor.getInt(_cursorIndexOfAcTempCelsius);
            final int _tmpFanSpeed;
            _tmpFanSpeed = _cursor.getInt(_cursorIndexOfFanSpeed);
            final int _tmpSeatHeatLevel;
            _tmpSeatHeatLevel = _cursor.getInt(_cursorIndexOfSeatHeatLevel);
            final int _tmpSeatVentilationLevel;
            _tmpSeatVentilationLevel = _cursor.getInt(_cursorIndexOfSeatVentilationLevel);
            final boolean _tmpSteeringWheelHeat;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSteeringWheelHeat);
            _tmpSteeringWheelHeat = _tmp != 0;
            final long _tmpSavedAt;
            _tmpSavedAt = _cursor.getLong(_cursorIndexOfSavedAt);
            _item = new SeatMemoryPreset(_tmpDriverId,_tmpSlot,_tmpAcTempCelsius,_tmpFanSpeed,_tmpSeatHeatLevel,_tmpSeatVentilationLevel,_tmpSteeringWheelHeat,_tmpSavedAt);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
