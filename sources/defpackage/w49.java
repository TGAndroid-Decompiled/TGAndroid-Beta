package defpackage;
public final class w49 implements Runnable {
    public final byte a;
    public final a59 b;

    public w49(a59 a59Var, byte b) {
        this.a = b;
        this.b = a59Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a59 a59Var = this.b;
        switch (b) {
            case 0:
                if (!a59Var.T && !a59Var.S) {
                    a59Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!a59Var.T && !a59Var.S) {
                    em0.d(a59Var.F, a59Var.h);
                    a59Var.G.d();
                    y1d y1dVar = a59Var.r;
                    w49 w49Var = new w49(a59Var, (byte) 0);
                    s1d s1dVar = y1dVar.E;
                    if (s1dVar != null) {
                        if (s1dVar.b != null) {
                            w49Var.run();
                            return;
                        } else {
                            s1dVar.d = w49Var;
                            return;
                        }
                    }
                    w49Var.run();
                    return;
                }
                return;
        }
    }
}
