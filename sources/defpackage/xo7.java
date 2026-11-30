package defpackage;

import android.view.View;
public final class xo7 implements View.OnAttachStateChangeListener {
    public final wo7 a;
    public final int b;
    public final ep7 c;

    public xo7(ep7 ep7Var, wo7 wo7Var, int i) {
        this.c = ep7Var;
        this.a = wo7Var;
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
