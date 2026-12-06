package defpackage;

import android.view.View;
public final class x14 implements View.OnFocusChangeListener {
    public final w44 a;

    public x14(w44 w44Var) {
        this.a = w44Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = ul.G0();
            w44 w44Var = this.a;
            w44Var.X0 = G0;
            yw6.d0(w44Var.d1).O(w44Var.X0, false);
        }
    }
}
