package defpackage;
public final class x59 implements Runnable {
    public final byte a;
    public final b69 b;

    public x59(b69 b69Var, byte b) {
        this.a = b;
        this.b = b69Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b69 b69Var = this.b;
        switch (b) {
            case 0:
                if (!b69Var.W && !b69Var.V) {
                    b69Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!b69Var.W && !b69Var.V) {
                    vm0.d(b69Var.I, b69Var.h);
                    b69Var.J.d();
                    isf isfVar = b69Var.r;
                    x59 x59Var = new x59(b69Var, (byte) 0);
                    csf csfVar = isfVar.H;
                    if (csfVar != null) {
                        if (csfVar.b != null) {
                            x59Var.run();
                            return;
                        } else {
                            csfVar.d = x59Var;
                            return;
                        }
                    }
                    x59Var.run();
                    return;
                }
                return;
        }
    }
}
