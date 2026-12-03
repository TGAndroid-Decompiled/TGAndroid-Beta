package defpackage;
public final class y09 implements Runnable {
    public final byte a;
    public final c19 b;

    public y09(c19 c19Var, byte b) {
        this.a = b;
        this.b = c19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c19 c19Var = this.b;
        switch (b) {
            case 0:
                if (!c19Var.T && !c19Var.S) {
                    c19Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!c19Var.T && !c19Var.S) {
                    sl0.d(c19Var.F, c19Var.h);
                    c19Var.G.d();
                    lxc lxcVar = c19Var.r;
                    y09 y09Var = new y09(c19Var, (byte) 0);
                    fxc fxcVar = lxcVar.E;
                    if (fxcVar != null) {
                        if (fxcVar.b != null) {
                            y09Var.run();
                            return;
                        } else {
                            fxcVar.d = y09Var;
                            return;
                        }
                    }
                    y09Var.run();
                    return;
                }
                return;
        }
    }
}
