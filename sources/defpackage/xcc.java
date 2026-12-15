package defpackage;
public final class xcc implements Runnable {
    public final byte a;
    public final db7 b;
    public final long c;
    public final String d;

    public xcc(db7 db7Var, long j, String str, byte b) {
        this.a = b;
        this.b = db7Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        db7 db7Var = this.b;
        switch (b) {
            case 0:
                uv7 f = uv7.f(db7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(118, db7Var, valueOf, str, bool, bool);
                return;
            default:
                edc.h(db7Var, j, str);
                return;
        }
    }
}
