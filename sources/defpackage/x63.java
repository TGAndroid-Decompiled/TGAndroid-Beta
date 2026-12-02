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
                eu euVar = d73Var.c;
                if (euVar.getParent() != null) {
                    if (d73Var.d) {
                        ol.C2(euVar);
                    } else {
                        try {
                            d73Var.b.removeView(euVar);
                        } catch (Exception unused) {
                        }
                    }
                    rj8 rj8Var = d73Var.q;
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
