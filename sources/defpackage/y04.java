package defpackage;

import android.view.View;
public final class y04 implements View.OnFocusChangeListener {
    public final x34 a;

    public y04(x34 x34Var) {
        this.a = x34Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = gl.G0();
            x34 x34Var = this.a;
            x34Var.X0 = G0;
            ov6.d0(x34Var.d1).O(x34Var.X0, false);
        }
    }
}
