package defpackage;

import android.view.View;
public final class xo4 {
    public final iq4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public xo4(iq4 iq4Var) {
        this.a = iq4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            iq4 iq4Var = this.a;
            if (!z && !this.c && !this.d && this.e) {
                View view = iq4Var.a;
                vp4 vp4Var = iq4Var.l;
                view.removeOnLayoutChangeListener(vp4Var);
                iq4Var.a.addOnLayoutChangeListener(vp4Var);
                iq4Var.c();
                this.g = System.currentTimeMillis();
                return;
            }
            gq4 gq4Var = iq4Var.b;
            if (!gq4Var.e()) {
                return;
            }
            gq4Var.G = true;
            gq4Var.x.start();
            gq4Var.D.setEmpty();
        }
    }
}
