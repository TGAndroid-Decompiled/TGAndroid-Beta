package defpackage;

import org.telegram.utils.twidget.z;
public final class yi4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;

    public yi4(Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    @Override
    public final void run() {
        f9d f9dVar;
        k9d k9dVar;
        switch (this.a) {
            case 0:
                zi4 zi4Var = (zi4) this.e;
                boolean z = this.b;
                boolean z2 = this.c;
                boolean z3 = this.d;
                if (z) {
                    cj4 cj4Var = zi4Var.K;
                    cj4Var.a = true;
                    cj4Var.b = true;
                }
                if (z2) {
                    zi4Var.y = true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (z3 || Math.abs(zi4Var.b0 - currentTimeMillis) > 30) {
                    zi4Var.b0 = currentTimeMillis;
                    zi4Var.e0.run();
                    return;
                }
                return;
            default:
                z zVar = (z) this.e;
                boolean z4 = this.b;
                boolean z5 = this.c;
                boolean z6 = this.d;
                if (!zVar.A && (f9dVar = zVar.R) != null && (k9dVar = f9dVar.g) != null && k9dVar.w && !k9dVar.x) {
                    k9dVar.l(z4, z5, z6);
                    return;
                }
                return;
        }
    }
}
