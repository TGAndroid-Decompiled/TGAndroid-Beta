package defpackage;
public final class w83 implements Runnable {
    public final byte a;
    public final c93 b;

    public w83(c93 c93Var, byte b) {
        this.a = b;
        this.b = c93Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c93 c93Var = this.b;
        switch (b) {
            case 0:
                c93Var.a.invalidate();
                return;
            default:
                gfa gfaVar = c93Var.c;
                if (gfaVar.getParent() != null) {
                    if (c93Var.d) {
                        cm.E2(gfaVar);
                    } else {
                        try {
                            c93Var.b.removeView(gfaVar);
                        } catch (Exception unused) {
                        }
                    }
                    bb9 bb9Var = c93Var.q;
                    if (bb9Var != null) {
                        bb9Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
