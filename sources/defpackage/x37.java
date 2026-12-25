package defpackage;

import org.telegram.SQLite.SQLitePreparedStatement;
public final class x37 implements Runnable {
    public final i57 a;
    public final long b;
    public final byte c;
    public final double d;

    public x37(i57 i57Var, long j, int i, double d) {
        this.a = i57Var;
        this.b = j;
        this.c = i;
        this.d = d;
    }

    @Override
    public final void run() {
        i57 i57Var = this.a;
        long j = this.b;
        byte b = this.c;
        double d = this.d;
        try {
            SQLitePreparedStatement executeFast = i57Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
            executeFast.requery();
            executeFast.bindLong(1, j);
            executeFast.bindInteger(2, b);
            executeFast.bindDouble(3, d);
            executeFast.bindInteger(4, ((int) System.currentTimeMillis()) / 1000);
            executeFast.step();
            executeFast.dispose();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
