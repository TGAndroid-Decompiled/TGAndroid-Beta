package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class yw6 implements Runnable {
    public final dy6 a;
    public final long b;
    public final byte c;

    public yw6(dy6 dy6Var, long j, int i) {
        this.a = dy6Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run() {
        dy6 dy6Var = this.a;
        long j = this.b;
        byte b = this.c;
        try {
            SQLiteDatabase sQLiteDatabase = dy6Var.getMessagesStorage().b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM chat_hints WHERE did = " + j + " AND type = " + ((int) b)).stepThis().dispose();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
