package defpackage;
public final class x57 implements Runnable {
    public final byte a;
    public final d67 b;
    public final sq8 c;

    public x57(d67 d67Var, sq8 sq8Var, byte b) {
        this.a = b;
        this.b = d67Var;
        this.c = sq8Var;
    }

    @Override
    public final void run() {
        dqe dqeVar;
        byte b = this.a;
        sq8 sq8Var = this.c;
        d67 d67Var = this.b;
        switch (b) {
            case 0:
                d67Var.p.J(d67Var.f0(sq8Var));
                c90 c90Var = d67Var.l;
                if (sq8Var.q().a(17)) {
                    dqeVar = sq8Var.y0();
                } else {
                    dqeVar = dqe.a;
                }
                c90Var.I(dqeVar);
                return;
            default:
                d67Var.p.J(d67Var.f0(sq8Var));
                return;
        }
    }
}
