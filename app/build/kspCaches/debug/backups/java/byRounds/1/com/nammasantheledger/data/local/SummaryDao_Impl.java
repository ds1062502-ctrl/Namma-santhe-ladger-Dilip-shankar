package com.nammasantheledger.data.local;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.nammasantheledger.data.model.SummaryEntity;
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
public final class SummaryDao_Impl implements SummaryDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SummaryEntity> __insertionAdapterOfSummaryEntity;

  public SummaryDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSummaryEntity = new EntityInsertionAdapter<SummaryEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `summaries` (`dateKey`,`dailySales`,`collections`,`outstandingDues`,`profitOverview`,`updatedAt`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SummaryEntity entity) {
        statement.bindString(1, entity.getDateKey());
        statement.bindDouble(2, entity.getDailySales());
        statement.bindDouble(3, entity.getCollections());
        statement.bindDouble(4, entity.getOutstandingDues());
        statement.bindDouble(5, entity.getProfitOverview());
        statement.bindLong(6, entity.getUpdatedAt());
      }
    };
  }

  @Override
  public Object upsertSummary(final SummaryEntity summary,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSummaryEntity.insert(summary);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<SummaryEntity>> observeSummaries() {
    final String _sql = "SELECT * FROM summaries ORDER BY updatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"summaries"}, new Callable<List<SummaryEntity>>() {
      @Override
      @NonNull
      public List<SummaryEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDateKey = CursorUtil.getColumnIndexOrThrow(_cursor, "dateKey");
          final int _cursorIndexOfDailySales = CursorUtil.getColumnIndexOrThrow(_cursor, "dailySales");
          final int _cursorIndexOfCollections = CursorUtil.getColumnIndexOrThrow(_cursor, "collections");
          final int _cursorIndexOfOutstandingDues = CursorUtil.getColumnIndexOrThrow(_cursor, "outstandingDues");
          final int _cursorIndexOfProfitOverview = CursorUtil.getColumnIndexOrThrow(_cursor, "profitOverview");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<SummaryEntity> _result = new ArrayList<SummaryEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SummaryEntity _item;
            final String _tmpDateKey;
            _tmpDateKey = _cursor.getString(_cursorIndexOfDateKey);
            final double _tmpDailySales;
            _tmpDailySales = _cursor.getDouble(_cursorIndexOfDailySales);
            final double _tmpCollections;
            _tmpCollections = _cursor.getDouble(_cursorIndexOfCollections);
            final double _tmpOutstandingDues;
            _tmpOutstandingDues = _cursor.getDouble(_cursorIndexOfOutstandingDues);
            final double _tmpProfitOverview;
            _tmpProfitOverview = _cursor.getDouble(_cursorIndexOfProfitOverview);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item = new SummaryEntity(_tmpDateKey,_tmpDailySales,_tmpCollections,_tmpOutstandingDues,_tmpProfitOverview,_tmpUpdatedAt);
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
