package defpackage;

import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.TLRPC;
public final class z27 implements Runnable {
    public final byte a;
    public final x57 b;
    public final TLRPC.Document c;

    public z27(x57 x57Var, TLRPC.Document document, byte b) {
        this.a = b;
        this.b = x57Var;
        this.c = document;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Document document = this.c;
        x57 x57Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteDatabase sQLiteDatabase = x57Var.getMessagesStorage().b;
                    sQLiteDatabase.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            default:
                try {
                    SQLiteDatabase sQLiteDatabase2 = x57Var.getMessagesStorage().b;
                    sQLiteDatabase2.executeFast("DELETE FROM web_recent_v3 WHERE id = '" + document.id + "' AND type = 2").stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
        }
    }
}
