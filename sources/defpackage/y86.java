package defpackage;
public final class y86 implements Runnable {
    public final byte a;
    public final d96 b;
    public final flc c;
    public final long d;

    public y86(d96 d96Var, flc flcVar, long j, byte b) {
        this.a = b;
        this.b = d96Var;
        this.c = flcVar;
        this.d = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        flc flcVar = this.c;
        d96 d96Var = this.b;
        switch (b) {
            case 0:
                kq7.w1(d96Var.a).q4(flcVar.users, false);
                vs0.b(d96Var.a).c(this.d, flcVar.bot_id, flcVar.query_id, false);
                return;
            default:
                kq7.w1(d96Var.a).q4(flcVar.users, false);
                vs0.b(d96Var.a).c(this.d, flcVar.bot_id, flcVar.query_id, false);
                return;
        }
    }
}
