package defpackage;
public final class zac implements Runnable {
    public final byte a;
    public final pa7 b;
    public final long c;
    public final String d;

    public zac(pa7 pa7Var, long j, String str, byte b) {
        this.a = b;
        this.b = pa7Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        pa7 pa7Var = this.b;
        switch (b) {
            case 0:
                dv7 f = dv7.f(pa7Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(118, pa7Var, valueOf, str, bool, bool);
                return;
            default:
                gbc.h(pa7Var, j, str);
                return;
        }
    }
}
