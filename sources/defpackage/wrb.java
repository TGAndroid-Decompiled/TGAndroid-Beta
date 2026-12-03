package defpackage;

import android.view.Menu;
public final class wrb implements a36, z26 {
    public final wv3 a;
    public final Menu b;

    public wrb(wv3 wv3Var, Menu menu) {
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
        ue4.d("mlkit: failed to detect language in selection");
        ue4.g(exc, true);
        wv3 wv3Var = this.a;
        wv3Var.b = null;
        wv3Var.b(this.b);
    }
}
