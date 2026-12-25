package defpackage;
public final class y93 implements Runnable {
    public final byte a;
    public final ea3 b;

    public y93(ea3 ea3Var, byte b) {
        this.a = b;
        this.b = ea3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ea3 ea3Var = this.b;
        switch (b) {
            case 0:
                ea3Var.a.invalidate();
                return;
            default:
                xfa xfaVar = ea3Var.c;
                if (xfaVar.getParent() != null) {
                    if (ea3Var.d) {
                        cn.F2(xfaVar);
                    } else {
                        try {
                            ea3Var.b.removeView(xfaVar);
                        } catch (Exception unused) {
                        }
                    }
                    s69 s69Var = ea3Var.q;
                    if (s69Var != null) {
                        s69Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
