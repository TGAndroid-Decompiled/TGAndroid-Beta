package defpackage;

import android.view.View;
public final class xr7 implements View.OnAttachStateChangeListener {
    public final wr7 a;
    public final int b;
    public final es7 c;

    public xr7(es7 es7Var, wr7 wr7Var, int i) {
        this.c = es7Var;
        this.a = wr7Var;
        this.b = i;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        this.c.a(this.a, this.b);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        this.c.n(this.a, this.b);
    }
}
