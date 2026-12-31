package defpackage;

import android.view.Menu;
public final class yse implements s26, r26 {
    public final uv3 a;
    public final Menu b;

    public yse(uv3 uv3Var, Menu menu) {
        this.a = uv3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        uv3 uv3Var = this.a;
        uv3Var.b = str;
        uv3Var.b(this.b);
    }

    @Override
    public final void m(Exception exc) {
        qe4.d("mlkit: failed to detect language in selection");
        qe4.g(exc, true);
        uv3 uv3Var = this.a;
        uv3Var.b = null;
        uv3Var.b(this.b);
    }
}
