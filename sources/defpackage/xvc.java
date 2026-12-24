package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
public final class xvc implements c1c {
    public final byte a;
    public final daa b;

    public xvc(daa daaVar, byte b) {
        this.a = b;
        this.b = daaVar;
    }

    @Override
    public final Object n() {
        SQLiteDatabase a;
        byte b = this.a;
        daa daaVar = this.b;
        switch (b) {
            case 0:
                daaVar.getClass();
                int i = yn2.e;
                omd omdVar = new omd((byte) 3, false);
                omdVar.b = null;
                omdVar.c = new ArrayList();
                omdVar.d = null;
                omdVar.e = "";
                HashMap hashMap = new HashMap();
                a = daaVar.a();
                a.beginTransaction();
                try {
                    yn2 yn2Var = (yn2) daa.l(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new kl8(daaVar, hashMap, omdVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return yn2Var;
                } finally {
                }
            default:
                long u = daaVar.b.u() - daaVar.d.d;
                a = daaVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(u)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        int i2 = rawQuery.getInt(0);
                        daaVar.f(i2, mr6.MESSAGE_TOO_OLD, rawQuery.getString(1));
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
