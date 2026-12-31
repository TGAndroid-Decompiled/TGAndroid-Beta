package defpackage;
public final class wb7 implements Runnable {
    public final byte a;
    public final gg7 b;
    public final jxb c;
    public final long d;

    public wb7(gg7 gg7Var, jxb jxbVar, long j, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = jxbVar;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        jxb jxbVar = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                gg7Var.D(j, jxbVar.text);
                ws7.f(gg7Var.currentAccount).k(343, Long.valueOf(j));
                return;
            default:
                gg7Var.D(j, jxbVar.text);
                gg7Var.q1.remove(Long.valueOf(j));
                return;
        }
    }
}
