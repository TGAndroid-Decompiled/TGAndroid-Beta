package defpackage;

import android.view.Menu;
public final class wvb implements p56, o56 {
    public final sw3 a;
    public final Menu b;

    public wvb(sw3 sw3Var, Menu menu) {
        this.a = sw3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        sw3 sw3Var = this.a;
        sw3Var.b = str;
        sw3Var.b(this.b);
    }

    @Override
    public final void k(Exception exc) {
        zf4.d("mlkit: failed to detect language in selection");
        zf4.g(exc, true);
        sw3 sw3Var = this.a;
        sw3Var.b = null;
        sw3Var.b(this.b);
    }
}
