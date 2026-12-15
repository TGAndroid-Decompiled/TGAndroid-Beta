package defpackage;
public final class ykb implements Runnable {
    public final byte a = 1;
    public final zkb b;
    public final Runnable c;
    public final boolean d;

    public ykb(zkb zkbVar, Runnable runnable, boolean z) {
        this.b = zkbVar;
        this.c = runnable;
        this.d = z;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        boolean z = this.d;
        Runnable runnable = this.c;
        zkb zkbVar = this.b;
        switch (b) {
            case 0:
                zkbVar.g(runnable, z);
                return;
            default:
                runnable.run();
                zlb zlbVar = zkbVar.a;
                tm5 tm5Var = zlbVar.U0;
                if (z) {
                    i = 2131744217;
                } else {
                    i = 2131744218;
                }
                tm5Var.a.t(ki6.M0(i, null), false, true);
                tm5Var.invalidate();
                zlbVar.f(true, true);
                zlbVar.d0(true);
                zlbVar.J0.a(false, true);
                zlbVar.K0.b(true, true);
                zlbVar.i0(true, true);
                return;
        }
    }

    public ykb(zkb zkbVar, boolean z, Runnable runnable) {
        this.b = zkbVar;
        this.d = z;
        this.c = runnable;
    }
}
