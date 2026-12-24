package defpackage;
public final class wmb implements Runnable {
    public final byte a = 1;
    public final xmb b;
    public final Runnable c;
    public final boolean d;

    public wmb(xmb xmbVar, Runnable runnable, boolean z) {
        this.b = xmbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        xmb xmbVar = this.b;
        switch (b) {
            case 0:
                xmbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                xnb xnbVar = xmbVar.a;
                en5 en5Var = xnbVar.U0;
                if (z) {
                    i = 2131744138;
                } else {
                    i = 2131744139;
                }
                en5Var.a.t(wi6.M0(i, null), false, true);
                en5Var.invalidate();
                xnbVar.f(true, true);
                xnbVar.d0(true);
                xnbVar.J0.a(false, true);
                xnbVar.K0.b(true, true);
                xnbVar.i0(true, true);
                return;
        }
    }

    public wmb(xmb xmbVar, boolean z, Runnable runnable) {
        this.b = xmbVar;
        this.d = z;
        this.c = runnable;
    }
}
