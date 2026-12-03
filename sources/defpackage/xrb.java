package defpackage;

import android.view.Menu;
public final class xrb implements c36, b36 {
    public final xv3 a;
    public final Menu b;

    public xrb(xv3 xv3Var, Menu menu) {
        this.a = xv3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        xv3 xv3Var = this.a;
        xv3Var.b = str;
        xv3Var.b(this.b);
    }

    @Override
    public final void l(Exception exc) {
        ve4.d("mlkit: failed to detect language in selection");
        ve4.g(exc, true);
        xv3 xv3Var = this.a;
        xv3Var.b = null;
        xv3Var.b(this.b);
    }
}
