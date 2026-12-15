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
public final class x0a implements Closeable {
    public static final l64 f = new l64("proto");
    public final b3a a;
    public final zl2 b;
    public final zl2 c;
    public final bb0 d;
    public final w59 e;

    public x0a(zl2 zl2Var, zl2 zl2Var2, bb0 bb0Var, b3a b3aVar, w59 w59Var) {
        this.a = b3aVar;
        this.b = zl2Var;
        this.c = zl2Var2;
        this.d = bb0Var;
        this.e = w59Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, cc0 cc0Var) {
        Long valueOf;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(cc0Var.a, String.valueOf(kv8.a(cc0Var.c))));
        byte[] bArr = cc0Var.b;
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
            sb.append(((pb0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object h(Cursor cursor, v0a v0aVar) {
        try {
            return v0aVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        b3a b3aVar = this.a;
        Objects.requireNonNull(b3aVar);
        zl2 zl2Var = this.c;
        long c = zl2Var.c();
        while (true) {
            try {
                return b3aVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (zl2Var.c() < this.d.c + c) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to open db.", e);
                }
            }
        }
    }

    public final Object c(v0a v0aVar) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = v0aVar.apply(a);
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

    public final ArrayList d(SQLiteDatabase sQLiteDatabase, cc0 cc0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, cc0Var);
        if (b == null) {
            return arrayList;
        }
        h(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new bd8(this, arrayList, cc0Var, (byte) 9));
        return arrayList;
    }

    public final void e(long j, tk6 tk6Var, String str) {
        c(new yt0(str, tk6Var, j, (byte) 8));
    }

    public final Object f(mqb mqbVar) {
        SQLiteDatabase a = a();
        zl2 zl2Var = this.c;
        long c = zl2Var.c();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object m = mqbVar.m();
                    a.setTransactionSuccessful();
                    return m;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (zl2Var.c() < this.d.c + c) {
                    SystemClock.sleep(50L);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e);
                }
            }
        }
    }
}
