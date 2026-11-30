package defpackage;

import android.view.Menu;
public final class wpb implements j16, i16 {
    public final iu3 a;
    public final Menu b;

    public wpb(iu3 iu3Var, Menu menu) {
        this.a = iu3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        iu3 iu3Var = this.a;
        iu3Var.b = str;
        iu3Var.b(this.b);
    }

    @Override
    public final void n(Exception exc) {
        ed4.d("mlkit: failed to detect language in selection");
        ed4.g(exc, true);
        iu3 iu3Var = this.a;
        iu3Var.b = null;
        iu3Var.b(this.b);
    }
}
