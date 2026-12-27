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
public final class w9a implements Closeable {
    public static final la4 f = new la4("proto");
    public final dca a;
    public final xn2 b;
    public final xn2 c;
    public final kc0 d;
    public final je9 e;

    public w9a(xn2 xn2Var, xn2 xn2Var2, kc0 kc0Var, dca dcaVar, je9 je9Var) {
        this.a = dcaVar;
        this.b = xn2Var;
        this.c = xn2Var2;
        this.d = kc0Var;
        this.e = je9Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, ld0 ld0Var) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(ld0Var.a, String.valueOf(r39.a(ld0Var.c))));
        byte[] bArr = ld0Var.b;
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

    public static String j(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((yc0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object l(Cursor cursor, u9a u9aVar) {
        try {
            return u9aVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        dca dcaVar = this.a;
        Objects.requireNonNull(dcaVar);
        xn2 xn2Var = this.c;
        long t = xn2Var.t();
        while (true) {
            try {
                return dcaVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (xn2Var.t() < this.d.c + t) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to open db.", e);
                }
            }
        }
    }

    @Override
    public final void close() {
        this.a.close();
    }

    public final Object d(u9a u9aVar) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = u9aVar.apply(a);
            a.setTransactionSuccessful();
            return apply;
        } finally {
            a.endTransaction();
        }
    }

    public final ArrayList e(SQLiteDatabase sQLiteDatabase, ld0 ld0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, ld0Var);
        if (b == null) {
            return arrayList;
        }
        l(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new fl8(this, arrayList, ld0Var, (byte) 9));
        return arrayList;
    }

    public final void f(long j, fr6 fr6Var, String str) {
        d(new hv0(str, fr6Var, j, (byte) 8));
    }

    public final Object i(v0c v0cVar) {
        SQLiteDatabase a = a();
        xn2 xn2Var = this.c;
        long t = xn2Var.t();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object f2 = v0cVar.f();
                    a.setTransactionSuccessful();
                    return f2;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (xn2Var.t() < this.d.c + t) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e);
                }
            }
        }
    }
}
