package defpackage;
public final class wib implements Runnable {
    public final byte a = 1;
    public final xib b;
    public final Runnable c;
    public final boolean d;

    public wib(xib xibVar, Runnable runnable, boolean z) {
        this.b = xibVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        xib xibVar = this.b;
        switch (b) {
            case 0:
                xibVar.g(runnable, z);
                return;
            default:
                runnable.run();
                xjb xjbVar = xibVar.a;
                um5 um5Var = xjbVar.X0;
                if (z) {
                    i = 2131744110;
                } else {
                    i = 2131744111;
                }
                um5Var.a.t(ki6.M0(i, null), false, true);
                um5Var.invalidate();
                xjbVar.f(true, true);
                xjbVar.d0(true);
                xjbVar.M0.a(false, true);
                xjbVar.N0.b(true, true);
                xjbVar.i0(true, true);
                return;
        }
    }

    public wib(xib xibVar, boolean z, Runnable runnable) {
        this.b = xibVar;
        this.d = z;
        this.c = runnable;
    }
}
