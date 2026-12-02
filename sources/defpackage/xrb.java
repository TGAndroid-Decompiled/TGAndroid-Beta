package defpackage;

import android.view.Menu;
public final class xrb implements b36, a36 {
    public final wv3 a;
    public final Menu b;

    public xrb(wv3 wv3Var, Menu menu) {
        this.a = wv3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        wv3 wv3Var = this.a;
        wv3Var.b = str;
        wv3Var.b(this.b);
    }

    @Override
    public final void l(Exception exc) {
        ve4.d("mlkit: failed to detect language in selection");
        ve4.g(exc, true);
        wv3 wv3Var = this.a;
        wv3Var.b = null;
        wv3Var.b(this.b);
    }
}
