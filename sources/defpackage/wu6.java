package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class wu6 implements Runnable {
    public final cw6 a;
    public final long b;
    public final byte c;

    public wu6(cw6 cw6Var, long j, int i) {
        this.a = cw6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        cw6 cw6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = cw6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
