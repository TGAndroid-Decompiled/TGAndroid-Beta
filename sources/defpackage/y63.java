package defpackage;
public final class y63 implements Runnable {
    public final byte a;
    public final e73 b;

    public y63(e73 e73Var, byte b) {
        this.a = b;
        this.b = e73Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e73 e73Var = this.b;
        switch (b) {
            case 0:
                e73Var.a.invalidate();
                return;
            default:
                fu fuVar = e73Var.c;
                if (fuVar.getParent() != null) {
                    if (e73Var.d) {
                        pl.D2(fuVar);
                    } else {
                        try {
                            e73Var.b.removeView(fuVar);
                        } catch (Exception unused) {
                        }
                    }
                    rj8 rj8Var = e73Var.q;
                    if (rj8Var != null) {
                        rj8Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
