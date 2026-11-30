package defpackage;

import android.view.View;
public final class yz3 implements View.OnFocusChangeListener {
    public final x24 a;

    public yz3(x24 x24Var) {
        this.a = x24Var;
    }

    @Override
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = gl.G0();
            x24 x24Var = this.a;
            x24Var.X0 = G0;
            ot6.d0(x24Var.d1).O(x24Var.X0, false);
        }
    }
}
