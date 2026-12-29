package defpackage;

import android.view.Menu;
public final class wje implements d66, c66 {
    public final lx3 a;
    public final Menu b;

    public wje(lx3 lx3Var, Menu menu) {
        this.a = lx3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        lx3 lx3Var = this.a;
        lx3Var.b = str;
        lx3Var.b(this.b);
    }

    @Override
    public final void l(Exception exc) {
        ug4.d("mlkit: failed to detect language in selection");
        ug4.g(exc, true);
        lx3 lx3Var = this.a;
        lx3Var.b = null;
        lx3Var.b(this.b);
    }
}
