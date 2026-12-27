package defpackage;

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
public final class wpb implements Runnable {
    public final byte a;
    public final ypb b;
    public final long c;
    public final int d;

    public wpb(ypb ypbVar, long j, int i, byte b) {
        this.a = b;
        this.b = ypbVar;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        ypb ypbVar = this.b;
        switch (b) {
            case 0:
                at7 at7Var = ypbVar.b;
                SQLiteDatabase sQLiteDatabase = at7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    at7Var.p(th, true);
                    return;
                }
            default:
                at7 at7Var2 = ypbVar.b;
                SQLiteDatabase sQLiteDatabase2 = at7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    return;
                } catch (Throwable th2) {
                    at7Var2.p(th2, true);
                    return;
                }
        }
    }
}
