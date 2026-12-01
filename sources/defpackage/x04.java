package defpackage;

import android.view.View;
public final class x04 implements View.OnFocusChangeListener {
    public final w34 a;

    public x04(w34 w34Var) {
        this.a = w34Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = gl.G0();
            w34 w34Var = this.a;
            w34Var.X0 = G0;
            nv6.d0(w34Var.d1).O(w34Var.X0, false);
        }
    }
}
