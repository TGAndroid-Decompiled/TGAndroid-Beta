package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
public final class xkc implements zqb {
    public final byte a;
    public final d1a b;

    public xkc(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override
    public final Object m() {
        SQLiteDatabase a;
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 0:
                d1aVar.getClass();
                int i = sl2.e;
                ?? obj = new Object();
                obj.a = null;
                obj.b = new ArrayList();
                obj.c = null;
                obj.d = "";
                HashMap hashMap = new HashMap();
                a = d1aVar.a();
                a.beginTransaction();
                try {
                    sl2 sl2Var = (sl2) d1a.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new hd8(d1aVar, hashMap, (Object) obj, (byte) 10));
                    a.setTransactionSuccessful();
                    return sl2Var;
                } finally {
                }
            default:
                long c = d1aVar.b.c() - d1aVar.d.d;
                a = d1aVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(c)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i2 = rawQuery.getInt(0);
                        d1aVar.e(i2, yk6.MESSAGE_TOO_OLD, rawQuery.getString(1));
                    }
                    rawQuery.close();
                    int delete = a.delete("events", "timestamp_ms < ?", strArr);
                    a.setTransactionSuccessful();
                    a.endTransaction();
                    return Integer.valueOf(delete);
                } finally {
                }
        }
    }
}
