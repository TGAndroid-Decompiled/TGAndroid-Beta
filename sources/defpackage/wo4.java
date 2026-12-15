package defpackage;

import android.view.View;
public final class wo4 {
    public final gq4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public wo4(gq4 gq4Var) {
        this.a = gq4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            gq4 gq4Var = this.a;
            if (!z && !this.c && !this.d && this.e) {
                View view = gq4Var.a;
                tp4 tp4Var = gq4Var.l;
                view.removeOnLayoutChangeListener(tp4Var);
                gq4Var.a.addOnLayoutChangeListener(tp4Var);
                gq4Var.c();
                this.g = System.currentTimeMillis();
                return;
            }
            eq4 eq4Var = gq4Var.b;
            if (!eq4Var.e()) {
                return;
            }
            eq4Var.G = true;
            eq4Var.x.start();
            eq4Var.D.setEmpty();
        }
    }
}
