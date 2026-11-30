package defpackage;

import android.util.Pair;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class ya7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public ya7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        uh7 uh7Var = (uh7) this.b;
        ks7 ks7Var = (ks7) this.c;
        long j = ks7Var.a;
        try {
            SQLiteDatabase sQLiteDatabase = uh7Var.b;
            sQLiteDatabase.executeFast("DELETE FROM story_pushes WHERE uid = " + j).stepThis().dispose();
            SQLitePreparedStatement executeFast = uh7Var.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
            for (Map.Entry entry : ks7Var.c.entrySet()) {
                int intValue = ((Integer) entry.getKey()).intValue();
                long longValue = ((Long) ((Pair) entry.getValue()).first).longValue();
                long longValue2 = ((Long) ((Pair) entry.getValue()).second).longValue();
                executeFast.requery();
                executeFast.bindLong(1, j);
                executeFast.bindInteger(2, intValue);
                executeFast.bindLong(3, longValue);
                String str = ks7Var.b;
                if (str == null) {
                    str = "";
                    ks7Var.b = "";
                }
                executeFast.bindString(4, str);
                executeFast.bindInteger(5, ks7Var.d ? 1 : 0);
                executeFast.bindLong(6, longValue2);
                executeFast.step();
            }
            executeFast.dispose();
        } catch (Exception e) {
            uh7Var.p(e, true);
        }
    }

    private final void b() {
        uh7 uh7Var = (uh7) this.b;
        HashMap hashMap = (HashMap) this.c;
        for (th7 th7Var : hashMap.keySet()) {
            Integer num = (Integer) hashMap.get(th7Var);
            num.getClass();
            try {
                SQLiteDatabase sQLiteDatabase = uh7Var.b;
                Locale locale = Locale.US;
                long j = th7Var.a;
                long j2 = th7Var.b;
                sQLiteDatabase.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j + " AND topic_id = " + j2 + "), " + num + ") WHERE did = " + j + " AND topic_id = " + j2).stepThis().dispose();
            } catch (SQLiteException e) {
                uh7Var.p(e, true);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya7.run():void");
    }
}
