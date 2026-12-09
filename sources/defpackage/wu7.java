package defpackage;

import android.view.View;
public final class wu7 implements View.OnAttachStateChangeListener {
    public final vu7 a;
    public final int b;
    public final dv7 c;

    public wu7(dv7 dv7Var, vu7 vu7Var, int i) {
        this.c = dv7Var;
        this.a = vu7Var;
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
