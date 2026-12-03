package defpackage;
public final class x09 implements Runnable {
    public final byte a;
    public final b19 b;

    public x09(b19 b19Var, byte b) {
        this.a = b;
        this.b = b19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b19 b19Var = this.b;
        switch (b) {
            case 0:
                if (!b19Var.T && !b19Var.S) {
                    b19Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!b19Var.T && !b19Var.S) {
                    rl0.d(b19Var.F, b19Var.h);
                    b19Var.G.d();
                    kxc kxcVar = b19Var.r;
                    x09 x09Var = new x09(b19Var, (byte) 0);
                    exc excVar = kxcVar.E;
                    if (excVar != null) {
                        if (excVar.b != null) {
                            x09Var.run();
                            return;
                        } else {
                            excVar.d = x09Var;
                            return;
                        }
                    }
                    x09Var.run();
                    return;
                }
                return;
        }
    }
}
