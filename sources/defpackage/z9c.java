package defpackage;
public final class z9c implements Runnable {
    public final byte a;
    public final e97 b;
    public final long c;
    public final String d;

    public z9c(e97 e97Var, long j, String str, byte b) {
        this.a = b;
        this.b = e97Var;
        this.c = j;
        this.d = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.d;
        long j = this.c;
        e97 e97Var = this.b;
        switch (b) {
            case 0:
                rt7 f = rt7.f(e97Var.K1);
                Long valueOf = Long.valueOf(j);
                Boolean bool = Boolean.TRUE;
                f.k(118, e97Var, valueOf, str, bool, bool);
                return;
            default:
                gac.h(e97Var, j, str);
                return;
        }
    }
}
