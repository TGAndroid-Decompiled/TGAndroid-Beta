package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import j$.util.Objects;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class wu9 implements Closeable {
    public static final s44 f = new s44("proto");
    public final ax9 a;
    public final wk2 b;
    public final wk2 c;
    public final sa0 d;
    public final jz8 e;

    public wu9(wk2 wk2Var, wk2 wk2Var2, sa0 sa0Var, ax9 ax9Var, jz8 jz8Var) {
        this.a = ax9Var;
        this.b = wk2Var;
        this.c = wk2Var2;
        this.d = sa0Var;
        this.e = jz8Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, tb0 tb0Var) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(tb0Var.a, String.valueOf(ep8.a(tb0Var.c))));
        byte[] bArr = tb0Var.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            if (!query.moveToNext()) {
                valueOf = null;
            } else {
                valueOf = Long.valueOf(query.getLong(0));
            }
            return valueOf;
        } finally {
            query.close();
        }
    }

    public static String g(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((gb0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object h(Cursor cursor, uu9 uu9Var) {
        try {
            return uu9Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        ax9 ax9Var = this.a;
        Objects.requireNonNull(ax9Var);
        wk2 wk2Var = this.c;
        long e = wk2Var.e();
        while (true) {
            try {
                return ax9Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e2) {
                if (wk2Var.e() < this.d.c + e) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to open db.", e2);
                }
            }
        }
    }

    public final Object c(uu9 uu9Var) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = uu9Var.apply(a);
            a.setTransactionSuccessful();
            return apply;
        } finally {
            a.endTransaction();
        }
    }

    @Override
    public final void close() {
        this.a.close();
    }

    public final ArrayList d(SQLiteDatabase sQLiteDatabase, tb0 tb0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, tb0Var);
        if (b == null) {
            return arrayList;
        }
        h(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new w68(this, arrayList, tb0Var, (byte) 9));
        return arrayList;
    }

    public final void e(long j, bg6 bg6Var, String str) {
        c(new qt0(str, bg6Var, j, (byte) 8));
    }

    public final Object f(sjb sjbVar) {
        SQLiteDatabase a = a();
        wk2 wk2Var = this.c;
        long e = wk2Var.e();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object k = sjbVar.k();
                    a.setTransactionSuccessful();
                    return k;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e2) {
                if (wk2Var.e() < this.d.c + e) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e2);
                }
            }
        }
    }
}
