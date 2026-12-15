package defpackage;
public final class wkb implements Runnable {
    public final byte a = 1;
    public final xkb b;
    public final Runnable c;
    public final boolean d;

    public wkb(xkb xkbVar, Runnable runnable, boolean z) {
        this.b = xkbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        xkb xkbVar = this.b;
        switch (b) {
            case 0:
                xkbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                xlb xlbVar = xkbVar.a;
                rm5 rm5Var = xlbVar.U0;
                if (z) {
                    i = 2131744217;
                } else {
                    i = 2131744218;
                }
                rm5Var.a.t(ii6.M0(i, null), false, true);
                rm5Var.invalidate();
                xlbVar.f(true, true);
                xlbVar.d0(true);
                xlbVar.J0.a(false, true);
                xlbVar.K0.b(true, true);
                xlbVar.i0(true, true);
                return;
        }
    }

    public wkb(xkb xkbVar, boolean z, Runnable runnable) {
        this.b = xkbVar;
        this.d = z;
        this.c = runnable;
    }
}
