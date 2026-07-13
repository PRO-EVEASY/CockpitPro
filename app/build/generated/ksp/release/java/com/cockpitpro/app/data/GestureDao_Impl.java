package com.cockpitpro.app.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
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
public final class GestureDao_Impl implements GestureDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<GestureMapping> __insertionAdapterOfGestureMapping;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<GestureMapping> __deletionAdapterOfGestureMapping;

  public GestureDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfGestureMapping = new EntityInsertionAdapter<GestureMapping>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `gesture_mappings` (`id`,`fingerCount`,`direction`,`action`,`targetPackage`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final GestureMapping entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getFingerCount());
        final String _tmp = __converters.fromDirection(entity.getDirection());
        statement.bindString(3, _tmp);
        final String _tmp_1 = __converters.fromAction(entity.getAction());
        statement.bindString(4, _tmp_1);
        if (entity.getTargetPackage() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getTargetPackage());
        }
      }
    };
    this.__deletionAdapterOfGestureMapping = new EntityDeletionOrUpdateAdapter<GestureMapping>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `gesture_mappings` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final GestureMapping entity) {
        statement.bindLong(1, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final GestureMapping mapping, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfGestureMapping.insertAndReturnId(mapping);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final GestureMapping mapping, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfGestureMapping.handle(mapping);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<GestureMapping>> observeAll() {
    final String _sql = "SELECT * FROM gesture_mappings ORDER BY fingerCount ASC, direction ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"gesture_mappings"}, new Callable<List<GestureMapping>>() {
      @Override
      @NonNull
      public List<GestureMapping> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFingerCount = CursorUtil.getColumnIndexOrThrow(_cursor, "fingerCount");
          final int _cursorIndexOfDirection = CursorUtil.getColumnIndexOrThrow(_cursor, "direction");
          final int _cursorIndexOfAction = CursorUtil.getColumnIndexOrThrow(_cursor, "action");
          final int _cursorIndexOfTargetPackage = CursorUtil.getColumnIndexOrThrow(_cursor, "targetPackage");
          final List<GestureMapping> _result = new ArrayList<GestureMapping>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final GestureMapping _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final int _tmpFingerCount;
            _tmpFingerCount = _cursor.getInt(_cursorIndexOfFingerCount);
            final GestureDirection _tmpDirection;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfDirection);
            _tmpDirection = __converters.toDirection(_tmp);
            final GestureAction _tmpAction;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfAction);
            _tmpAction = __converters.toAction(_tmp_1);
            final String _tmpTargetPackage;
            if (_cursor.isNull(_cursorIndexOfTargetPackage)) {
              _tmpTargetPackage = null;
            } else {
              _tmpTargetPackage = _cursor.getString(_cursorIndexOfTargetPackage);
            }
            _item = new GestureMapping(_tmpId,_tmpFingerCount,_tmpDirection,_tmpAction,_tmpTargetPackage);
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
  public Object getAllOnce(final Continuation<? super List<GestureMapping>> $completion) {
    final String _sql = "SELECT * FROM gesture_mappings";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<GestureMapping>>() {
      @Override
      @NonNull
      public List<GestureMapping> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFingerCount = CursorUtil.getColumnIndexOrThrow(_cursor, "fingerCount");
          final int _cursorIndexOfDirection = CursorUtil.getColumnIndexOrThrow(_cursor, "direction");
          final int _cursorIndexOfAction = CursorUtil.getColumnIndexOrThrow(_cursor, "action");
          final int _cursorIndexOfTargetPackage = CursorUtil.getColumnIndexOrThrow(_cursor, "targetPackage");
          final List<GestureMapping> _result = new ArrayList<GestureMapping>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final GestureMapping _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final int _tmpFingerCount;
            _tmpFingerCount = _cursor.getInt(_cursorIndexOfFingerCount);
            final GestureDirection _tmpDirection;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfDirection);
            _tmpDirection = __converters.toDirection(_tmp);
            final GestureAction _tmpAction;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfAction);
            _tmpAction = __converters.toAction(_tmp_1);
            final String _tmpTargetPackage;
            if (_cursor.isNull(_cursorIndexOfTargetPackage)) {
              _tmpTargetPackage = null;
            } else {
              _tmpTargetPackage = _cursor.getString(_cursorIndexOfTargetPackage);
            }
            _item = new GestureMapping(_tmpId,_tmpFingerCount,_tmpDirection,_tmpAction,_tmpTargetPackage);
            _result.add(_item);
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
