package defpackage;

import android.view.View;
public final class xt4 {
    public final hv4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public xt4(hv4 hv4Var) {
        this.a = hv4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            hv4 hv4Var = this.a;
            if (!z && !this.c && !this.d && this.e) {
                View view = hv4Var.a;
                uu4 uu4Var = hv4Var.l;
                view.removeOnLayoutChangeListener(uu4Var);
                hv4Var.a.addOnLayoutChangeListener(uu4Var);
                hv4Var.c();
                this.g = System.currentTimeMillis();
                return;
            }
            fv4 fv4Var = hv4Var.b;
            if (!fv4Var.e()) {
                return;
            }
            fv4Var.G = true;
            fv4Var.x.start();
            fv4Var.D.setEmpty();
        }
    }
}
