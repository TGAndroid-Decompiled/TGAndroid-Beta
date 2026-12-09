package defpackage;

import org.telegram.SQLite.SQLitePreparedStatement;
public final class vw6 implements Runnable {
    public final dy6 a;
    public final long b;
    public final byte c;
    public final double d;

    public vw6(dy6 dy6Var, long j, int i, double d) {
        this.a = dy6Var;
        this.b = j;
        this.c = i;
        this.d = d;
    }

    @Override
    public final void run() {
        dy6 dy6Var = this.a;
        long j = this.b;
        byte b = this.c;
        double d = this.d;
        try {
            SQLitePreparedStatement executeFast = dy6Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
            executeFast.requery();
            executeFast.bindLong(1, j);
            executeFast.bindInteger(2, b);
            executeFast.bindDouble(3, d);
            executeFast.bindInteger(4, ((int) System.currentTimeMillis()) / 1000);
            executeFast.step();
            executeFast.dispose();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
