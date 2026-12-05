package defpackage;
public final class x63 implements Runnable {
    public final byte a;
    public final d73 b;

    public x63(d73 d73Var, byte b) {
        this.a = b;
        this.b = d73Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d73 d73Var = this.b;
        switch (b) {
            case 0:
                d73Var.a.invalidate();
                return;
            default:
                fu fuVar = d73Var.c;
                if (fuVar.getParent() != null) {
                    if (d73Var.d) {
                        pl.D2(fuVar);
                    } else {
                        try {
                            d73Var.b.removeView(fuVar);
                        } catch (Exception unused) {
                        }
                    }
                    l79 l79Var = d73Var.q;
                    if (l79Var != null) {
                        l79Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
